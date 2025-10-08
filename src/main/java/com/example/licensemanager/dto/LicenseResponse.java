package com.example.licensemanager.dto;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;

@Data
@Builder
public class LicenseResponse {

    private String id;

    private String licenseKey;

    private String productId;

    private String userId;

    private boolean active;

    private Instant expiresAt;

    private boolean isValid;

    private Instant issuedAt;
}