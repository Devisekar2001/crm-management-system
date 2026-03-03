package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CrmRepository extends JpaRepository<Customer, Integer> {

}
