package com.shad0wowl.aria.repository;

import com.shad0wowl.aria.model.ProductionJob;
import com.shad0wowl.aria.model.ProductionStatus;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ProductionJobRepository {

    private final Map<UUID, ProductionJob> jobs =
            new ConcurrentHashMap<>();

    public ProductionJob save(ProductionJob job) {
        jobs.put(job.getId(), job);
        return job;
    }

    public Optional<ProductionJob> findById(UUID id) {
        return Optional.ofNullable(jobs.get(id));
    }

    public List<ProductionJob> findAll() {
        return new ArrayList<>(jobs.values());
    }

    public List<ProductionJob> findByStatus(ProductionStatus status) {
        return jobs.values().stream()
                .filter(job -> job.getStatus() == status)
                .sorted(Comparator.comparing(ProductionJob::getCreatedAt))
                .toList();
    }

    public boolean deleteById(UUID id) {
        return jobs.remove(id) != null;
    }
}
