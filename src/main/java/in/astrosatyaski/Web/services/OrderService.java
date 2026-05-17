package in.astrosatyaski.Web.services;

import in.astrosatyaski.Web.module.Order;
import in.astrosatyaski.Web.module.OrderStatus;
import in.astrosatyaski.Web.repository.OrderRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public void save(Order order) {
        orderRepository.save(order);
    }

    public Order findById(String id) {
        return orderRepository.findById(id).orElse(null);
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public void delete(Order order) {
        orderRepository.delete(order);
    }

    public long TotalSuccessfulOrders() {
        return orderRepository.countAllByPaymentStatus("Paid");
    }

    public long TotalFailedOrders() {
        return orderRepository.countAllByPaymentStatus("Failed");
    }

    public long TotalRejectedOrders() {
        return orderRepository.countAllByOrderStatus(OrderStatus.REJECTED);
    }
    public long TotalRefundedOrders() {
        return orderRepository.countAllByOrderStatus(OrderStatus.REFUNDED);
    }

    public Double getTotalRevenue() {
        return orderRepository.getTotalRevenue();
    }


    public long TotalOrdersToRefund() {
        return orderRepository.countAllByPaymentStatus("toberefunded");
    }

    public Double totalAmountRefunded() {
        return orderRepository.getTotalAmountRefunded(OrderStatus.REFUNDED);
    }

    public Double totalAmountToRefund() {
        return orderRepository.getTotalAmountToRefund();
    }
}
