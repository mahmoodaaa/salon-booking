package com.microservice.user.service.service;

import com.microservice.user.service.exception.UserException;
import com.microservice.user.service.model.entity.User;

import java.util.List;

public interface UserService {
    User getUserByEmail(String email) throws UserException;
    User getUserFromJwtToken(String jwt) throws Exception;
    User getUserById(Long id) throws UserException;
    List<User> getAllUsers();
}
