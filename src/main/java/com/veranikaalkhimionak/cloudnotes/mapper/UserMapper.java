package com.veranikaalkhimionak.cloudnotes.mapper;

import com.veranikaalkhimionak.cloudnotes.dto.UserDto;
import com.veranikaalkhimionak.cloudnotes.entity.UserEntity;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public abstract class UserMapper {

    public abstract UserEntity mapToEntity(UserDto dto);

    public abstract UserDto mapToDto(UserEntity entity);
}
