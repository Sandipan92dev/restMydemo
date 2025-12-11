package com.rest.webservices.employee;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code= HttpStatus.NOT_FOUND)
public class UserNotFoundExceptation extends RuntimeException {
	
	public UserNotFoundExceptation (String message) { // create a constructor to accepting the exception message
		super(message); // so we have constructor which accepts the message and passes it to super which is RuntimeException
	}
}


/* But after this setup we still get 500 response in browser whitelable(type=Internal Server Error, status=500)). so best option when get 
 * When something is not found its best to return 404. For that use annotation @ResponseStatus
 * 
 * NOW the result shows in white lable page  
 * "There was an unexpected error (type=Not Found, status=404). NO PRODUCT FOUND: 3567"
 * 
 * Most of the times you don't want all the exception trace to be present. What I'll do now, is I'll go back to my "pom.xml",
 * and over here, I would comment dev tools.
 * 
 * NOTE:  when you run a packaged application like that, dev tools is automatically disabled.
 * */

