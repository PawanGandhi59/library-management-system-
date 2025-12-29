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
	private UserRepo userRepository;
	private ModelMapper modelmapper;
	public UserService(UserRepo ur,ModelMapper modelmapper) {
		this.userRepository=ur;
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
		UserEntity save = userRepository.save(map);
		return modelmapper.map(save, UserDto.class);	
	}
	
	public List<UserDto> getAllActiveUsers(){
		List<UserEntity> allByStatus = userRepository.findAllByStatus(UserStatus.ACTIVE);
		List<UserDto> list = allByStatus.stream().map(ue->modelmapper.map(ue,UserDto.class)).toList();
		return list;
	}
	
	public List<UserDto> getAllInactiveUsers(){
		List<UserEntity> byStatus = userRepository.findAllByStatus(UserStatus.INACTIVE);
		List<UserDto> list = byStatus.stream().map(ue->modelmapper.map(ue,UserDto.class)).toList();
		return list;
	}
	
	public Optional<UserDto> getUserById(Integer id) {
		Optional<UserEntity> byIdAndStatus = userRepository.findByIdAndStatus(id,UserStatus.ACTIVE);
		return byIdAndStatus.map(ue->modelmapper.map(ue, UserDto.class));
	}
	
	@Transactional
	public Optional<UserDto> markAsActiveById(Integer id){
		Optional<UserEntity> byIdAndStatus = userRepository.findByIdAndStatus(id,UserStatus.INACTIVE);
		if(byIdAndStatus.isEmpty()) {return Optional.empty();}
		UserEntity user = byIdAndStatus.get();
		user.setStatus(UserStatus.ACTIVE);
		UserEntity save = userRepository.save(user);
		UserDto map = modelmapper.map(save,UserDto.class);
		return Optional.of(map);
	}
	
	@Transactional
	public Optional<UserDto> markAsInactiveById(Integer id){
		Optional<UserEntity> byIdAndStatus = userRepository.findByIdAndStatus(id,UserStatus.ACTIVE);
		if(byIdAndStatus.isEmpty()) {return Optional.empty();}
		UserEntity user = byIdAndStatus.get();
		user.setStatus(UserStatus.INACTIVE);
		UserEntity save = userRepository.save(user);
		UserDto map = modelmapper.map(save,UserDto.class);
		return Optional.of(map);
	}
	
	public Optional<UserDto> updateUserById(Integer id,UserDto ud){
		Optional<UserEntity> status = userRepository.findByIdAndStatus(id,UserStatus.ACTIVE);
		if(status.isEmpty()) {return Optional.empty();}
		UserEntity entity = status.get();
		entity.setAdhaar(ud.getAdhaar());
		//entity.setDateofmembership(ud.getDateofmembership());
		entity.setDob(ud.getDob());
		entity.setEmail(ud.getEmail());
		entity.setFname(ud.getFname());
		entity.setLname(ud.getLname());
		entity.setNumber(ud.getNumber());
		UserEntity save = userRepository.save(entity);
		UserDto map = modelmapper.map(save,UserDto.class);
		return Optional.of(map);
		
	}
	
	public ApiResponse<List<UserDto>> getUsersByMonth(LocalDate date){
		if(date.isAfter(LocalDate.now())) {return new ApiResponse<List<UserDto>>(false,"Date cannot be in future",null);}
		List<UserEntity> list = userRepository.findinactiveusersbymonth(date);
		List<UserDto> l=list.stream().map(ue->modelmapper.map(ue,UserDto.class)).toList();
		return new ApiResponse<>(true, "success",l);
	}
	
	public List<UserDto> getNoBookIssueUsers(){
		List<UserEntity> list = userRepository.findnobookissueusers();
		return list.stream().map(ue->modelmapper.map(ue,UserDto.class)).toList();
		
	}
}
