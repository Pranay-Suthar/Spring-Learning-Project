package com.ultima.maxima.dto;

import lombok.Data;

@Data
public class PasswordChangeRequest {
    private String newPassword;
    private String oldPassword;
}
