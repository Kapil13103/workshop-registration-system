package edu.yourschool.controller;

import edu.yourschool.entity.Registration;
import edu.yourschool.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/registrations")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    // CREATE REGISTRATION
    @PostMapping
    public ResponseEntity<?> register(
            @RequestParam Long userId,
            @RequestParam Long workshopId) {

        Registration reg = registrationService.register(userId, workshopId);
        return ResponseEntity.ok(reg);
    }


    @GetMapping
    public List<Registration> getAll() {
        return registrationService.getAll();
    }

    //  CANCEL REGISTRATION
    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancel(@PathVariable Long id) {
        registrationService.cancelRegistration(id);
        return ResponseEntity.ok("Cancelled");
    }
}