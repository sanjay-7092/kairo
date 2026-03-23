package com.io.kairo.service;

import com.io.kairo.datamodel.User;
import com.io.kairo.entity.UserEntity;
import com.io.kairo.enums.UserStatus;
import com.io.kairo.mapper.UserMapper;
import com.io.kairo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserMapper userMapper;

    private final UserRepository userRepository;

    public UserService(UserMapper userMapper, UserRepository userRepository) {
        this.userMapper = userMapper;
        this.userRepository = userRepository;
    }

    /**
     * Get All Users List
     */
    public List<User> getAllUsers() {
        List<UserEntity> userEntityList = userRepository.findAll();
        return userMapper.toDtoList(userEntityList);
    }

    /**
     * @param id -> Id of user to be fetched
     * @return -> returns user for the specific Id or throws exception if user not found
     */
    public User getUserById(Long id) {
        UserEntity userEntity = getUserEntityById(id);
        return userMapper.toDto(userEntity);
    }

    /**
     * Creates a new user for the provided payload
     *
     * @param user -> new user data to be created
     * @return -> created user's data model is returned
     */
    public User createUser(User user) {
        UserEntity userEntity = userMapper.toEntity(user);
        UserEntity savedUser = userRepository.save(userEntity);
        return userMapper.toDto(savedUser);
    }

    /**
     * Activate a user
     *
     * @param id -> Id of user to be activated
     * @return -> activated user's data model
     */
    public User activateUser(Long id) {
        UserEntity userEntity = getUserEntityById(id);
        if (userEntity.getStatus().equals(UserStatus.ACTIVE)) {
            throw new RuntimeException("User is Already Activated Active");
        }
        userEntity.setStatus(UserStatus.ACTIVE);
        return userMapper.toDto(userRepository.save(userEntity));
    }


    /**
     * Deactivate a user
     *
     * @param id -> Id of user to be deactivated
     * @return -> deactivated user's data model
     */
    public User deactivateUser(Long id) {
        UserEntity userEntity = getUserEntityById(id);
        if (!(userEntity.getStatus().equals(UserStatus.ACTIVE) ||
                userEntity.getStatus().equals(UserStatus.WAIT_LIST))
        ) {
            throw new RuntimeException("User is Already Activated Active");
        }
        userEntity.setStatus(UserStatus.INACTIVE);
        return userMapper.toDto(userRepository.save(userEntity));
    }


    /**
     * Updated a user by Id
     *
     * @param user -> Latest updated user data
     * @param id   -> Id of user data to be updated
     * @return -> Updated user data model
     */
    public User updateUserById(User user, Long id) {
        getUserEntityById(id);
        UserEntity updatedUser = userMapper.toEntity(user);
        return userMapper.toDto(userRepository.save(updatedUser));
    }

    /**
     * Delete a user by Id
     *
     * @param id -> Id of user to be deleted
     */
    public void deleteUserById(Long id) {
        getUserEntityById(id);
        userRepository.deleteById(id);
    }

    /**
     * @param id -> Id of user to be fetched
     * @return -> returns User of specific id or throws exception if not found
     */
    private UserEntity getUserEntityById(Long id) {
        Optional<UserEntity> userEntityOptional = userRepository.findById(id);
        if (userEntityOptional.isEmpty()) {
            throw new RuntimeException("User Details Not Found");
        }
        return userEntityOptional.get();
    }

    /**
     * @param email ->email of the user to be fetched
     * @return ->returns the user
     */
    public User getUserByEmail(String email){
        Optional<UserEntity> userEntityOptional = userRepository.findByEmail(email);
        if(userEntityOptional.isEmpty()){
            throw new RuntimeException("User Details Not Found");
        }
        return userMapper.toDto(userEntityOptional.get());
    }

}
