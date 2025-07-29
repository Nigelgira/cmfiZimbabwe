package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.User;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.pojo.login.CreateUserReq;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.pojo.login.Response;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.repository.UserRepository;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.security.JwtUtilis;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtUtilis jwtUtilis;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, AuthenticationManager authenticationManager, JwtUtilis jwtUtilis, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtUtilis = jwtUtilis;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User createUser(CreateUserReq createUserReq) {
        User user = new User();
        user.setUsername(createUserReq.getEcNumber());
        user.setEcNumber(createUserReq.getEcNumber());
        user.setName(createUserReq.getName());
        user.setEmail(createUserReq.getEmail());
        user.setRole(createUserReq.getRole());
        user.setStatus(createUserReq.getStatus());
        user.setSchool(createUserReq.getSchool());
//        user.setLevels(createUserReq.getLevel());
        String defaultPassword = "Dzidzo";
        String hashedPassword = passwordEncoder.encode(defaultPassword);
        user.setPassword(hashedPassword);

        return userRepository.save(user);
    }

    @Override
    public User updateUser(Long id, User updatedUser) {
        User existingUser = (User) userRepository
                .findById(id)
                .orElseThrow(() -> new IllegalStateException("User with id " + id + " not found"));

        existingUser.setName(updatedUser.getName());
        existingUser.setEcNumber(updatedUser.getEcNumber());
        existingUser.setSchool(updatedUser.getSchool());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setRole(updatedUser.getRole());
        existingUser.setSchool(updatedUser.getSchool());
        existingUser.setLevels(updatedUser.getLevels());
        existingUser.setStatus(updatedUser.getStatus());
        userRepository.save(existingUser);
        return existingUser;
    }

    @Override
    public void deleteUser(Long id) {
        // Attempt to find the user by their ID
        User existingUser = getUserById(id);
        userRepository.delete(existingUser);
    }

    @Override
    public Response login(String username, String password) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        log.info("Authenticated: {}, {}", authentication.isAuthenticated(), authentication.getName());

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("User with username: " + username + " not found"));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = jwtUtilis.generateToken(user);
        return new Response(token, user);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("User not found " + id));
    }


    @Override
    public void resetPassword(String username, String email, String password) {
        String normalizedEmail = email.trim().toLowerCase();
        User user = userRepository.findByEmailIgnoreCase(normalizedEmail);
        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }
        if (!user.getUsername().equals(username)) {
            throw new IllegalArgumentException("Username and email do not match");
        }
        // Hash the password
        String hashedPassword = passwordEncoder.encode(password);
        user.setPassword(hashedPassword);
        userRepository.save(user);
    }


    public Object findById(Long id) {
        return userRepository.findById(id).get();
    }
}