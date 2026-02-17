package org.example;
public class GodShopService {
    // TODO: split responsibilities into separate services.

    private ShopNotificationService notificationService = new ShopNotificationService();
    private ShopOrderService orderService = new ShopOrderService();
    private ShopReportService reportService = new ShopReportService();
    private ShopUserService userService = new ShopUserService();
}
