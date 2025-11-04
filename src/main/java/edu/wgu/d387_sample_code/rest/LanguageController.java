package edu.wgu.d387_sample_code.rest;

import edu.wgu.d387_sample_code.LanguageThread;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class LanguageController {

    @GetMapping("/welcome")
    public String[] getLangWelcomes() throws InterruptedException {
        LanguageThread englishThread = new LanguageThread("en_CA"), frenchThread = new LanguageThread("fr_CA");
        englishThread.start();
        frenchThread.start();

        englishThread.join();
        frenchThread.join();

        return new String[]{englishThread.returnedLanguage, frenchThread.returnedLanguage};
    }
}
