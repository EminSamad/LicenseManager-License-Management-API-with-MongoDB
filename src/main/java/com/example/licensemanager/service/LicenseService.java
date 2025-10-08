package com.example.licensemanager.service;

import com.example.licensemanager.dto.LicenseAssignRequest;
import com.example.licensemanager.dto.LicenseResponse;
import com.example.licensemanager.dto.PagedResponse;
import org.springframework.data.domain.Pageable;

public interface LicenseService {

    LicenseResponse assignLicense(LicenseAssignRequest request);

    LicenseResponse checkLicenseValidity(String licenseKey);

    LicenseResponse deactivateLicense(String licenseKey);

    PagedResponse<LicenseResponse> getActiveLicensesByProduct(String productId, Pageable pageable);
}