package com.exam.service;

import com.exam.entity.User;
import com.exam.entity.UserRole;

import java.util.Set;

public interface UserService {
    //create User
    public User createUser(User user, Set<UserRole> userRoles) throws Exception;

   //get User
    public User getUser(String username);

    //delete user
    public void deleteUser(Long userId);

    //update User
    // update user
    public User updateUser(User user) throws Exception;

}
