package com.veranikaalkhimionak.cloudnotes.service;

import com.veranikaalkhimionak.cloudnotes.dto.UserDto;
import com.veranikaalkhimionak.cloudnotes.entity.UserEntity;
import com.veranikaalkhimionak.cloudnotes.exception.UserNotFoundException;
import com.veranikaalkhimionak.cloudnotes.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@RequiredArgsConstructor
public class UserService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    //private final UserMapper userMapper;//todo: add mapStruct mapper

    public UserDto registerUser(final UserDto userDto) {
        System.out.println(userDto);
        try {
            userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
            userDto.setRegistrationDate(new Date());
            UserEntity userEntity = mapToEntity(userDto);
            System.out.println(userEntity);
            UserEntity savedEntity = userRepository.save(userEntity);
            return mapToDto(savedEntity);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            throw new UserNotFoundException("User can not be created");//todo: new custom
        }
    }

    private UserDto mapToDto(UserEntity userEntity) {
        return UserDto.builder()
                .id(userEntity.getId())
                .email(userEntity.getEmail())
                .password(userEntity.getPassword())
                .role(userEntity.getRole())
                .registrationDate(userEntity.getRegistrationDate())
                .build();
    }

    private UserEntity mapToEntity(UserDto userDto) {
        return UserEntity.builder()
                .id(userDto.getId())
                .email(userDto.getEmail())
                .password(userDto.getPassword())
                .role(userDto.getRole())
                .registrationDate(userDto.getRegistrationDate())
                .build();
    }


}
