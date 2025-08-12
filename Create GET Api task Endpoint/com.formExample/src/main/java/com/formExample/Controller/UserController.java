package com.formExample.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api")
public class UserController {
	
		@GetMapping("/home")
		public String getData() {
			
			return "index welcome";
		}
		
		
}
