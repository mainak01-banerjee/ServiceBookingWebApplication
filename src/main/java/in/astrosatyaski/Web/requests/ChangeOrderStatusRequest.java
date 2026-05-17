package in.astrosatyaski.Web.requests;

import in.astrosatyaski.Web.module.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChangeOrderStatusRequest {

    String username;
    String password;
    String orderId;
    OrderStatus changeOrderStatusTo;

}
