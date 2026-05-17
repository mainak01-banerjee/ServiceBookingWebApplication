package in.astrosatyaski.Web.repository;

import in.astrosatyaski.Web.module.Client;
import in.astrosatyaski.Web.module.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {

    public Client findByName(String name);
    public Client findByEmail(String email);
    public Client findByPhone(String phone);

    boolean existsByNameAndBirthdayAndPhoneAndEmail(String name, LocalDate birthday,String phone,String email);



    public List<Client> findClientByBirthday(LocalDate birthday);

    Optional<Client> findClientByNameAndBirthdayAndPhoneAndEmail(String name, LocalDate birthDay, String phone,String email);

    boolean existsClientByNameAndPhone(String name, String phone);

    Client findClientByNameAndPhone(String name, String phone);


}
