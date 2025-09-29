package com.example.demo.dao;

import java.sql.PreparedStatement;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.example.demo.entity.CustomerDto;

@Component
public class CustomerDao {
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	public CustomerDto getCustomerData(long id) {
		CustomerDto customerDto = new CustomerDto();
		try {
			customerDto = jdbcTemplate.queryForObject(Queries.GET_CUSTOMER_DATA, CustomerDto.class, id);
		}
		catch(Exception e) {
			customerDto.setStatus("Exception");
		}
		return customerDto;
	}

	public CustomerDto saveCustomer(CustomerDto customer) {
//		long id = jdbcTemplate.queryForObject(Queries.GET_SEQUENCE_FOR_ID, Integer.class);
		try {
			jdbcTemplate.update(connection -> {
				PreparedStatement ps = connection.prepareStatement(Queries.SAVE_CUSTOMER);
//				ps.setLong(1, customer.getId());
				ps.setString(1, customer.getCustomerName());
				ps.setString(2, customer.getCustomerPhoneNumber());
				ps.setString(3, customer.getAddress());
				ps.setInt(4, customer.getAge());
				
				return ps;
			});
			
		}
		catch(Exception e) {
			customer.setStatus("Exception");
		}
		// TODO Auto-generated method stub
		return customer;
	}

	public List<CustomerDto> getCustomerDetails() {
		List<CustomerDto> customerList = jdbcTemplate.query(Queries.GET_CUSTOMER_DETAILS_ASC, new BeanPropertyRowMapper<CustomerDto> (CustomerDto.class));
		return customerList;
	}
}
