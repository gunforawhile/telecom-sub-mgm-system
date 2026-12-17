package com.telecom;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.sql.Connection;


public class DBConnection {


    public static Connection getConnection() 
            throws Exception {


        Context ctx = new InitialContext();


        DataSource ds =
            (DataSource) ctx.lookup(
                "java:comp/env/jdbc/telecom"
            );


        return ds.getConnection();

    }

}
