package com.sidlogics.user_service.service;

import com.sidlogics.user_service.dto.LoginDto;
import com.sidlogics.user_service.dto.SignUpDto;
import com.sidlogics.user_service.dto.UserDto;
import com.sidlogics.user_service.entity.User;
import com.sidlogics.user_service.exception.BadRequestException;
import com.sidlogics.user_service.repository.UserRepository;
import com.sidlogics.user_service.utils.PasswordEncryptionUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final ModelMapper modelMapper;

    private final JwtService jwtService;


    public UserDto signup(SignUpDto signUpDto) {
        Boolean userExists = userRepository.existsByEmail(signUpDto.getEmail());
        if(userExists) throw new BadRequestException("User already exists, please login with the same user.");

        User user = modelMapper.map(signUpDto, User.class);
        user.setPassword(PasswordEncryptionUtil.getHashedPassword(user.getPassword()));
        user = userRepository.save(user);
        return modelMapper.map(user, UserDto.class);
    }

    public String login(LoginDto loginDto) {

        User user =  userRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new BadRequestException("User doesn't exists, please login with the different user."));

        Boolean passwordMatched = PasswordEncryptionUtil.checkPassword(loginDto.getPassword(), user.getPassword());
        if(!passwordMatched) throw new BadRequestException("Wrong password alert!");

        return jwtService.generateAccessToken(user);
    }
}
