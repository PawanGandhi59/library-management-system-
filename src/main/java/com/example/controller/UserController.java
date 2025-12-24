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
	private UserService us;
	public UserController(UserService us) {
		this.us=us;
	}
	@PostMapping("/create")
	public ResponseEntity<UserDto> create(@Valid @RequestBody UserDto ud){
		UserDto save = us.save(ud);
		return ResponseEntity.status(HttpStatus.CREATED).body(save);
	}
	
	@GetMapping("/getallactiveusers")
	public ResponseEntity<List<UserDto>> getallactiveusers(){
		List<UserDto> list = us.getallactiveusers();
		return ResponseEntity.ok(list);
	}
	
	@GetMapping("/getallinactiveusers")
	public ResponseEntity<List<UserDto>> getallinactiveusers(){
		List<UserDto> list = us.getallinactiveusers();
		return ResponseEntity.ok(list);
	}
	
	@GetMapping("/getuserbyid/{id}")
	public ResponseEntity<UserDto> getuserbyid(@PathVariable Integer id){
		Optional<UserDto> getuserbyid = us.getuserbyid(id);
		if(getuserbyid.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
		return ResponseEntity.ok(getuserbyid.get());
	}
	
	@PutMapping("/markasactivebyid/{id}")
	public ResponseEntity<UserDto> markasactivebyid(@PathVariable Integer id){
		Optional<UserDto> markasactivebyid = us.markasactivebyid(id);
		if(markasactivebyid.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
		return ResponseEntity.ok(markasactivebyid.get());
	}
	
	@PutMapping("/markasinactivebyid/{id}")
	public ResponseEntity<UserDto> markasinactivebyid(@PathVariable Integer id){
		Optional<UserDto> markasactivebyid = us.markasinactivebyid(id);
		if(markasactivebyid.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
		return ResponseEntity.ok(markasactivebyid.get());
	}
	
	@PutMapping("/updateuserbyid/{id}")
	public ResponseEntity<UserDto> updateuserbyid(@Valid @PathVariable Integer id,@RequestBody UserDto ud){
		Optional<UserDto> updateuserbyid = us.updateuserbyid(id, ud);
		if(updateuserbyid.isEmpty()) {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();}
		return ResponseEntity.ok(updateuserbyid.get());
	}
	
	@GetMapping("/getinactiveusersbymonth")
	public ResponseEntity<ApiResponse<List<UserDto>>> getinactiveusersbymonth(){
		ApiResponse<List<UserDto>> getusersbymonth = us.getusersbymonth(LocalDate.now().minusMonths(2));
		if(!getusersbymonth.isSuccess()) {return ResponseEntity.badRequest().body(getusersbymonth);}
		return ResponseEntity.ok(getusersbymonth);
	}
	
	@GetMapping("/getnobookissueusers")
	public ResponseEntity<List<UserDto>> getnobookissueusers(){
		List<UserDto> list = us.getnobookissueusers();
		return ResponseEntity.ok(list);
	}
}
