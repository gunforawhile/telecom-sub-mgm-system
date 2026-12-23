package com.telecom;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);

        String uri = req.getRequestURI();
System.out.println("=== FILTER ===");
System.out.println("URI = " + uri);

if (uri.contains("/api/")) {
    System.out.println("API BYPASS");
    chain.doFilter(request, response);
    return;
}

        // Allow login resources
        if (uri.endsWith("login.jsp") ||
            uri.endsWith("/login") ||
            uri.endsWith(".css") ||
            uri.endsWith(".js") ||
            uri.endsWith(".png") ||
            uri.endsWith(".jpg") ||
            uri.endsWith(".jpeg") ||
            uri.endsWith(".gif")) {

            chain.doFilter(request, response);
            return;
        }

        // User not logged in
        if (session == null ||
            session.getAttribute("username") == null) {

            System.out.println(
                "BLOCKED - NO SESSION"
        );
		res.sendRedirect(
                req.getContextPath()
                + "/login.jsp"
            );
		return;
}
		chain.doFilter(request,response);
}

}

