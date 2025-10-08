package com.example.licensemanager.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.Instant;

@Data
public class LicenseAssignRequest {

    @NotBlank(message = "User ID must not be blank")
    private String userId;

    @NotBlank(message = "Product ID must not be blank")
    private String productId;

    @NotNull(message = "Expiry date must be specified")
    @Future(message = "Expiry date must be in the future")
    private Instant expiresAt;

    private String assignedTo;
}