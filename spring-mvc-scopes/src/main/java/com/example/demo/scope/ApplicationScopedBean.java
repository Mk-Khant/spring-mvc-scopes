package com.example.demo.scope;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.ApplicationScope;

import lombok.Getter;
import lombok.Setter;

@Component
@ApplicationScope
@Getter
@Setter
public class ApplicationScopedBean {
	private int value;
}
