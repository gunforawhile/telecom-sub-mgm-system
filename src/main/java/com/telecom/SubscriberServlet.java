package com.telecom;


import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.IOException;

import com.telecom.service.SubscriberService;



public class SubscriberServlet extends HttpServlet {


protected void doGet(
HttpServletRequest request,
HttpServletResponse response)

throws IOException, ServletException {



SubscriberService subscriberService =
new SubscriberService();

try {

request.setAttribute(
"subscribers",
subscriberService.getAllSubscribers()
);



RequestDispatcher rd =
request.getRequestDispatcher(
"/subscribers.jsp"
);


rd.forward(
request,
response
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
