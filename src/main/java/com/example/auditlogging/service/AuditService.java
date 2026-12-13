
package com.example.auditlogging.service;

import com.example.auditlogging.context.UserContext;
import com.example.auditlogging.entity.AuditLog;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceUnitUtil;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AuditService {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional(propagation = Propagation.MANDATORY)
    public void saveAudit(Object entity, String action) {

        String entityName = entity.getClass().getSimpleName();

        PersistenceUnitUtil util = entityManager
                .getEntityManagerFactory()
                .getPersistenceUnitUtil();

        Object entityId = util.getIdentifier(entity);

        AuditLog auditLog = new AuditLog(
                entityName,
                String.valueOf(entityId),
                action,
                UserContext.getCurrentUser(),
                LocalDateTime.now()
        );

        entityManager.persist(auditLog);
    }
}
