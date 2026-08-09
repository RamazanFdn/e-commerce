package com.ecommerce.controller.impl;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.controller.IRegisterController;
import com.ecommerce.dto.DtoUser;
import com.ecommerce.dto.DtoUserIU;
import com.ecommerce.service.impl.RegisterServiceImpl;

import jakarta.validation.Valid;

@RestController
public class RegisterControllerImpl implements IRegisterController {

    private final RegisterServiceImpl registerService;

    RegisterControllerImpl(RegisterServiceImpl registerService) {
        this.registerService = registerService;
    }

    @Override
    @PostMapping("/register")
    public DtoUser register(@Valid @RequestBody DtoUserIU dtoUserIU) {
        return registerService.register(dtoUserIU);
    }
}