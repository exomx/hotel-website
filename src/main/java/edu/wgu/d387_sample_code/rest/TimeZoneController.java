package edu.wgu.d387_sample_code.rest;

import edu.wgu.d387_sample_code.LanguageThread;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class TimeZoneController {

    @GetMapping("/time")
    public String[] getTimeZones() {
        ZoneId eastern = ZoneId.of("America/New_York");
        ZoneId mountain = ZoneId.of("America/Denver"); //my first thought was Utah but that errored so guess not
        ZoneId utc = ZoneId.of("UTC");

        DateTimeFormatter easternFormatter = DateTimeFormatter.ofPattern("HH:mm 'Eastern Time'");
        DateTimeFormatter mountainFormatter = DateTimeFormatter.ofPattern("HH:mm 'Mountain Time'");
        DateTimeFormatter utcFormatter = DateTimeFormatter.ofPattern("HH:mm 'UTC'");

        ZonedDateTime now = ZonedDateTime.now(utc).with(LocalTime.NOON);

        ZonedDateTime easternDateTime = now.withZoneSameInstant(eastern);
        ZonedDateTime mountainDateTime = now.withZoneSameInstant(mountain);
        ZonedDateTime utcDateTime = now; //just for prettiness

        return new String[]{easternDateTime.format(easternFormatter), mountainDateTime.format(mountainFormatter), utcDateTime.format(utcFormatter)};
    }
}
