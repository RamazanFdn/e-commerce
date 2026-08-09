package com.ecommerce.service;

import com.ecommerce.dto.DtoUser;
import com.ecommerce.dto.DtoUserIU;

public interface IRegisterService {

    public DtoUser register(DtoUserIU dtoUserIU);

}
