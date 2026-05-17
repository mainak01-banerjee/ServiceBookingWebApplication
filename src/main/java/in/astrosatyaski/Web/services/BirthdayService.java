package in.astrosatyaski.Web.services;

import in.astrosatyaski.Web.controllers.DashboardController;
import in.astrosatyaski.Web.module.Client;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BirthdayService {
    private final ClientService clientService;
    private static final Logger logger = LoggerFactory.getLogger(BirthdayService.class);

    @Scheduled(cron = "59 59 23 * * ?")
    public void sendBirthdayMessages() {
        LocalDate tomorrow = LocalDate.now().plusDays(1); // Check for tomorrow's birthday

        // Fetch clients with birthdays tomorrow
        List<Client> birthdayClients = clientService.findAllByBirthday(tomorrow);

        if (birthdayClients.isEmpty()) {

        } else {
            // Log and send birthday messages for clients with valid birthdays
            birthdayClients.forEach(client -> {
                // Check if the client's birthday is the dummy date (11/11/1111)
                if (client.getBirthday() != null && !client.getBirthday().equals(LocalDate.of(1111, 11, 11))) {
                    String message = String.format("Happy Birthday, %s! Have an amazing day tomorrow!", client.getName());
                    logger.info("sending birthDay message to:{} :{}", client.getName(), message);
                    // If applicable, send the message (e.g., via email or SMS)
                    // messageService.send(client.getContactInfo(), message);
                } else {
                    // Skip sending message for dummy date
                    logger.info("Skipping birthday message for client {} due to dummy birthday date.", client.getName());
                }
            });
        }
    }

}
