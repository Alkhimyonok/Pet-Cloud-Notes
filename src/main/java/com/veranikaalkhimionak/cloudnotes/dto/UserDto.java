package com.veranikaalkhimionak.cloudnotes.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private Long id;

    @NotBlank(message = "Email can not be null or blank")
    private String email;

    @NotBlank(message = "Password can not be null or blank")
    private String password;

    private Date registrationDate;

    @NotBlank(message = "Role can not be null or blank")
    //todo: validator or enum
    private String role;
}
