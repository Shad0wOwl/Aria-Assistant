package com.shad0wowl.aria.service;

import com.shad0wowl.aria.model.ProductionJob;
import com.shad0wowl.aria.model.ProductionStatus;
import com.shad0wowl.aria.repository.ProductionJobRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductionJobService {

    private final ProductionJobRepository repository;

    public ProductionJobService(ProductionJobRepository repository) {
        this.repository = repository;
    }

    public ProductionJob createJob(
            String topic,
            String language,
            int durationSeconds
    ) {
        if (topic == null || topic.isBlank()) {
            throw new IllegalArgumentException("Topic is required");
        }

        if (language == null || language.isBlank()) {
            throw new IllegalArgumentException("Language is required");
        }

        if (durationSeconds < 15 || durationSeconds > 180) {
            throw new IllegalArgumentException(
                    "Duration must be between 15 and 180 seconds"
            );
        }

        ProductionJob job = new ProductionJob(
                topic,
                language,
                durationSeconds
        );

        return repository.save(job);
    }

    public List<ProductionJob> getAllJobs() {
        return repository.findAll();
    }

    public Optional<ProductionJob> getJob(UUID id) {
        return repository.findById(id);
    }

    public List<ProductionJob> getJobsByStatus(
            ProductionStatus status
    ) {
        return repository.findByStatus(status);
    }

    public synchronized Optional<ProductionJob> updateJob(
            UUID id,
            ProductionStatus status,
            int progress
    ) {
        return repository.findById(id).map(job -> {
            job.setStatus(status);
            job.setProgress(progress);
            return repository.save(job);
        });
    }

    public synchronized Optional<ProductionJob> failJob(
            UUID id,
            String errorMessage
    ) {
        return repository.findById(id).map(job -> {
            job.setStatus(ProductionStatus.FAILED);
            job.setErrorMessage(errorMessage);
            return repository.save(job);
        });
    }

    public synchronized boolean deleteJob(UUID id) {
        return repository.deleteById(id);
    }
}
