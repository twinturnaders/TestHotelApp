package edu.wgu.d387_sample_code.rest;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;
import java.util.ResourceBundle;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class WelcomeMessageController {

    @GetMapping(
            path = "/welcome",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public String[] getWelcomeMessage(
            @RequestParam(name = "lang", defaultValue = "en") String lang
    ) {

        Locale locale = lang.equalsIgnoreCase("fr")
                ? Locale.FRENCH
                : Locale.ENGLISH;

        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);
        String welcome = bundle.getString("welcome");


        return new String[]{ welcome };
    }
}
