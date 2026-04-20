package edu.yourschool.controller;

import edu.yourschool.entity.User;
import edu.yourschool.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class PageController {

    @Autowired
    private UserService userService;

    @Autowired
    private WorkshopService workshopService;

    @Autowired
    private RegistrationService registrationService;

    // USERS PAGE
    @GetMapping("/users-page")
    public String usersPage(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    // WORKSHOPS PAGE
    @GetMapping("/workshops-page")
    public String workshopsPage(Model model) {
        model.addAttribute("workshops", workshopService.getAllWorkshops());
        return "workshops";
    }

    // ALL REGISTRATIONS for admin
    @GetMapping("/registrations-page")
    public String registrationsPage(Model model) {
        model.addAttribute("registrations", registrationService.getAll());
        return "registrations";
    }

    // MY REGISTRATIONS for user
    @GetMapping("/my-registrations")
    public String myRegistrations(Model model, java.security.Principal principal) {

        String email = principal.getName();
        User user = userService.getByEmail(email);

        model.addAttribute("registrations",
                registrationService.getByUser(user));

        return "registrations";
    }

    // LOGIN PAGE
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // ACCESS DENIED PAGE
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }

    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") User user,
                               BindingResult result) {

        if (result.hasErrors()) {
            return "register";
        }

        userService.createUser(user);
        return "redirect:/login";
    }


    @PostMapping("/register-workshop")
    public String registerWorkshop(@RequestParam Long workshopId,
                                   java.security.Principal principal,
                                   Model model) {

        try {
            String email = principal.getName();
            User user = userService.getByEmail(email);

            registrationService.register(user.getId(), workshopId);

        } catch (Exception e) {

            String email = principal.getName();
            User user = userService.getByEmail(email);

            model.addAttribute("error", e.getMessage());
            model.addAttribute("registrations",
                    registrationService.getByUser(user));

            return "registrations";
        }

        return "redirect:/my-registrations";
    }
}