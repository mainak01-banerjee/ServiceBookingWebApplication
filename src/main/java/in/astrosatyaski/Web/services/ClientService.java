package in.astrosatyaski.Web.services;

import in.astrosatyaski.Web.module.Client;
import in.astrosatyaski.Web.module.Order;
import in.astrosatyaski.Web.module.Payment;
import in.astrosatyaski.Web.repository.ClientRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ClientService {
    private final ClientRepository clientRepository;

    public void save(Client client) {
        clientRepository.save(client);
    }


    public boolean clientExists(String name,String phone) {
        return clientRepository.existsClientByNameAndPhone(name,phone);
    }

    public Client getClientByNameAndPhone(String name,String phone) {
        return clientRepository.findClientByNameAndPhone(name,phone);
    }

    public List<Client> getAllClients(Pageable pageable) {
        return clientRepository.findAll(pageable).getContent();
    }
    public void deleteClient(long id) {
        if(clientRepository.existsById(id)){
           Optional<Client> client=clientRepository.findById(id);
           client.ifPresent(clientRepository::delete);
        }
    }


    public List<Client> findAllByBirthday(LocalDate birthday) {
        return clientRepository.findClientByBirthday(birthday);
    }

    public List<Client>  getAllClients() {
        return clientRepository.findAll();
    }


    public boolean existsByNameAndBirthdayAndPhone(String name, LocalDate birthday, String phone,String email) {
        return clientRepository.existsByNameAndBirthdayAndPhoneAndEmail(name,birthday,phone,email);
    }

    public Client getClientsByNameAndBirthdayAndPhoneAndEmail(String name, LocalDate birthday, String phone,String email) {
        return clientRepository.findClientByNameAndBirthdayAndPhoneAndEmail(name,birthday,phone,email).orElse(null);
    }

    public Client findOrCreate(String name, LocalDate birthday, String phone, String email) {
        return clientRepository.findClientByNameAndBirthdayAndPhoneAndEmail(name, birthday, phone, email)
                .orElseGet(() -> {
                    Client client = Client.builder()
                            .name(name)
                            .phone(phone)
                            .birthday(birthday)
                            .email(email)
                            .build();
                    return clientRepository.save(client);
                });
    }
    public Client findClientById(long id) {
        return clientRepository.findById(id).orElse(null);
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public long getTotalClients(){
        return clientRepository.count();
    }
}
