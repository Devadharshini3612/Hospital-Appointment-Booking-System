package com.hospital.controller;

import com.hospital.model.User;
import com.hospital.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }
    
    @PostMapping("/login")
    public String login(@RequestParam String usernameOrEmail, 
                       @RequestParam String password,
                       HttpSession session,
                       RedirectAttributes redirectAttributes) {
        try {
            Optional<User> userOpt = userService.findByUsernameOrEmail(usernameOrEmail);
            
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                
                // Check if user is active
                if (!user.getIsActive()) {
                    redirectAttributes.addFlashAttribute("error", "Your account is deactivated. Please contact administrator.");
                    return "redirect:/login";
                }
                
                // Validate password
                if (userService.validatePassword(password, user.getPassword())) {
                    // Login successful
                    session.setAttribute("user", user);
                    session.setAttribute("userId", user.getId());
                    session.setAttribute("username", user.getUsername());
                    session.setAttribute("userRole", user.getRole().toString());
                    
                    redirectAttributes.addFlashAttribute("success", "Welcome back, " + user.getFirstName() + "!");
                    
                    // Redirect based on role
                    if (user.getRole().toString().equals("ADMIN")) {
                        return "redirect:/admin/dashboard";
                    } else if (user.getRole().toString().equals("DOCTOR")) {
                        return "redirect:/doctor/dashboard";
                    } else {
                        return "redirect:/";
                    }
                } else {
                    redirectAttributes.addFlashAttribute("error", "Invalid username/email or password.");
                    return "redirect:/login";
                }
            } else {
                redirectAttributes.addFlashAttribute("error", "Invalid username/email or password.");
                return "redirect:/login";
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Login failed. Please try again.");
            return "redirect:/login";
        }
    }
    
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }
    
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") User user,
                          BindingResult bindingResult,
                          @RequestParam String confirmPassword,
                          RedirectAttributes redirectAttributes) {
        try {
            // Validate form
            if (bindingResult.hasErrors()) {
                return "register";
            }
            
            // Check if passwords match
            if (!user.getPassword().equals(confirmPassword)) {
                redirectAttributes.addFlashAttribute("error", "Passwords do not match.");
                return "redirect:/register";
            }
            
            // Check if username already exists
            if (userService.findByUsername(user.getUsername()).isPresent()) {
                redirectAttributes.addFlashAttribute("error", "Username already exists.");
                return "redirect:/register";
            }
            
            // Check if email already exists
            if (userService.findByEmail(user.getEmail()).isPresent()) {
                redirectAttributes.addFlashAttribute("error", "Email already exists.");
                return "redirect:/register";
            }
            
            // Create user
            userService.createUser(user);
            
            redirectAttributes.addFlashAttribute("success", "Registration successful! Please login.");
            return "redirect:/login";
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Registration failed: " + e.getMessage());
            return "redirect:/register";
        }
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("success", "You have been logged out successfully.");
        return "redirect:/";
    }
    
    @GetMapping("/profile")
    public String profilePage(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        
        if (userId == null) {
            return "redirect:/login";
        }
        
        Optional<User> userOpt = userService.findByUsername((String) session.getAttribute("username"));
        if (userOpt.isPresent()) {
            model.addAttribute("user", userOpt.get());
            return "profile";
        } else {
            return "redirect:/login";
        }
    }
    
    @PostMapping("/profile")
    public String updateProfile(@Valid @ModelAttribute("user") User userDetails,
                               BindingResult bindingResult,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        try {
            Long userId = (Long) session.getAttribute("userId");
            
            if (userId == null) {
                return "redirect:/login";
            }
            
            if (bindingResult.hasErrors()) {
                return "profile";
            }
            
            User updatedUser = userService.updateUser(userId, userDetails);
            
            // Update session
            session.setAttribute("user", updatedUser);
            session.setAttribute("username", updatedUser.getUsername());
            
            redirectAttributes.addFlashAttribute("success", "Profile updated successfully!");
            return "redirect:/profile";
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Profile update failed: " + e.getMessage());
            return "redirect:/profile";
        }
    }
}
