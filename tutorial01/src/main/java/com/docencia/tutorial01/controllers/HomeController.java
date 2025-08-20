package com.docencia.tutorial01.controllers;


import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;


@Controller

public class HomeController {


@GetMapping("/")

public String index(Model model) {

model.addAttribute("title", "Welcome to Spring Boot");

model.addAttribute("subtitle", "An Spring Boot Eafit App");

return "home/index";

}

@GetMapping("/about")

public String about(Model model) {

model.addAttribute("title", "About Us - Online Store");

model.addAttribute("subtitle", "About Us");

model.addAttribute("description", "This is an about page ...");

model.addAttribute("author", "Developed by: Juan Pablo Rua");

return "home/about";

}

@GetMapping("/contact")

public String contact(Model model) {
model.addAttribute("title", "Contact Us - Online Store");
model.addAttribute("subtitle", "Contact Us");
model.addAttribute("description", "This is a contact page ...");
model.addAttribute("email", "fakemail@gmial.com"); 
model.addAttribute("phone", "123-456-7890");
model.addAttribute("address", "cra 99 #33-22 Medellin, Colombia");   
return "home/contact";
}

}