package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class CrmController {
	
	@Autowired
	CrmService cservice;
	
	//Get all customer
	@GetMapping("/getcustomersdetails")
	public List<Customer> getallCustomers() {
		return cservice.getAll();
	}
	
	//Get by id
	@GetMapping("/getcustomer/{id}")
	public Customer getCustomer(@PathVariable int id) {
		return cservice.getCustomer(id);	
	}
	
	//Save new Customer
	@PostMapping("/updatecustomer")
	public Customer updateCustomer(@RequestBody Customer s) {
		return cservice.update(s);
	}
	
	//Delete a customer
	@DeleteMapping("/deletecustomer/{id}")
	public String deletecustomer(@PathVariable int id) {
		cservice.deleteCustomer(id);
		return "Deleted successfully";
	}
}
