package com.telecom;


import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.IOException;

import com.telecom.service.SubscriberService;
import com.telecom.model.Subscriber;


public class EditSubscriberServlet extends HttpServlet {


protected void doGet(
HttpServletRequest request,
HttpServletResponse response)

throws ServletException, IOException {


int id =
Integer.parseInt(
request.getParameter("id")
);


SubscriberService subscriberService =
new SubscriberService();


try {

Subscriber subscriber =
subscriberService.getSubscriberById(id);



request.setAttribute(
"subscriber",
subscriber
);




request.getRequestDispatcher(
"editSubscriber.jsp"
)
.forward(request,response);


} catch(Exception e){

e.printStackTrace();

 request.setAttribute(
        "error",
        e.getMessage()
    );


    request.getRequestDispatcher(
        "error.jsp"
    )
    .forward(request, response);
}


}


}
