package com.example.licensemanager.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "licenses")
public class License {

    @Id
    private String id;

    private String licenseKey;

    private String userId;

    private String productId;

    private boolean active = true;

    private Instant issuedAt;

    private Instant expiresAt;

    private Instant lastModifiedAt;

    private String assignedTo;
}