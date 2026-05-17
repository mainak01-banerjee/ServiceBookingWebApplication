package in.astrosatyaski.Web.repository;

import in.astrosatyaski.Web.module.Flag;
import in.astrosatyaski.Web.module.Horoscope;
import in.astrosatyaski.Web.module.Sign;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface HoroscopeRepository extends JpaRepository<Horoscope,Long> {
    Page<Horoscope> findAll(Pageable pageable);
    List<Horoscope> findAllByDate(LocalDate date);
    List<Horoscope> findAllByDateAndFlag(LocalDate date, Flag flag);
    List<Horoscope> findAllByRemovalDate(LocalDate date);
    List<Horoscope> findAllByMonthAndFlag(int month,Flag flag);
    List<Horoscope> findAllByYearAndFlag(int year, Flag flag);
    List<Horoscope> findAllByFlag(Flag flag);
    List<Horoscope> findAllBySignAndFlag(Sign sign, Flag flag);


    List<Horoscope> getAllByRemovalDateIsLessThanEqual(LocalDate date);
    Optional<Horoscope> getHoroscopeBySignAndFlagAndDateAndRemovalDate(Sign sign, Flag flag, LocalDate date,LocalDate removalDate);


}
