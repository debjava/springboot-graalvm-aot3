package com.ddlab.rnd.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ddlab.rnd.entity.Employee;
import com.ddlab.rnd.service.BusinessService;

@RestController
@RequestMapping("/api")
public class EmpController {
	
	@Autowired
	private BusinessService businessService;
	
	@GetMapping("/emp/{id}")
	public Employee getEmpById(@PathVariable int id) {
		return businessService.getEmployeeById(id);
	}

}
