package com.io.kairo.mapper;

import com.io.kairo.datamodel.User;
import com.io.kairo.entity.UserEntity;
import com.io.kairo.utility.UserUtil;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "password", ignore = true)
    User toDto(UserEntity userEntity);

    @Mapping(target = "password", qualifiedByName = "encryptAndStorePassword")
    UserEntity toEntity(User user);

    List<User> toDtoList(List<UserEntity> userEntity);

    List<UserEntity> toEntityList(List<User> user);

    @Named(value = "encryptAndStorePassword")
    default String encryptAndStorePassword(String password){
        return UserUtil.encryptPassword(password);
    }

}
