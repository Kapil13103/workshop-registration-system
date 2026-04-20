package edu.yourschool.controller;

import edu.yourschool.service.RegistrationService;
import edu.yourschool.service.WorkshopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @Autowired
    private RegistrationService registrationService;

    @Autowired
    private WorkshopService workshopService;




}