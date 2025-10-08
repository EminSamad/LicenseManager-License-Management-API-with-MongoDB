package com.example.licensemanager.repository;

import com.example.licensemanager.model.License;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface LicenseRepository extends MongoRepository<License, String> {

    Optional<License> findByLicenseKey(String licenseKey);

    Page<License> findAllByProductIdAndActive(String productId, boolean active, Pageable pageable);

    List<License> findAllByExpiresAtBeforeAndActive(Instant expiresAt, boolean active);

    Page<License> findAllByUserIdAndActive(String userId, boolean active, Pageable pageable);
}