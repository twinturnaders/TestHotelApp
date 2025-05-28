package edu.wgu.d387_sample_code.rest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Locale;
import java.util.ResourceBundle;

@RestController
public class WelcomeMessage {

    @GetMapping("/api/welcome")
    public String getWelcomeMessage(@RequestParam(name = "lang", defaultValue = "en") String lang) {
        Locale locale;
        if(lang.equalsIgnoreCase("fr")){
            locale = Locale.FRENCH;
        }
        else{
            locale = Locale.ENGLISH;
        }
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);
        return bundle.getString("welcome");
    }



}
