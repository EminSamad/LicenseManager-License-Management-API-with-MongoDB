package com.example.licensemanager.mapper;

import com.example.licensemanager.dto.LicenseResponse;
import com.example.licensemanager.model.License;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class LicenseMapper {

    public LicenseResponse toResponse(License license) {
        boolean isValid = license.isActive() && license.getExpiresAt().isAfter(Instant.now());

        return LicenseResponse.builder()
                .id(license.getId())
                .licenseKey(license.getLicenseKey())
                .productId(license.getProductId())
                .userId(license.getUserId())
                .active(license.isActive())
                .expiresAt(license.getExpiresAt())
                .issuedAt(license.getIssuedAt())
                .isValid(isValid)
                .build();
    }
}