
package com.example.auditlogging.listener;

import jakarta.persistence.PostPersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.PreRemove;

public class AuditEntityListener {

    private static com.example.auditlogging.service.AuditService auditService;

    public static void setAuditService(
            com.example.auditlogging.service.AuditService service) {
        auditService = service;
    }

    @PostPersist
    public void afterInsert(Object entity) {
        auditService.saveAudit(entity, "INSERT");
    }

    @PreUpdate
    public void beforeUpdate(Object entity) {
        auditService.saveAudit(entity, "UPDATE");
    }

    @PreRemove
    public void beforeDelete(Object entity) {
        auditService.saveAudit(entity, "DELETE");
    }
}
