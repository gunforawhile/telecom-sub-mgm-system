package com.telecom.api;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.telecom.model.Subscriber;
import com.telecom.service.SubscriberService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;



@WebServlet("/api/subscribers")
public class SubscriberApiServlet extends HttpServlet {


    private final ObjectMapper mapper =
            new ObjectMapper();



    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)

            throws IOException {


        response.setContentType(
                "application/json"
        );

        response.setCharacterEncoding(
                "UTF-8"
        );


        try {


            SubscriberService subscriberService =
                    new SubscriberService();



            String idParameter =
                    request.getParameter("id");



            Object data;



            if(idParameter == null || idParameter.isEmpty()) {


                data =
                    subscriberService.getAllSubscribers();


            }
            else {


                int id =
                    Integer.parseInt(idParameter);



                data =
                    subscriberService.getSubscriberById(id);

            }



            ApiResponse<Object> apiResponse =
                    new ApiResponse<>(
                            true,
                            data,
                            null
                    );



            mapper.writeValue(
                    response.getWriter(),
                    apiResponse
            );


        }
        catch(Exception e){


            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );


            ApiResponse<String> errorResponse =
                    new ApiResponse<>(
                            false,
                            null,
                            e.getMessage()
                    );


            mapper.writeValue(
                    response.getWriter(),
                    errorResponse
            );

        }


    }



    // ============================
    // POST /api/subscribers
    // ============================


    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)

            throws IOException {


        response.setContentType(
                "application/json"
        );

        response.setCharacterEncoding(
                "UTF-8"
        );



        try {


            Subscriber subscriber =
                    mapper.readValue(
                            request.getReader(),
                            Subscriber.class
                    );

System.out.println(
    "POST DATA: "
    + subscriber.getName()
    + " | "
    + subscriber.getService()
    + " | "
    + subscriber.getStatus()
);


            SubscriberService subscriberService =
                    new SubscriberService();



HttpSession session =
        request.getSession();


int userId =
        (int) session.getAttribute("userId");


String username =
        (String) session.getAttribute("username");


subscriberService.addSubscriber(
        subscriber.getName(),
        subscriber.getService(),
        subscriber.getStatus(),
        userId,
        username
);


            ApiResponse<String> apiResponse =
                    new ApiResponse<>(
                            true,
                            null,
                            "Subscriber added successfully"
                    );



            mapper.writeValue(
                    response.getWriter(),
                    apiResponse
            );


        }
        catch(Exception e){


            response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST
            );



            ApiResponse<String> errorResponse =
                    new ApiResponse<>(
                            false,
                            null,
                            e.getMessage()
                    );


            mapper.writeValue(
                    response.getWriter(),
                    errorResponse
            );


        }


    }


}
