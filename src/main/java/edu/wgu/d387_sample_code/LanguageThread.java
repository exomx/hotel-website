package edu.wgu.d387_sample_code;

import org.springframework.core.io.ClassPathResource;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Properties;

public class LanguageThread extends Thread{
    public String returnedLanguage;
    private String language;
    public LanguageThread(String language){
        super();
        this.language = language;
    }

    @Override
    public void run(){
        Properties properties=new Properties();
        try {
            InputStream stream = new ClassPathResource("languages_" + language +".properties").getInputStream();
            properties.load(stream);
            returnedLanguage = properties.getProperty("welcome");
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
