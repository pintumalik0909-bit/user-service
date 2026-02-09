package com.flybondi.user_service.dto;

import lombok.Data;

@Data
public class UserRequest {
    private String email;
    private String fullName;
    private String phone;
    private String address;
}
