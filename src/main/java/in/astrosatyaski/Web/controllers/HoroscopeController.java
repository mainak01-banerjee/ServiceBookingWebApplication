package in.astrosatyaski.Web.controllers;

import in.astrosatyaski.Web.module.Flag;
import in.astrosatyaski.Web.module.Horoscope;
import in.astrosatyaski.Web.module.Sign;
import in.astrosatyaski.Web.services.HoroscopeService;
import lombok.AllArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Controller
@AllArgsConstructor
public class HoroscopeController {

    private final HoroscopeService horoscopeService;

    @GetMapping("/horoscope/readings/{sign}/{flag}/from/{date}/to/{removalDate}")
    public String getHoroscope(@PathVariable Sign sign ,@PathVariable Flag flag ,@PathVariable LocalDate date,@PathVariable LocalDate removalDate,Model model){

        Horoscope reading = horoscopeService.getHoroscopeBysignAndFlagAndDateAndRemovalDate(sign,flag,date,removalDate);
        model.addAttribute("horoscopes", reading);
        model.addAttribute("sign", sign);
        model.addAttribute("date", reading.getDate());
        model.addAttribute("removalDate", reading.getRemovalDate());
        model.addAttribute("flag", reading.getFlag());
        return "horoscope-today";

    }

    @GetMapping("/horoscope/r/{sign}")
    public String getHoroscopeBySign(@PathVariable Sign sign, Model model, @PageableDefault(page=0,size=10,sort="date",direction = Sort.Direction.DESC) Pageable pageable) {
        List<Horoscope> yearly=horoscopeService.getAllHoroscopeBySignAndFlag(sign,Flag.yearly);
        List<Horoscope> monthly =horoscopeService.getAllHoroscopeBySignAndFlag(sign,Flag.monthly);
        List<Horoscope> weekly =horoscopeService.getAllHoroscopeBySignAndFlag(sign,Flag.weekly);
        List<Horoscope> daily =horoscopeService.getAllHoroscopeBySignAndFlag(sign,Flag.daily);

        model.addAttribute("yHoroscope", yearly);
        model.addAttribute("mHoroscope", monthly);
        model.addAttribute("wHoroscope", weekly);
        model.addAttribute("dHoroscope", daily);
        model.addAttribute("sign", sign);
        model.addAttribute("today", LocalDate.now());
        return "horoscope-sign";
    }

    @GetMapping("/horoscope")
    public String getHoroscope(Model model,
                               @PageableDefault(page = 0,size = 12,sort="id",direction = Sort.Direction.DESC) Pageable pageable) {
            LocalDate today = LocalDate.now();
            List<Horoscope> yearly = horoscopeService.getAllHoroscopeByYear(today.getYear());
            List<Horoscope> monthly = horoscopeService.getAllHoroscopeByMonth(today.getMonthValue());
            List<Horoscope> daily = horoscopeService.getAllHoroscopeByDateAndFlag(today,Flag.daily);
            List<Horoscope> weekly =horoscopeService.getAllHoroscopeByFlag(Flag.weekly);

            model.addAttribute("yHoroscope", yearly);
            model.addAttribute("mHoroscope", monthly);
            model.addAttribute("dHoroscope", daily);
            model.addAttribute("wHoroscope", weekly);
            model.addAttribute("today", today);

        return "horoscope";
    }
}
