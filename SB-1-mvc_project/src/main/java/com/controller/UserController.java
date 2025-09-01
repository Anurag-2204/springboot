package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.DTO.dtoInfo;
import com.Entity.User;
import com.Service.UserService;

@Controller
public class UserController {

	@RequestMapping(value = "/")
	public String welcome() {
		System.out.println("this is first request");
		return "index";

	}

	@Autowired
	private UserService us;

	@RequestMapping(value = "/reg")
	public String sigUp(@ModelAttribute User user, Model model) {
		System.out.println("i am in controller layer");
		model.addAttribute("message", "User registered successfully! Please login.");
		us.register(user);
		return "success";

	}

	@RequestMapping(value = "/login")
	public String login(@RequestParam("uName") String un, @RequestParam("uPassword") String ps,
			@RequestParam("role") String role, Model model) {
		System.out.println("i am in controller layer" + un + " " + ps);

		if ("ADMIN".equalsIgnoreCase(role)) {
			System.out.println("i am in controller layer" + un + " " + ps);
			List<User> uList = us.adminLog(un, ps);
			model.addAttribute("msg", uList);
			return "success";
		} else {
			dtoInfo udto = us.login(un, ps);
			model.addAttribute("data", udto);
			return "usersuccess";
		}
	}
	
	@RequestMapping(value = "/del")
	public String deleteUser(@RequestParam("uid") int uid, Model model) {

		System.out.println("I am in Contoller layer" + uid);

		List<User> allUsers = us.deleteUserById(uid);

		model.addAttribute("msg", allUsers);

		return "success";

	}
	

	@RequestMapping(value = "/edit")
	public String getUserById(@RequestParam("uid") int uid, Model model) {

		System.out.println("I am in Contoller layer" + uid);

		User user = us.getUserByIdInService(uid);

		model.addAttribute("user", user);

		return "update";

	}
	
	@RequestMapping(value = "/update")
	public String updateUser(@ModelAttribute User user,Model model) {
		System.out.println("i am in controller layer");
		List<User> allUsers=us.updateUserSer(user);
		model.addAttribute("msg",allUsers);
		return "success";
		
	}
}
