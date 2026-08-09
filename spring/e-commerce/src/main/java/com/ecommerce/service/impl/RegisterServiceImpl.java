package com.ecommerce.service.impl;

import java.util.Date;

import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.DtoUser;
import com.ecommerce.dto.DtoUserIU;
import com.ecommerce.model.User;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.service.IRegisterService;

@Service
public class RegisterServiceImpl implements IRegisterService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    RegisterServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override

    public DtoUser register(DtoUserIU dtoUserIU) {

        DtoUser dtoUser = new DtoUser();
        User user = new User();
        user.setCreateDate(new Date());

        BeanUtils.copyProperties(dtoUserIU, user);
        user.setPassword(passwordEncoder.encode(dtoUserIU.getPassword()));
        User dbUser = userRepository.save(user);
        System.out.println(dbUser + " " + dtoUserIU);
        BeanUtils.copyProperties(dbUser, dtoUser);

        return dtoUser;
    }

}
