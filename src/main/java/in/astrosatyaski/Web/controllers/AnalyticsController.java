package in.astrosatyaski.Web.controllers;


import in.astrosatyaski.Web.Responses.AnalyticsResponse;
import in.astrosatyaski.Web.module.Client;
import in.astrosatyaski.Web.requests.GetAnalyticsRequest;
import in.astrosatyaski.Web.services.ClientService;
import in.astrosatyaski.Web.services.OrderService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;


@RestController
@AllArgsConstructor
public class AnalyticsController {
    private final OrderService orderService;
    private final ClientService clientService;

    @PostMapping("/get-analytics")
    public ResponseEntity<?> getAnalytics() {




                LocalDateTime now = LocalDateTime.now();
                long totalClients = clientService.getTotalClients();
                long totalSuccesfulOrders=orderService.TotalSuccessfulOrders();
                long totalFailedOrders=orderService.TotalFailedOrders();
                long totalRejectedOrders=orderService.TotalRejectedOrders();
                long totalRefundedOrders=orderService.TotalRefundedOrders();
                long totalOrdersToRefund=orderService.TotalOrdersToRefund();
                Double revenue = orderService.getTotalRevenue();
                Double totalAmountRefunded=orderService.totalAmountRefunded();
                Double totalAmountToRefund=orderService.totalAmountToRefund();

                return ResponseEntity.ok(AnalyticsResponse.builder()
                        .totalClients(totalClients)
                        .totalSuccessfulOrders(totalSuccesfulOrders)
                        .totalFailedOrders(totalFailedOrders)
                        .totalRejectedOrders(totalRejectedOrders)
                        .totalRefundedOrders(totalRefundedOrders)
                        .totalOrdersToRefund(totalOrdersToRefund)
                        .totalAmountRefunded(totalAmountRefunded)
                        .totalAmountToRefund(totalAmountToRefund)
                        .totalRevenue(revenue).build());
    }

}
