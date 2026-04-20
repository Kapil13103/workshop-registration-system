package edu.yourschool.controller;

import edu.yourschool.entity.Workshop;
import edu.yourschool.service.WorkshopService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WorkshopPageController {

    @Autowired
    private WorkshopService workshopService;

    @PostMapping("/admin/workshops")
    public String createWorkshopFromForm(Workshop workshop) {
        workshopService.createWorkshop(workshop);
        return "redirect:/admin/workshops";
    }

    @PostMapping("/admin/workshops/delete/{id}")
    public String deleteWorkshop(@PathVariable Long id) {
        workshopService.deleteWorkshop(id);
        return "redirect:/admin/workshops";
    }
}