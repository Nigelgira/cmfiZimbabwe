package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.controller;


import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.User;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.pojo.login.CreatePasswordReq;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user") // base path for views
public class UserController {

    @Autowired
    private UserServiceImpl userServiceImpl;

    // Example: List all users (admin only)
    @GetMapping("/all")
//    @PreAuthorize("hasRole('ADMIN')")
    public String getAllUsers(Model model) {
        List<User> users = userServiceImpl.getAllUsers();
        model.addAttribute("users", users);
        return "userdetails";
    }

    // Edit user page (if needed)
    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable Long id, Model model) {
        User user = userServiceImpl.getUserById(id);
        model.addAttribute("updatedUser", user);
        return "edit_user";
    }

    // Handle user update
    @PostMapping("/update/{id}")
    public String updateUser(@PathVariable Long id, @ModelAttribute("updatedUser") User updatedUser, Model model) {
        try {
            User user = userServiceImpl.updateUser(id, updatedUser);
            model.addAttribute("message", "User updated successfully");
            return "edit_user";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            // To re-display the form, add 'updatedUser' back to the model
            model.addAttribute("updatedUser", updatedUser);
            // Also add 'user' for URL construction if needed
            model.addAttribute("user", userServiceImpl.findById(id));
            return "edit_user";
        }
    }
    // Delete user
    @PostMapping("/delete/{id}")
//    @PreAuthorize("hasRole('ADMIN')")
    public String deleteUser(@PathVariable Long id, Model model) {
        try {
            userServiceImpl.deleteUser(id);
            return "redirect:/user/all"; // redirect after deletion
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "user/list"; // or an error page
        }
    }

    // View individual user
    @GetMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN')")
    public String getUserById(@PathVariable Long id, Model model) {
        try {
            User user = userServiceImpl.getUserById(id);
            model.addAttribute("user", user);
            return "user/view"; // your thymeleaf template for viewing user
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "user/list"; // or an error page
        }
    }

    // Show create password form
    @GetMapping("/create-password")
    public String showCreatePasswordForm(Model model) {
        model.addAttribute("createPasswordReq", new CreatePasswordReq());
        return "create-password"; // thymeleaf template for create password form
    }

    // Handle create password form submission
    @PostMapping("/create-password")
    public String createPassword(@ModelAttribute("createPasswordReq") CreatePasswordReq req, Model model) {
        try {
            System.out.println("Attempting to reset password for email: " + req.getEmail() + ", name: " + req.getUsername());

            // Call resetPassword with parameters in the correct order
            userServiceImpl.resetPassword(req.getUsername(), req.getEmail(), req.getPassword());

            model.addAttribute("message", "Password successfully created");
            return "redirect:/auth/login"; // or redirect to login page
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "redirect:/user/create-password"; // show form again
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred: " + e.getMessage());
            return "redirect:/user/create-password";
        }
    }}