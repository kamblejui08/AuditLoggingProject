
package com.example.auditlogging.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String entityName;

    private String entityId;

    private String action;

    private String username;

    private LocalDateTime timestamp;

    public AuditLog() {
    }

    public AuditLog(String entityName,
                    String entityId,
                    String action,
                    String username,
                    LocalDateTime timestamp) {

        this.entityName = entityName;
        this.entityId = entityId;
        this.action = action;
        this.username = username;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public String getEntityName() {
        return entityName;
    }

    public String getEntityId() {
        return entityId;
    }

    public String getAction() {
        return action;
    }

    public String getUsername() {
        return username;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
