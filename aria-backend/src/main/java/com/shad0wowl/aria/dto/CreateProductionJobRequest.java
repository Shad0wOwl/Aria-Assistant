package com.shad0wowl.aria.dto;

public record CreateProductionJobRequest(
        String topic,
        String language,
        int durationSeconds
) {}
