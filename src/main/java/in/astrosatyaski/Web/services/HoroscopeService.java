package in.astrosatyaski.Web.services;

import in.astrosatyaski.Web.module.Flag;
import in.astrosatyaski.Web.module.Horoscope;
import in.astrosatyaski.Web.module.Sign;
import in.astrosatyaski.Web.repository.HoroscopeRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class HoroscopeService {
    private HoroscopeRepository horoscopeRepository;


    public List<Horoscope> getAllHoroscope(){
        return horoscopeRepository.findAll();
    }

    public void saveHoroscope(Horoscope horoscope) {
        horoscopeRepository.save(horoscope);
    }

    public boolean deleteHoroscopeById(Long id) {
        if(horoscopeRepository.existsById(id)) {
            horoscopeRepository.deleteById(id);
            return true;
        }
        return false;
    }


    public List<Horoscope> getAllHoroscopeByDate(LocalDate date) {

        return horoscopeRepository.findAllByDate(date);
    }
    public List<Horoscope> getAllHoroscopeByDateAndFlag(LocalDate date,Flag flag) {

        return horoscopeRepository.findAllByDateAndFlag(date,flag);
    }
    public Page<Horoscope> getAllHoroscope(Pageable pageable) {
        return horoscopeRepository.findAll(pageable);
    }

    public List<Horoscope> getAllHoroscopeByRemovalDate(LocalDate date) {
        return horoscopeRepository.findAllByRemovalDate(date);
    }

    public List<Horoscope> getAllHoroscopeByMonth(int month) {
        return horoscopeRepository.findAllByMonthAndFlag(month,Flag.monthly);
    }
    public List<Horoscope> getAllHoroscopeByYear(int year) {
        return horoscopeRepository.findAllByYearAndFlag(year,Flag.yearly);
    }
    public List<Horoscope> getAllHoroscopeByFlag(Flag flag) {
        return horoscopeRepository.findAllByFlag(flag);
    }
    public Horoscope getHoroscopeById(Long id) {
        return horoscopeRepository.findById(id).orElse(null);
    }
    public List<Horoscope> getAllHoroscopeBySignAndFlag(Sign sign,Flag flag) {
        return horoscopeRepository.findAllBySignAndFlag(sign,flag);
    }


    public List<Horoscope> getAllHoroscopeByRemovalDateLessThanEqual(LocalDate date) {
        return horoscopeRepository.getAllByRemovalDateIsLessThanEqual(date);
    }

    public void deleteAllHoroscope(List<Horoscope> horoscopes) {
        horoscopeRepository.deleteAll(horoscopes);
    }


    public Horoscope getHoroscopeBysignAndFlagAndDateAndRemovalDate(Sign sign, Flag flag, LocalDate date,LocalDate removalDate){
        return horoscopeRepository.getHoroscopeBySignAndFlagAndDateAndRemovalDate(sign,flag,date,removalDate).orElse(null);
    }

}
