package com.telecom.dao;

import com.telecom.DBConnection;
import com.telecom.model.Subscriber;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubscriberDAO {


    private String URL =
        "jdbc:mariadb://localhost:3306/telecom";


    private String USER =
        "telecom_app";


    private String PASSWORD =
        "telecom123";



    public List<Subscriber> getAllSubscribers(){


        List<Subscriber> list =
            new ArrayList<>();


        try {


            Class.forName(
              "org.mariadb.jdbc.Driver"
            );


            Connection conn =
		DBConnection.getConnection();


            Statement stmt =
                conn.createStatement();


            ResultSet rs =
                stmt.executeQuery(
                "SELECT * FROM subscriber"
                );


            while(rs.next()){


                Subscriber sub =
                    new Subscriber(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("service"),
                        rs.getString("status")
                    );


                list.add(sub);
            }


            conn.close();


        } catch(Exception e){

            e.printStackTrace();

        }


        return list;

    }
	
	public boolean addSubscriber(
		String name,
		String service,
		String status
	){
		boolean result = false;

		try {
			Class.forName(
			"org.mariadb.jdbc.Driver"
			);


	Connection conn = DBConnection.getConnection();

        String sql =
        "INSERT INTO subscriber(name, service, status) VALUES (?, ?, ?)";


        PreparedStatement ps =
        conn.prepareStatement(sql);


        ps.setString(1,name);

        ps.setString(2,service);

        ps.setString(3,status);



        int rows =
        ps.executeUpdate();


        if(rows > 0){

            result = true;

        }


        conn.close();



    } catch(Exception e){

        e.printStackTrace();

    }


    return result;
}

	public boolean deleteSubscriber(int id){
	boolean result = false;
	try{
	Connection conn = DBConnection.getConnection();
	String sql = "DELETE FROM subscriber WHERE id=?";
	PreparedStatement ps = conn.prepareStatement(sql);

	ps.setInt(1,id);
	int rows = ps.executeUpdate();

	if(rows>0){
	result= true;
	}
	conn.close();

	}catch(Exception e){
	e.printStackTrace();
	}

	return result;
}

public boolean updateSubscriber(
        int id,
        String name,
        String service,
        String status
){

    boolean result = false;


    try {

	Connection conn = DBConnection.getConnection();

        String sql =
        "UPDATE subscriber SET name=?, service=?, status=? WHERE id=?";


        PreparedStatement ps =
        conn.prepareStatement(sql);


        ps.setString(1, name);

        ps.setString(2, service);

        ps.setString(3, status);

        ps.setInt(4, id);



        int rows =
        ps.executeUpdate();


        if(rows > 0){

            result = true;

        }


        conn.close();


    } catch(Exception e){

        e.printStackTrace();

    }


    return result;

}

public Subscriber getSubscriberById(int id){

    Subscriber s = null;


    try {


	Connection conn = DBConnection.getConnection();

        String sql =
        "SELECT * FROM subscriber WHERE id=?";


        PreparedStatement ps =
        conn.prepareStatement(sql);


        ps.setInt(1,id);


        ResultSet rs =
        ps.executeQuery();


        if(rs.next()){


            s = new Subscriber(


            rs.getInt("id"),

            rs.getString("name"),

            rs.getString("service"),

            rs.getString("status")
	 );
        }


        conn.close();


    } catch(Exception e){

        e.printStackTrace();

    }


    return s;

}

}
