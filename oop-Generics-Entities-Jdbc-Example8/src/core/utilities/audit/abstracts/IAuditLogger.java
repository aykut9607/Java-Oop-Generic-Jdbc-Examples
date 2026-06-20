package core.utilities.audit.abstracts;

public interface IAuditLogger {

    void logTransaction(String from,String to,double balance,String status);
}
