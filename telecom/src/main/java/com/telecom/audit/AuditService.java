package com.telecom.audit;

public class AuditService {


    private AuditDAO auditDAO;


    public AuditService(){

        auditDAO = new AuditDAO();

    }


    public void log(
            int userId,
            String username,
            String action,
            String target,
            String description
    ) throws Exception {


        auditDAO.saveAudit(
                userId,
                username,
                action,
                target,
                description
        );

    }

}
