package com.rest.webservices.employee;

import org.springframework.stereotype.Component;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
// we need to handle spring to manage this dao service for that add @component
@Component
public class EmployeeDaoService {

private static List<Employee> Em = new ArrayList<>();
private static int userCount = 0;
	static {
		Em.add(new Employee (++userCount,"Sandipan",LocalDate.now().minusYears(20)));
		Em.add(new Employee (++userCount,"Sandip",LocalDate.now().minusYears(11)));
		Em.add(new Employee (++userCount,"Amit",LocalDate.now().minusYears(8)));
	}
	
	public List<Employee> findAllData(){
		return Em;
	}
	
	public Employee findData(int id) {
		Predicate<? super Employee> predicate = employee -> employee.getId().equals(id);
		//return Em.stream().filter(predicate).findFirst().get();
		// to return proper Error exception handling change start from here.
		
		return Em.stream().filter(predicate).findFirst().orElse(null); // but if only keep null no data shown in page so go to getdata() and make change.
	}
	
		/*-------------------------------------------------------------------------------------------------*/	
	public Employee  save(Employee employee) {
		employee.setId(++userCount);
		Em.add(employee);
		return employee;
	}

}
