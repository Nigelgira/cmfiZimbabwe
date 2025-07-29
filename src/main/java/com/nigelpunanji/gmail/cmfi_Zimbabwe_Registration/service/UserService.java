package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service;





import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.User;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.pojo.login.CreateUserReq;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.pojo.login.Response;

import java.util.List;

public interface UserService {
    Response login(String username, String password); // Changed email to username for consistency
    List<User> getAllUsers();
    User createUser(CreateUserReq createUserReq);
    User updateUser(Long id, User updatedUser);
    void deleteUser(Long id);
    User getUserById(Long id);
    void resetPassword(String username, String email, String password);
}