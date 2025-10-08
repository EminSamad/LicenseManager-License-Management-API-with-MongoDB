package com.example.licensemanager.controller;

import com.example.licensemanager.dto.LicenseAssignRequest;
import com.example.licensemanager.dto.LicenseResponse;
import com.example.licensemanager.dto.PagedResponse;
import com.example.licensemanager.service.LicenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/licenses")
@RequiredArgsConstructor
public class LicenseController {

    private final LicenseService licenseService;

    @PostMapping("/assign")
    @ResponseStatus(HttpStatus.CREATED)
    public LicenseResponse assignLicense(@Valid @RequestBody LicenseAssignRequest request) {
        return licenseService.assignLicense(request);
    }

    @GetMapping("/check/{licenseKey}")
    public LicenseResponse checkLicenseValidity(@PathVariable String licenseKey) {
        return licenseService.checkLicenseValidity(licenseKey);
    }

    @PutMapping("/deactivate/{licenseKey}")
    public LicenseResponse deactivateLicense(@PathVariable String licenseKey) {
        return licenseService.deactivateLicense(licenseKey);
    }

    @GetMapping("/active/product/{productId}")
    public PagedResponse<LicenseResponse> getActiveLicensesByProduct(
            @PathVariable String productId,
            @PageableDefault(size = 20, sort = "issuedAt", direction = Sort.Direction.DESC) Pageable pageable) {

        return licenseService.getActiveLicensesByProduct(productId, pageable);
    }

}