package com.veranikaalkhimionak.cloudnotes.domain;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class User {
    private Integer id;
    private String email;
    private String password;
}
