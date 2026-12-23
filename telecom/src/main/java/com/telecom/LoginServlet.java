package com.telecom;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;


public class LoginServlet extends HttpServlet {


protected void doPost(
HttpServletRequest request,
HttpServletResponse response)

throws ServletException, IOException {


String username =
request.getParameter("username");


String password =
request.getParameter("password");


try {


Class.forName(
"org.mariadb.jdbc.Driver"
);


Connection con =
DBConnection.getConnection();


PreparedStatement ps =
con.prepareStatement(
"SELECT * FROM users WHERE username=? AND password=?"
);


ps.setString(1, username);
ps.setString(2, password);


ResultSet rs =
ps.executeQuery();



if(rs.next()){

System.out.println("Login success.");

HttpSession session =
request.getSession();


session.setAttribute(
"username",
username
);


response.sendRedirect(
"index.jsp"
);



}else{

System.out.println("Login failed.");

response.sendRedirect(
"login.jsp"
);


}



}
catch(Exception e){

e.printStackTrace();

}


}

}
