package com.FitnessTracker.ServerSide.DTO;

import lombok.Data;

@Data
public class UserDTO {
    private String userId;
    private String username;
    private String email;
    private String password;
}
