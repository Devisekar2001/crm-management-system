package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CrmService {
	
	@Autowired
	CrmRepository crepo;
	
	//Get all customers
	public List<Customer> getAll() {
		return crepo.findAll();
	}
	
	//Get by ID
	public Customer getCustomer(int id) {
		return crepo.findById(id).orElse(null);	
	}
	
	//Save new customer
	public Customer update(Customer s) {
		return crepo.save(s);
	}
	
	//Delete a customer
	public void deleteCustomer(int id) {
		crepo.deleteById(id);
	}
	
}
