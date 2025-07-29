package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.controller;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.User;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.pojo.login.CreateUserReq;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.pojo.login.Request;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.pojo.login.Response;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service.UserServiceImpl;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserServiceImpl userService;

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("request", new Request());
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute("request") Request loginRequest, HttpSession session, Model model) {
        try {
            Response response = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
            User userInfo = response.getUser();

            // Store username in session
            session.setAttribute("username", userInfo.getUsername());
            session.setAttribute("authToken", response.getToken());
            String role = String.valueOf(userInfo.getRole());

            List<SimpleGrantedAuthority> authorities = new ArrayList<>();
            if ("ROLE_USER".equalsIgnoreCase(role)) {
                authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
            } else if ("ROLE_ADMIN".equalsIgnoreCase(role)) {
                authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
            } else if ("ROLE_LEADER".equalsIgnoreCase(role)) {
                authorities.add(new SimpleGrantedAuthority("ROLE_LEADER"));
            }

            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(userInfo.getUsername(), null, authorities);

            SecurityContextHolder.getContext().setAuthentication(authToken);

            String authRole = authorities.get(0).getAuthority();
            if ("ROLE_ADMIN".equals(authRole)) {
                return "redirect:/people";
            } else if ("ROLE_USER".equals(authRole)) {
                return "redirect:/house";
            } else if ("ROLE_LEADER".equals(authRole)) {
                return "redirect:/stats";
            } else {
                return "redirect:/auth/login"; // fallback
            }

        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "login";
        }
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("createUserReq", new CreateUserReq());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("createUserReq") CreateUserReq createUserReq, Model model) {
        User newUser = userService.createUser(createUserReq);
        if (newUser != null) {
            model.addAttribute("message", "User created successfully");
            return "redirect:/auth/login";
        } else {
            model.addAttribute("error", "User creation failed");
            return "register";
        }
    }
}