package edu.assignment.fraud;
import java.time.Instant;
import java.util.logging.Logger;
public class AuditLog {
    private static final Logger LOG = Logger.getLogger(AuditLog.class.getName());
    public void accepted(Transaction t) { LOG.info("AUDIT " + Instant.now() + " ACCEPTED " + t.id()); }
    public void rejected(Transaction t, String reason) { LOG.warning("AUDIT " + Instant.now() + " REJECTED " + t.id() + " " + reason); }
}
