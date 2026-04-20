package edu.yourschool.service;

import edu.yourschool.entity.Workshop;
import edu.yourschool.repository.WorkshopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkshopService {

    @Autowired
    private WorkshopRepository workshopRepo;

    public Workshop createWorkshop(Workshop workshop) {
        return workshopRepo.save(workshop);
    }

    public List<Workshop> getAllWorkshops() {
        return workshopRepo.findAll();
    }
    public void deleteWorkshop(Long id) {
        workshopRepo.deleteById(id);
    }
}