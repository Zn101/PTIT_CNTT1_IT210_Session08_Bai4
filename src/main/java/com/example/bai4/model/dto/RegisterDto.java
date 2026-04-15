package com.example.bai4.model.dto;

import com.example.bai4.custom_validator.FieldsValueMatch;
import jakarta.validation.constraints.NotBlank;

@FieldsValueMatch(field = "password", fieldMatch = "confirmPassword", message = "mật khẩu xác nhận không trùng khớp")
public class RegisterDto {

    @NotBlank(message = "tên đăng nhập không được trống")
    private String username;

    @NotBlank(message = "mật khẩu không được trống")
    private String password;

    @NotBlank(message = "mật khẩu xác nhận không được trống")
    private String confirmPassword;

    public RegisterDto() {}

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
}