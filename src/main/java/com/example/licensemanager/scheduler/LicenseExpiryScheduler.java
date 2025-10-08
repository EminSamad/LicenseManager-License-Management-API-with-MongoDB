package com.example.licensemanager.scheduler;

import com.example.licensemanager.audit.AuditService;
import com.example.licensemanager.model.License;
import com.example.licensemanager.repository.LicenseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class LicenseExpiryScheduler {

    private final LicenseRepository licenseRepository;
    private final AuditService auditService;

    @Scheduled(cron = "0 0 2 * * *")
    public void deactivateExpiredLicenses() {
        log.info("Lisenziyanın müddətinin bitməsi yoxlaması başladı.");

        List<License> expiredLicenses = licenseRepository
                .findAllByExpiresAtBeforeAndActive(Instant.now(), true);

        if (expiredLicenses.isEmpty()) {
            log.info("Müddəti bitmiş aktiv lisenziya tapılmadı.");
            return;
        }

        expiredLicenses.forEach(license -> {
            license.setActive(false);
            license.setLastModifiedAt(Instant.now());

            auditService.logEvent(
                    "LICENSE_EXPIRED_DEACTIVATED",
                    license.getLicenseKey(),
                    "Lisenziya avtomatik olaraq müddəti bitdiyi üçün deaktiv edildi.");
        });

        licenseRepository.saveAll(expiredLicenses);

        log.info("{} ədəd lisenziya avtomatik deaktiv edildi.", expiredLicenses.size());
    }
}