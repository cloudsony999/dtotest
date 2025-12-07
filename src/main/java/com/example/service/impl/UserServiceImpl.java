package com.example.service.impl;

import com.example.dto.UserDto;
import com.example.entity.User;
import com.example.repository.UserRepository;
import com.example.service.UserService;
import com.example.utility.Converter;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {


private final UserRepository userRepository;
private ModelMapper modelMapper;

    @Override
    public UserDto createUser(UserDto userdto) {
      // User saved=userRepository.save(Converter.createUser(userdto));
        //User u=userRepository.save(modelMapper.map(userdto, User.class));
       return modelMapper.map(userRepository.save(modelMapper.map(userdto, User.class)),UserDto.class);

    }
}
