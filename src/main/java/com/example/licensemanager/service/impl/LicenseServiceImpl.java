package com.example.licensemanager.service.impl;

import com.example.licensemanager.dto.LicenseAssignRequest;
import com.example.licensemanager.dto.LicenseResponse;
import com.example.licensemanager.dto.PagedResponse;
import com.example.licensemanager.exception.BadRequestException;
import com.example.licensemanager.exception.NotFoundException;
import com.example.licensemanager.mapper.LicenseMapper;
import com.example.licensemanager.model.License;
import com.example.licensemanager.repository.LicenseRepository;
import com.example.licensemanager.repository.ProductRepository;
import com.example.licensemanager.repository.UserRepository;
import com.example.licensemanager.service.LicenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LicenseServiceImpl implements LicenseService {

    private final LicenseRepository licenseRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final LicenseMapper licenseMapper;

    @Override
    public LicenseResponse assignLicense(LicenseAssignRequest request) {

        if (!userRepository.findByUserId(request.getUserId()).isPresent()) {
            throw new NotFoundException("User", "userId", request.getUserId());
        }

        if (!productRepository.existsById(request.getProductId())) {
            throw new NotFoundException("Product", "id", request.getProductId());
        }

        License license = new License();
        license.setLicenseKey(UUID.randomUUID().toString());
        license.setUserId(request.getUserId());
        license.setProductId(request.getProductId());
        license.setIssuedAt(Instant.now());
        license.setExpiresAt(request.getExpiresAt());
        license.setActive(true);
        license.setAssignedTo(request.getAssignedTo());
        license.setLastModifiedAt(Instant.now());

        License savedLicense = licenseRepository.save(license);


        return licenseMapper.toResponse(savedLicense);
    }

    @Override
    public LicenseResponse checkLicenseValidity(String licenseKey) {
        License license = licenseRepository.findByLicenseKey(licenseKey)
                .orElseThrow(() -> new NotFoundException("License", "key", licenseKey));

        LicenseResponse response = licenseMapper.toResponse(license);


        return response;
    }

    @Override
    public LicenseResponse deactivateLicense(String licenseKey) {
        License license = licenseRepository.findByLicenseKey(licenseKey)
                .orElseThrow(() -> new NotFoundException("License", "key", licenseKey));

        if (!license.isActive()) {
            throw new BadRequestException("License with key " + licenseKey + " is already inactive.");
        }

        license.setActive(false);
        license.setLastModifiedAt(Instant.now());
        License deactivatedLicense = licenseRepository.save(license);


        return licenseMapper.toResponse(deactivatedLicense);
    }

    @Override
    public PagedResponse<LicenseResponse> getActiveLicensesByProduct(String productId, Pageable pageable) {

        if (!productRepository.existsById(productId)) {
            throw new NotFoundException("Product", "id", productId);
        }

        Page<License> licensePage = licenseRepository.findAllByProductIdAndActive(productId, true, pageable);

        List<LicenseResponse> content = licensePage.getContent().stream()
                .map(licenseMapper::toResponse)
                .collect(Collectors.toList());

        return PagedResponse.<LicenseResponse>builder()
                .content(content)
                .pageNumber(licensePage.getNumber())
                .pageSize(licensePage.getSize())
                .totalElements(licensePage.getTotalElements())
                .totalPages(licensePage.getTotalPages())
                .isFirst(licensePage.isFirst())
                .isLast(licensePage.isLast())
                .build();
    }
}