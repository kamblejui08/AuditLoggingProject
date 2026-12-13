
package com.example.auditlogging.listener;

import com.example.auditlogging.service.AuditService;
import org.springframework.stereotype.Component;

@Component
public class AuditListenerConfig {

    public AuditListenerConfig(AuditService auditService) {
        AuditEntityListener.setAuditService(auditService);
    }
}
