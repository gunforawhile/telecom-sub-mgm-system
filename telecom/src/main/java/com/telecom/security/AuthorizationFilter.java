package com.telecom.security;


import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.IOException;



public class AuthorizationFilter implements Filter {



    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)

            throws IOException, ServletException {



        HttpServletRequest req =
                (HttpServletRequest) request;


        HttpServletResponse res =
                (HttpServletResponse) response;



        HttpSession session =
                req.getSession(false);



        String uri =
                req.getRequestURI();

	// Allow public resources
if (uri.endsWith("login.jsp")
        || uri.endsWith("/login")
        || uri.endsWith(".css")
        || uri.endsWith(".js")
        || uri.endsWith(".png")
        || uri.endsWith(".jpg")
        || uri.endsWith(".jpeg")
        || uri.endsWith(".gif")) {

    chain.doFilter(request, response);
    return;
}


        if(session == null){

            res.sendRedirect(
                req.getContextPath()
                + "/login.jsp"
            );

            return;
        }



        String role =
                (String)
                session.getAttribute("role");



        System.out.println(
            "Authorization check: "
            + role
            + " -> "
            + uri
        );



        /*
         * ADMIN
         * Full access
         */
        if(role.equals(Role.ADMIN)){

            chain.doFilter(
                    request,
                    response
            );

            return;

        }



        /*
         * STAFF
         * Can view, add, edit
         */
        if(role.equals(Role.STAFF)){


            if(uri.contains("deleteSubscriber")){


                res.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "STAFF cannot delete subscribers"
                );


                return;
            }



            chain.doFilter(
                    request,
                    response
            );


            return;

        }



        /*
         * VIEWER
         * Read only
         */
        if(role.equals(Role.VIEWER)){


            if(uri.contains("addSubscriber")
                ||
               uri.contains("editSubscriber")
                ||
               uri.contains("deleteSubscriber")){


                res.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "VIEWER has read-only access"
                );


                return;

            }



            chain.doFilter(
                    request,
                    response
            );


            return;

        }



        // Unknown role

        res.sendError(
            HttpServletResponse.SC_FORBIDDEN,
            "Invalid role"
        );

    }

}
