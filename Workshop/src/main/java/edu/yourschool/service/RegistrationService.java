package edu.yourschool.service;

import edu.yourschool.entity.*;
import edu.yourschool.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private WorkshopRepository workshopRepo;

    public Registration register(Long userId, Long workshopId) {

        if (registrationRepo.existsByUserIdAndWorkshopId(userId, workshopId)) {
            throw new IllegalStateException("User already registered");
        }

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Workshop workshop = workshopRepo.findById(workshopId)
                .orElseThrow(() -> new RuntimeException("Workshop not found"));


        long count = registrationRepo.findAll().stream()
                .filter(r -> r.getWorkshop().getId().equals(workshopId))
                .count();

        if (count >= workshop.getCapacity()) {
            throw new RuntimeException("Workshop full");
        }

        Registration reg = new Registration();
        reg.setUser(user);
        reg.setWorkshop(workshop);

        return registrationRepo.save(reg);
    }

    public List<Registration> getAll() {
        return registrationRepo.findAll();
    }
}