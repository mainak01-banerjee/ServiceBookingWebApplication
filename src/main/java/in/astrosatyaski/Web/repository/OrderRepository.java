package in.astrosatyaski.Web.repository;

import in.astrosatyaski.Web.module.Order;
import in.astrosatyaski.Web.module.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderRepository extends JpaRepository<Order, String> {

     long countAllByPaymentStatusAndOrderStatus(String paymentStatus, OrderStatus orderStatus);

     long countAllByPaymentStatus(String paymentStatus);
     long countAllByOrderStatus(OrderStatus orderStatus);

    @Query("SELECT SUM(o.amount) FROM Order o WHERE o.paymentStatus = 'paid'")
    Double getTotalRevenue();

    @Query("SELECT SUM(o.amount) FROM Order o WHERE o.orderStatus = :orderStatus")
    Double getTotalAmountRefunded(OrderStatus orderStatus);

    @Query("SELECT SUM(o.amount) FROM Order o WHERE o.paymentStatus = 'toberefunded'")
    Double getTotalAmountToRefund();


}
