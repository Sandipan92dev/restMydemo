package com.rest.webservices.employee;
import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
public class EmployeeResource {

	private EmployeeDaoService Serv; // Autowiring
	
	//I would want to make use of constructive injection.And what I would do is create a constructor in here public UserResource.
	
	public EmployeeResource (EmployeeDaoService Serv) {  // constructor 
		 this.Serv = Serv;
	}
	
	
	@GetMapping("/Employee")
	public List<Employee> GetAllData(){
		return Serv.findAllData();
	}	
	
	@GetMapping("/employee/{id}")
//	public Employee getdata(@PathVariable int id) {
//		return Serv.findData(id);
//		
//	}
	
	// make change for proper Error message if user trying to get any not existing id
	
	public Employee getdata(@PathVariable int id) {
		
		Employee employ = Serv.findData(id);
		
		if (employ==null) {
			throw new UserNotFoundExceptation("NO PRODUCT FOUND: "+id+ " ");  
			// create a class UserNotFoundExceptation for this where Runtime Exception as superclass
			
			
			
		}
		return employ;
		
	}
	
	
	
    /**
     * @return *****************************************************************************************************************/	
	// POST DATA using POST method
	//@PostMapping("/employee")
//	public void CreateEmployee(@RequestBody Employee Employee) {
//		Serv.save(Employee);
//	}
	
	// For creating correct Http response we have changed the code here
	@PostMapping("/employee")
	public ResponseEntity<Employee> CreateEmployee(@RequestBody Employee Employee) {
		//	Serv.save(Employee);
		Employee SaveEmployee = Serv.save(Employee);
		
		/*whenever you want to return a URL of a created resource 
		 * there is a specific HTTP header you need to make use of 
		 * that header is called location header
		 * 
		 * created() method actually accepts URI location
		 * */  
		URI location = ServletUriComponentsBuilder.fromCurrentRequest() // to get current request URL
        		.path("/{id}")
        		.buildAndExpand(SaveEmployee.getId())
        		.toUri();
		
		return ResponseEntity.created(location).build(); //i would like to return the status of created so use the created() and like to return response entity(build())
	// for that we have changed the return type ResponseEntity<Employee>. the type of response entity is Employee.
		
		
		// NOW if we go and hit the Talend api tester we can find the 
		//Location:	http://localhost:8080/employee/6   like this way
	}
	
	
}
