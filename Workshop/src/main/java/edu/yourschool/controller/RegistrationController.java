package edu.yourschool.controller;

import edu.yourschool.entity.Registration;
import edu.yourschool.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registrations")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @PostMapping
    public Registration register(
            @RequestParam Long userId,
            @RequestParam Long workshopId) {

        return registrationService.register(userId, workshopId);
    }

    @GetMapping
    public List<Registration> getAll() {
        return registrationService.getAll();
    }
}