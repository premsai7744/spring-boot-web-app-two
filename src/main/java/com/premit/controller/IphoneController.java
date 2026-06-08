package com.premit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class IphoneController {
	
	@GetMapping("/message")
	@ResponseBody
	public String printIphoneMessage() {
		return "Welcome to Iphone world.";
	}
	
	@GetMapping("/cost")
	@ResponseBody
	public String printIphone17Cost() {
		return "Price in INR:82000.00";
	}
}
