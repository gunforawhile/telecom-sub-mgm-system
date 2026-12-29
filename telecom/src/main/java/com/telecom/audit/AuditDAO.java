package com.telecom.audit;

import com.telecom.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AuditDAO {


    public void saveAudit(
            int userId,
            String username,
            String action,
            String target,
            String description
    ) throws Exception {


        Connection con =
                DBConnection.getConnection();


        String sql =
        "INSERT INTO audit_logs " +
        "(user_id, username, action, target, description) " +
        "VALUES (?, ?, ?, ?, ?)";


        PreparedStatement ps =
                con.prepareStatement(sql);


        ps.setInt(1, userId);

        ps.setString(2, username);

        ps.setString(3, action);

        ps.setString(4, target);

        ps.setString(5, description);

	System.out.println(
    	"AUDIT INSERT RUNNING: "
    	+ username
    	+ " "
    	+ action
    	+ " "
    	+ description
	);


        ps.executeUpdate();


        con.close();

    }

}
