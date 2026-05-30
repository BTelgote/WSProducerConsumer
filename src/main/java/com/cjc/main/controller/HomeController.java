package com.cjc.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.cjc.main.model.Student;

import ch.qos.logback.core.util.ContentTypeUtil;

@RestController
@CrossOrigin("*")
public class HomeController {

	
	@Autowired
	RestTemplate rt;
	
	
	/*
	 * @RequestMapping(value = "/getdata/{uname}/{password}") public List
	 * getdata(@PathVariable("uname") String un,@PathVariable("password") String
	 * pass) { System.out.println("Username"+un);
	 * System.out.println("Password"+pass);
	 * 
	 * String url="http://localhost:8085/getAllData"; List l=rt.getForObject(url,
	 * List.class);
	 * 
	 * return l; }
	 */
	
	
	@RequestMapping(value = "/getdata",method = RequestMethod.POST)
	public List getdata(@RequestBody() Student s)
	{
		System.out.println("Username"+s.getUname());
		System.out.println("Password"+s.getPass());
		System.out.println("Mobile"+s.getMobile());
		System.out.println("Address"+s.getAddr());
		
		
		String url="http://localhost:8085/getAllData";
		List l=rt.getForObject(url, List.class);
		
		return l;
	}
}
