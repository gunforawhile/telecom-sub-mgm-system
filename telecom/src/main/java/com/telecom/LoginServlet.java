package com.telecom;

import com.telecom.security.PasswordUtil;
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
                    "SELECT id, username, password, full_name, role "
                    + "FROM users "
                    + "WHERE username=?"
                    );


            ps.setString(1, username);



            ResultSet rs =
                    ps.executeQuery();



            if(rs.next()){


                String storedHash =
                        rs.getString("password");



                boolean validPassword =
                        PasswordUtil.verifyPassword(
                                password,
                                storedHash
                        );



                if(validPassword){


                    HttpSession session =
                            request.getSession();



                    session.setAttribute(
                            "userId",
                            rs.getInt("id")
                    );


                    session.setAttribute(
                            "username",
                            rs.getString("username")
                    );


                    session.setAttribute(
                            "fullName",
                            rs.getString("full_name")
                    );


                    session.setAttribute(
                            "role",
                            rs.getString("role")
                    );



                    System.out.println(
                            "Login success: "
                            + username
                            + " ROLE="
                            + rs.getString("role")
                    );



                    response.sendRedirect(
                            "index.jsp"
                    );



                } else {


                    System.out.println(
                            "Invalid password"
                    );


                    response.sendRedirect(
                            "login.jsp"
                    );


                }



            } else {


                System.out.println(
                        "User not found"
                );


                response.sendRedirect(
                        "login.jsp"
                );

            }



        }
        catch(Exception e){


            e.printStackTrace();


            response.sendRedirect(
                    "login.jsp"
            );


        }


    }

}
