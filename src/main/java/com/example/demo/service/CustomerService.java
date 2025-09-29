package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.CustomerDao;
import com.example.demo.entity.CustomerDto;

@Service
public class CustomerService {
	
	@Autowired
	CustomerDao customerDao;

	public CustomerDto getCustomerData(long id) {
		return customerDao.getCustomerData(id);
	}

	public CustomerDto saveCustomer(CustomerDto customer) {
		
		return customerDao.saveCustomer(customer);
	}

	public List<CustomerDto> getCustomerDetails() {
		
		return customerDao.getCustomerDetails();
	}
	
}
