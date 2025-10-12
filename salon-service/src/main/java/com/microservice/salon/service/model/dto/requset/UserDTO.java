package com.microservice.salon.service.model.dto.requset;

import lombok.*;

@Setter
@Getter
public class UserDTO {
    private Long id;
    private String fullName;
    private String email;
    private String role;
}
