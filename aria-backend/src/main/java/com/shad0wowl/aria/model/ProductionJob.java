package com.shad0wowl.aria.model;

import java.time.Instant;
import java.util.UUID;

public class ProductionJob {

    private final UUID id;
    private final String topic;
    private final String language;
    private final int durationSeconds;
    private final Instant createdAt;

    private ProductionStatus status;
    private int progress;
    private String errorMessage;

    public ProductionJob(String topic, String language, int durationSeconds) {
        this.id = UUID.randomUUID();
        this.topic = topic;
        this.language = language;
        this.durationSeconds = durationSeconds;
        this.createdAt = Instant.now();
        this.status = ProductionStatus.PENDING;
        this.progress = 0;
    }

    public UUID getId() {
        return id;
    }

    public String getTopic() {
        return topic;
    }

    public String getLanguage() {
        return language;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public ProductionStatus getStatus() {
        return status;
    }

    public void setStatus(ProductionStatus status) {
        this.status = status;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = Math.max(0, Math.min(100, progress));
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
