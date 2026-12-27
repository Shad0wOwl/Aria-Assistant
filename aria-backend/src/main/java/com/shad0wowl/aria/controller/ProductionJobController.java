package com.shad0wowl.aria.controller;

import com.shad0wowl.aria.dto.CreateProductionJobRequest;
import com.shad0wowl.aria.dto.UpdateProductionJobRequest;
import com.shad0wowl.aria.model.ProductionJob;
import com.shad0wowl.aria.model.ProductionStatus;
import com.shad0wowl.aria.service.ProductionJobService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/jobs")
public class ProductionJobController {

    private final ProductionJobService service;

    public ProductionJobController(ProductionJobService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProductionJob> createJob(
            @RequestBody CreateProductionJobRequest request
    ) {
        try {
            ProductionJob job = service.createJob(
                    request.topic(),
                    request.language(),
                    request.durationSeconds()
            );

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(job);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public List<ProductionJob> getAllJobs(
            @RequestParam(required = false) ProductionStatus status
    ) {
        if (status != null) {
            return service.getJobsByStatus(status);
        }

        return service.getAllJobs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductionJob> getJob(
            @PathVariable UUID id
    ) {
        return ResponseEntity.of(service.getJob(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductionJob> updateJob(
            @PathVariable UUID id,
            @RequestBody UpdateProductionJobRequest request
    ) {
        if (request.status() == null
                || request.progress() < 0
                || request.progress() > 100) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.of(
                service.updateJob(
                        id,
                        request.status(),
                        request.progress()
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(
            @PathVariable UUID id
    ) {
        if (service.deleteJob(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
