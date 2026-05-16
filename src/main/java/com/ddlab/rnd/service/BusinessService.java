package com.ddlab.rnd.service;

import com.ddlab.rnd.entity.Employee;
import org.springframework.stereotype.Service;

@Service
public interface BusinessService {
	
	Employee getEmployeeById(int id);

}
