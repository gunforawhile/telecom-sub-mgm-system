package com.telecom.service;

import com.telecom.dao.SubscriberDAO;
import com.telecom.model.Subscriber;
import com.telecom.audit.AuditService;

import java.util.List;

public class SubscriberService {


    private SubscriberDAO subscriberDAO;


    public SubscriberService() {

        subscriberDAO = new SubscriberDAO();

    }


    // Get all subscribers
    public List<Subscriber> getAllSubscribers()
            throws Exception {

        return subscriberDAO.getAllSubscribers();

    }



    // Get subscriber by ID
    public Subscriber getSubscriberById(int id)
            throws Exception {

        return subscriberDAO.getSubscriberById(id);

    }



    // Add subscriber
    public void addSubscriber(
            String name,
            String service,
            String status,
	    int userId,
 	    String username)
            throws Exception {


        // Business validation

        if(name == null || name.trim().isEmpty()) {

            throw new Exception(
                "Subscriber name cannot be empty"
            );

        }


        if(service == null || service.trim().isEmpty()) {

            throw new Exception(
                "Service cannot be empty"
            );

        }


        if(status == null || status.trim().isEmpty()) {

            throw new Exception(
                "Status cannot be empty"
            );

        }


        subscriberDAO.addSubscriber(
            name,
            service,
            status
        );

System.out.println(
    "SUBSCRIBER CREATE AUDIT START: "
    + username
);

	AuditService audit =
	        new AuditService();


	audit.log(
        	userId,
        	username,
        	"CREATE",
        	"subscriber",
        	"Created subscriber: " + name
	);

    }



    // Update subscriber
    public void updateSubscriber(
            int id,
            String name,
            String service,
            String status)
            throws Exception {


        if(name == null || name.trim().isEmpty()) {

            throw new Exception(
                "Subscriber name cannot be empty"
            );

        }


        subscriberDAO.updateSubscriber(
            id,
            name,
            service,
            status
        );

    }



    // Delete subscriber
    public void deleteSubscriber(int id)
            throws Exception {


        subscriberDAO.deleteSubscriber(id);

    }

}
