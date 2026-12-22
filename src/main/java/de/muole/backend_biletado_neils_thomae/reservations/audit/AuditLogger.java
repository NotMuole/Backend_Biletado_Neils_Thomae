package de.muole.backend_biletado_neils_thomae.reservations.audit;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.UUID;
import org.eclipse.microprofile.jwt.JsonWebToken;
import org.jboss.logging.Logger;

@ApplicationScoped
public class AuditLogger {

    private static final Logger LOG = Logger.getLogger(AuditLogger.class);

    private final JsonWebToken token;

    public AuditLogger(JsonWebToken token) {
        this.token = token;
    }

    public void logReservation(WriteOperation operation, UUID reservationId) {
        LOG.infof("operation=%s object_type=reservation object_id=%s user_id=%s",
                operation, reservationId, userId());
    }

    private String userId() {
        return token.getSubject() != null ? token.getSubject() : token.getName();
    }
}