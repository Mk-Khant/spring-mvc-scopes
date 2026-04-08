package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.scope.ApplicationScopedBean;
import com.example.demo.scope.RequestScopedBean;
import com.example.demo.scope.SessionScopedBean;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ScopedController {
	
	private final RequestScopedBean requestScopedBean;
	private final SessionScopedBean sessionScopedBean;
	private final ApplicationScopedBean applicationScopedBean;
	
	@RequestMapping("/")
	public String index(Model model) {
		model.addAttribute("requestValue", requestScopedBean.getValue());
		model.addAttribute("sessionValue", sessionScopedBean.getValue());
		model.addAttribute("applicationValue",applicationScopedBean.getValue());
		return "home";
	}
	
	@PostMapping("/request-value")
	public String setRequestScopedValue(@RequestParam("requestValue")int value) {
		requestScopedBean.setValue(value);
		return "forward:/";
	}
	
	@PostMapping("/session-value")
	public String setSessionScopedValue(@RequestParam("sessionValue")int value) {
		sessionScopedBean.setValue(value);
		return "redirect:/";
	}
	
	@PostMapping("/application-value")
	public String setApplicationScopedValue(@RequestParam("applicationValue")int value) {
		applicationScopedBean.setValue(value);
		return "redirect:/";
	}
}
