package com.example.demo.dao;

public class Queries {
	public static String GET_CUSTOMER_DATA = "Select id, customerName, customerPhoneNumber, address, age from customer where id = '?'";
//	public static String GET_SEQUENCE_FOR_ID = "Select Sequence.NEXT_VAL from dual";
	
	public static String SAVE_CUSTOMER = "Insert into customer(customerName, customerPhoneNumber, address, age) values (?, ?, ?, ?)";
	
	public static String GET_CUSTOMER_DETAILS_ASC = "Select id, customerName, age from customer order by age";


}

