package com.telecom;


import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.IOException;

import com.telecom.service.SubscriberService;


public class DeleteSubscriberServlet extends HttpServlet {


protected void doGet(
HttpServletRequest request,
HttpServletResponse response)

throws ServletException, IOException{

int id=Integer.parseInt(request.getParameter("id"));

SubscriberService subscriberService = new SubscriberService();

try {

subscriberService.deleteSubscriber(id);

response.sendRedirect("subscribers");

}
catch(Exception e){

e.printStackTrace();


    request.setAttribute(
        "error",
        e.getMessage()
    );


    request.getRequestDispatcher(
        "error.jsp"
    )
    .forward(request,response);

}
}
}
