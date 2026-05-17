package in.astrosatyaski.Web.Responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AnalyticsResponse {
    private long totalClients;
    private long totalSuccessfulOrders;
    private long totalFailedOrders;
    private long totalRejectedOrders;
    private Double totalRevenue;
    private long totalRefundedOrders;
    private long totalOrdersToRefund;
    private Double totalAmountRefunded;
    private Double totalAmountToRefund;
}
