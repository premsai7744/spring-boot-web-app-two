package com.premit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class IpadController {
	
	@GetMapping("/ipad/cost")
	@ResponseBody
	public String printIpadCost() {
		return "Ipad price in INR : 60000.00";
	}
}
