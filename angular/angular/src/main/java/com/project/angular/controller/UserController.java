package com.project.angular.controller;
import com.project.angular.model.*;
import com.project.angular.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@CrossOrigin(origins = "http://localhost:4200") 
public class UserController {

	@Autowired
	UserRepository repo;
	
	@PostMapping("/users")
	public User addUser(@RequestBody User user) {
        return repo.save(user);
    }
	
	@GetMapping("/users")
	public List<User> getUser()
	{
		return repo.findAll();
	}
}
