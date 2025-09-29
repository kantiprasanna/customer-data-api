package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.CustomerDto;
import com.example.demo.service.CustomerService;

@RestController
@RequestMapping("/customer")
@CrossOrigin
public class CustomerController {
	
	@Autowired
	CustomerService customerService;

	@GetMapping("/getcustomerbyid")
	public CustomerDto getCustomerById(@RequestParam String id) {
		//Any authenication logic
		
		return customerService.getCustomerData(Long.valueOf(id));
	}
	
	@PostMapping("/saveCustomer")
	public CustomerDto saveCustomer(@RequestBody CustomerDto customer) {
		return customerService.saveCustomer(customer);
	}
	
	@GetMapping("/getCustomerDetails") 
	public List<CustomerDto> getCustomerDetails() {
		return customerService.getCustomerDetails();
	}
	//get and post customer name, id, number, address, age
//	getcustomerbyid
//	savecustomerdata
//	filter customer based on age asc order
	
}
