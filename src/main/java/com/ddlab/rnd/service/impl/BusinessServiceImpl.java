package com.ddlab.rnd.service.impl;

import com.ddlab.rnd.entity.Employee;
import com.ddlab.rnd.service.BusinessService;
import org.springframework.stereotype.Service;

@Service
public class BusinessServiceImpl implements BusinessService {

	@Override
	public Employee getEmployeeById(int id) {
		Employee emp = new Employee();
		emp.setId(id);
		emp.setName("John Abraham");
		return emp;
	}

}
