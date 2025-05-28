package edu.wgu.d387_sample_code.rest;



import edu.wgu.d387_sample_code.convertor.PresentationService;
import edu.wgu.d387_sample_code.convertor.PresentationServiceImpl;
import edu.wgu.d387_sample_code.convertor.timeZoneHelper;
import edu.wgu.d387_sample_code.entity.Presentation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.format.DateTimeFormatter;
import java.util.List;


@RestController
@RequestMapping("/api/presentations")
public class PresentationController {

    @Autowired
    private PresentationServiceImpl presentationService;

    @GetMapping("/{id}/times")
    public String getPresentationTimes(@PathVariable long id) {
        Presentation p = presentationService.findById(id);
        if (p == null) return "Presentation not found.";

        String timeString = p.getPresentationDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        return timeZoneHelper.convertPresentationTime(timeString);
    }
}