package in.astrosatyaski.Web.controllers;

import in.astrosatyaski.Web.module.Client;
import in.astrosatyaski.Web.module.Order;
import in.astrosatyaski.Web.requests.GetOrdersRequest;
import in.astrosatyaski.Web.services.ClientService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.util.List;

@RestController
@AllArgsConstructor
public class ClientController {
    private final ClientService clientService;

    @PostMapping("/get-all-clients")
    public ResponseEntity<?> getAllClients()  {

                List<Client> clients = clientService.findAll();

                return ResponseEntity.ok(clients);
    }
}
