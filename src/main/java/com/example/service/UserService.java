package com.example.service;

import java.beans.Transient;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.dto.ApiResponse;
import com.example.dto.UserDto;
import com.example.entity.UserEntity;
import com.example.entity.UserStatus;
import com.example.repository.UserRepo;

import jakarta.transaction.Transactional;

@Service
public class UserService {
	private UserRepo ur;
	private ModelMapper modelmapper;
	public UserService(UserRepo ur,ModelMapper modelmapper) {
		this.ur=ur;
		this.modelmapper=modelmapper;
	}
	
	public UserDto save(UserDto ud) {
		UserEntity map = new UserEntity();
		map.setAdhaar(ud.getAdhaar());
		map.setDob(ud.getDob());
		map.setEmail(ud.getEmail());
		map.setFname(ud.getFname());
		map.setLname(ud.getLname());
		map.setNumber(ud.getNumber());
		UserEntity save = ur.save(map);
		return modelmapper.map(save, UserDto.class);	
	}
	
	public List<UserDto> getallactiveusers(){
		List<UserEntity> allByStatus = ur.findAllByStatus(UserStatus.active);
		List<UserDto> list = allByStatus.stream().map(ue->modelmapper.map(ue,UserDto.class)).toList();
		return list;
	}
	
	public List<UserDto> getallinactiveusers(){
		List<UserEntity> byStatus = ur.findAllByStatus(UserStatus.inactive);
		List<UserDto> list = byStatus.stream().map(ue->modelmapper.map(ue,UserDto.class)).toList();
		return list;
	}
	
	public Optional<UserDto> getuserbyid(Integer id) {
		Optional<UserEntity> byIdAndStatus = ur.findByIdAndStatus(id,UserStatus.active);
		return byIdAndStatus.map(ue->modelmapper.map(ue, UserDto.class));
	}
	
	@Transactional
	public Optional<UserDto> markasactivebyid(Integer id){
		Optional<UserEntity> byIdAndStatus = ur.findByIdAndStatus(id,UserStatus.inactive);
		if(byIdAndStatus.isEmpty()) {return Optional.empty();}
		UserEntity user = byIdAndStatus.get();
		user.setStatus(UserStatus.active);
		UserEntity save = ur.save(user);
		UserDto map = modelmapper.map(save,UserDto.class);
		return Optional.of(map);
	}
	
	@Transactional
	public Optional<UserDto> markasinactivebyid(Integer id){
		Optional<UserEntity> byIdAndStatus = ur.findByIdAndStatus(id,UserStatus.active);
		if(byIdAndStatus.isEmpty()) {return Optional.empty();}
		UserEntity user = byIdAndStatus.get();
		user.setStatus(UserStatus.inactive);
		UserEntity save = ur.save(user);
		UserDto map = modelmapper.map(save,UserDto.class);
		return Optional.of(map);
	}
	
	public Optional<UserDto> updateuserbyid(Integer id,UserDto ud){
		Optional<UserEntity> status = ur.findByIdAndStatus(id,UserStatus.active);
		if(status.isEmpty()) {return Optional.empty();}
		UserEntity entity = status.get();
		entity.setAdhaar(ud.getAdhaar());
		//entity.setDateofmembership(ud.getDateofmembership());
		entity.setDob(ud.getDob());
		entity.setEmail(ud.getEmail());
		entity.setFname(ud.getFname());
		entity.setLname(ud.getLname());
		entity.setNumber(ud.getNumber());
		UserEntity save = ur.save(entity);
		UserDto map = modelmapper.map(save,UserDto.class);
		return Optional.of(map);
		
	}
	
	public ApiResponse<List<UserDto>> getusersbymonth(LocalDate date){
		if(date.isAfter(LocalDate.now())) {return new ApiResponse<List<UserDto>>(false,"Date cannot be in future",null);}
		List<UserEntity> list = ur.findinactiveusersbymonth(date);
		List<UserDto> l=list.stream().map(ue->modelmapper.map(ue,UserDto.class)).toList();
		return new ApiResponse<>(true, "success",l);
	}
	
	public List<UserDto> getnobookissueusers(){
		List<UserEntity> list = ur.findnobookissueusers();
		return list.stream().map(ue->modelmapper.map(ue,UserDto.class)).toList();
		
	}
}
