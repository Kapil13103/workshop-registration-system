package edu.yourschool.service;

import edu.yourschool.entity.*;
import edu.yourschool.repository.*;
import edu.yourschool.exception.BusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // ✅ IMPORTANT

import java.time.LocalDate;
import java.util.List;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private WorkshopRepository workshopRepo;

    // REGISTER
    @Transactional // ✅ REQUIRED (spec)
    public Registration register(Long userId, Long workshopId) {

        // duplicate check
        if (registrationRepo.existsByUserIdAndWorkshopId(userId, workshopId)) {
            throw new BusinessException("User already registered");
        }

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new BusinessException("User not found"));

        Workshop workshop = workshopRepo.findById(workshopId)
                .orElseThrow(() -> new BusinessException("Workshop not found"));

        // past workshop rule
        if (workshop.getDate().isBefore(LocalDate.now())) {
            throw new BusinessException("Cannot register for past workshop");
        }

        // seat limit
        if (workshop.getRegisteredCount() >= workshop.getCapacity()) {
            throw new BusinessException("Workshop full");
        }

        Registration reg = new Registration();
        reg.setUser(user);
        reg.setWorkshop(workshop);

        workshop.setRegisteredCount(workshop.getRegisteredCount() + 1);
        workshopRepo.save(workshop);

        return registrationRepo.save(reg);
    }

    // CANCEL REGISTRATION
    @Transactional
    public void cancelRegistration(Long registrationId) {

        Registration reg = registrationRepo.findById(registrationId)
                .orElseThrow(() -> new BusinessException("Registration not found"));

        Workshop workshop = reg.getWorkshop();

        // cannot cancel past workshop
        if (workshop.getDate().isBefore(LocalDate.now())) {
            throw new BusinessException("Cannot cancel past workshop");
        }

        workshop.setRegisteredCount(workshop.getRegisteredCount() - 1);
        workshopRepo.save(workshop);

        registrationRepo.delete(reg);
    }

    // GET USER REGISTRATIONS
    public List<Registration> getByUser(User user) {
        return registrationRepo.findByUser(user);
    }

    // GET ALL (ADMIN)
    public List<Registration> getAll() {
        return registrationRepo.findAll();
    }
}