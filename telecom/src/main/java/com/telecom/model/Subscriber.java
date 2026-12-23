package com.telecom.model;

public class Subscriber {

	private int id;
	private String name;
	private String service;
	private String status;

	public Subscriber(){

	}

	public Subscriber(
		int id,
		String name,
		String service,
		String status
	){
		this.id=id;
		this.name=name;
		this.service=service;
		this.status=status;
	}

	public int getId(){
		return id;
	}

	public String getName(){
		return name;
	}

	public String getService(){
		return service;
	}

	public String getStatus(){
		return status;
	}

public void setId(int id){
    this.id=id;
}


public void setName(String name){
    this.name=name;
}


public void setService(String service){
    this.service=service;
}


public void setStatus(String status){
    this.status=status;
}
}
