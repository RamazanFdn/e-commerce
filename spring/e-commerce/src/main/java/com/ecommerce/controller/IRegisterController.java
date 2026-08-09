package com.ecommerce.controller;

import com.ecommerce.dto.DtoUser;
import com.ecommerce.dto.DtoUserIU;

public interface IRegisterController {
    public DtoUser register(DtoUserIU dtoUserIU);
}
