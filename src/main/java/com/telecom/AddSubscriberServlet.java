package com.telecom;


import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.IOException;

import com.telecom.service.SubscriberService;


public class AddSubscriberServlet extends HttpServlet {


protected void doPost(
HttpServletRequest request,
HttpServletResponse response)

throws ServletException, IOException {



String name =
request.getParameter("name");


String serviceName =
request.getParameter("service");


String status =
request.getParameter("status");



SubscriberService subscriberService =
new SubscriberService();


try {

subscriberService.addSubscriber(
    name,
    serviceName,
    status
);



response.sendRedirect(
"subscribers"
);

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
