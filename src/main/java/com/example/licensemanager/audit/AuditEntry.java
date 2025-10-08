package com.example.licensemanager.audit;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "audit_logs")
public class AuditEntry {

    @Id
    private String id;

    private Instant timestamp = Instant.now();

    private String eventType;

    private String licenseKey;

    private String details;

    private String performedBy;
}