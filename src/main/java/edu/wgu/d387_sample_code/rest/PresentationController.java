package edu.wgu.d387_sample_code.rest;


import edu.wgu.d387_sample_code.convertor.PresentationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/presentations")
@CrossOrigin
public class PresentationController {

    private final PresentationService service;

    @Autowired
    public PresentationController(PresentationService service) {
        this.service = service;
    }

    @GetMapping("/times")
    public List<String> getAllTimes() {
        return service.getAllPresentationTimes();
    }

}
