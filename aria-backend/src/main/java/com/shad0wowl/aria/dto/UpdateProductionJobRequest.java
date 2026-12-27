package com.shad0wowl.aria.dto;

import com.shad0wowl.aria.model.ProductionStatus;

public record UpdateProductionJobRequest(
        ProductionStatus status,
        int progress
) {}
