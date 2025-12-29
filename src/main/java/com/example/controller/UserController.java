package com.example.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.ApiResponse;
import com.example.dto.UserDto;
import com.example.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
	private UserService userService;
	public UserController(UserService us) {
		this.userService=us;
	}
	@PostMapping("/create")
	public ResponseEntity<UserDto> create(@Valid @RequestBody UserDto ud){
		UserDto save = userService.save(ud);
		return ResponseEntity.status(HttpStatus.CREATED).body(save);
	}
	
	@GetMapping("/activeusers")
	public ResponseEntity<List<UserDto>> getAllActiveUsers(){
		List<UserDto> list = userService.getAllActiveUsers();
		return ResponseEntity.ok(list);
	}
	
	@GetMapping("/inactiveusers")
	public ResponseEntity<List<UserDto>> getaAllInactiveUsers(){
		List<UserDto> list = userService.getAllInactiveUsers();
		return ResponseEntity.ok(list);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<UserDto> getUserById(@PathVariable Integer id){
		Optional<UserDto> getuserbyid = userService.getUserById(id);
		if(getuserbyid.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
		return ResponseEntity.ok(getuserbyid.get());
	}
	
	@PutMapping("/activate/{id}")
	public ResponseEntity<UserDto> markAsActiveById(@PathVariable Integer id){
		Optional<UserDto> markasactivebyid = userService.markAsActiveById(id);
		if(markasactivebyid.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
		return ResponseEntity.ok(markasactivebyid.get());
	}
	
	@PutMapping("/deactivate/{id}")
	public ResponseEntity<UserDto> markAsInactiveById(@PathVariable Integer id){
		Optional<UserDto> markasactivebyid = userService.markAsInactiveById(id);
		if(markasactivebyid.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
		return ResponseEntity.ok(markasactivebyid.get());
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<UserDto> updateUserById(@Valid @PathVariable Integer id,@RequestBody UserDto ud){
		Optional<UserDto> updateuserbyid = userService.updateUserById(id, ud);
		if(updateuserbyid.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
		return ResponseEntity.ok(updateuserbyid.get());
	}
	
	@GetMapping("/inactiveusersbymonth")
	public ResponseEntity<ApiResponse<List<UserDto>>> getInactiveUsersByMonth(){
		ApiResponse<List<UserDto>> getusersbymonth = userService.getUsersByMonth(LocalDate.now().minusMonths(2));
		if(!getusersbymonth.isSuccess()) {return ResponseEntity.badRequest().body(getusersbymonth);}
		return ResponseEntity.ok(getusersbymonth);
	}
	
	@GetMapping("/nobookissueusers")
	public ResponseEntity<List<UserDto>> getNoBookIssueUsers(){
		List<UserDto> list = userService.getNoBookIssueUsers();
		return ResponseEntity.ok(list);
	}
}
