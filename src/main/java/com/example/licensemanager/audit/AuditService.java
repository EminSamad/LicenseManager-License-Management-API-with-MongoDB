package com.example.licensemanager.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuditService {


    public void logEvent(String eventType, String licenseKey, String details) {

        AuditEntry entry = AuditEntry.builder()
                .eventType(eventType)
                .licenseKey(licenseKey)
                .details(details)
                .performedBy("SYSTEM_OR_USER_ID") // Tətbiqin kontekstindən gəlməlidir
                .build();

        System.out.printf("AUDIT LOG: [%s] License Key: %s, Details: %s%n",
                eventType, licenseKey, details);

    }
}