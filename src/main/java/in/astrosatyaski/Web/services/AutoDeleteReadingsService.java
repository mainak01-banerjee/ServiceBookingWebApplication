package in.astrosatyaski.Web.services;

import in.astrosatyaski.Web.module.Horoscope;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AutoDeleteReadingsService {
    private final HoroscopeService horoscopeService;
    private static final Logger logger = LoggerFactory.getLogger(AutoDeleteReadingsService.class);

    @Scheduled(cron = "59 59 23 * * *")
    public void AutoDeleteReadings() {
        LocalDate today = LocalDate.now();
        List<Horoscope> horoscopes=horoscopeService.getAllHoroscopeByRemovalDateLessThanEqual(today);
        if(!horoscopes.isEmpty()) {
            horoscopeService.deleteAllHoroscope(horoscopes);
            logger.info("deleted {} horoscopes with removal date less than or equal to: {} ", horoscopes.size(), today);
        }
    }
}
