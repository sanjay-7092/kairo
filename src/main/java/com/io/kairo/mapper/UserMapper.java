package com.io.kairo.mapper;

import com.io.kairo.datamodel.User;
import com.io.kairo.entity.UserEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toDto(UserEntity userEntity);

    UserEntity toEntity(User user);

    List<User> toDtoList(List<UserEntity> userEntity);

    List<UserEntity> toEntityList(List<User> user);

}
