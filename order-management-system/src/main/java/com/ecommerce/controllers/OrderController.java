package com.ecommerce.controllers;

import com.ecommerce.entities.Order;
import com.ecommerce.entities.OrderItem;
import com.ecommerce.enums.OrderStatus;
import com.ecommerce.exceptions.OrderNotFoundException;
import com.ecommerce.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public String home(Model model) {
        model.addAttribute("statuses", OrderStatus.values());
        return "index";
    }

    @GetMapping("/create")
    public String showCreateOrderForm(Model model) {
        model.addAttribute("orderItems", Arrays.asList(new OrderItem()));
        return "create-order";
    }

    @PostMapping("/create")
    public String createOrder(@RequestParam String customerId,
                              @RequestParam List<String> productIds,
                              @RequestParam List<String> productNames,
                              @RequestParam List<Integer> quantities,
                              @RequestParam List<Double> unitPrices,
                              Model model) {
        try {
            List<OrderItem> items = createOrderItems(productIds, productNames, quantities, unitPrices);
            Order order = orderService.createOrder(customerId, items);
            model.addAttribute("order", order);
            return "redirect:/orders/view?customerId=" + customerId;
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "create-order";
        }
    }

    @GetMapping("/view")
    public String viewOrders(@RequestParam(required = false) String customerId,
                             @RequestParam(required = false) OrderStatus status,
                             Model model) {
        List<Order> orders;
        try {
            if (customerId != null && !customerId.isEmpty()) {
                orders = orderService.getOrdersByCustomer(customerId);
            } else if (status != null) {
                orders = orderService.getOrdersByStatus(status);
            } else {
                model.addAttribute("error", "Please provide a customer ID or status to view orders.");
                orders = List.of();
            }
            model.addAttribute("orders", orders);
            model.addAttribute("statuses", OrderStatus.values());
            return "view-orders";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("orders", List.of());
            model.addAttribute("statuses", OrderStatus.values());
            return "view-orders";
        }
    }

    @GetMapping("/update-status")
    public String showUpdateStatusForm(@RequestParam String orderId, Model model) {
        try {
            Order order = orderService.getOrderById(orderId); // Use direct repository call
            model.addAttribute("order", order);
            model.addAttribute("statuses", OrderStatus.values());
            return "update-status";
        } catch (OrderNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("orders", List.of());
            model.addAttribute("statuses", OrderStatus.values());
            return "view-orders";
        }
    }

    @PostMapping("/update-status")
    public String updateStatus(@RequestParam String orderId, @RequestParam OrderStatus status, Model model) {
        try {
            orderService.updateOrderStatus(orderId, status);
            return "redirect:/orders/view";
        } catch (IllegalArgumentException | OrderNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("order", orderService.getOrderById(orderId));
            model.addAttribute("statuses", OrderStatus.values());
            return "update-status";
        }
    }

    private List<OrderItem> createOrderItems(List<String> productIds, List<String> productNames,
                                             List<Integer> quantities, List<Double> unitPrices) {
        List<OrderItem> items = new java.util.ArrayList<>();
        for (int i = 0; i < productIds.size(); i++) {
            items.add(new OrderItem(productIds.get(i), productNames.get(i), quantities.get(i), unitPrices.get(i)));
        }
        return items;
    }
}