package com.hackerrank.burger.service;

import org.springframework.stereotype.Service;
import com.hackerrank.burger.ai.AiResponse;
import com.hackerrank.burger.ai.OrderAiClient;
import com.hackerrank.burger.ai.OrderPromptProvider;
import com.hackerrank.burger.beans.OrderStatus;
import com.hackerrank.burger.dao.OrderDao;
import com.hackerrank.burger.entity.OrderEntity;
import com.hackerrank.burger.exceptions.OrderNotFoundException;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderDao orderRepository;
    private final OrderAiClient orderAiClient;
    private final OrderPromptProvider promptProvider;

    public OrderServiceImpl(
            OrderDao orderRepository,
            OrderAiClient orderAiClient,
            OrderPromptProvider promptProvider) {
        this.orderRepository = orderRepository;
        this.orderAiClient = orderAiClient;
        this.promptProvider = promptProvider;
    }

    /*
     * Requirement 3:
     * TODOS:
     * - Retrieve the order details for the provided order ID.
     * - Build the order context using the order ID, burger name, quantity,
     * total cost, delivery address, order status, and order time.
     * - Get the status message prompt from PromptProvider.
     * - Pass the status message prompt and order context to OrderAiClient
     * to generate the AI-based status message.
     * - Create and return an AiResponse containing the order ID
     * and the generated status message.
     */
    @Override
    public AiResponse generateStatusMessage(
            Integer orderId) {

        OrderEntity order = getOrder(orderId);

        String orderContext = "Order ID: " + order.getOrderId()
                + "\nBurger Name: " + order.getBurgerName()
                + "\nQuantity: " + order.getQuantity()
                + "\nTotal Cost: " + order.getTotalCost()
                + "\nDelivery Address: " + order.getDeliveryAddress()
                + "\nOrder Status: " + order.getOrderStatus()
                + "\nOrder Time: " + order.getOrderTime();

        String message = orderAiClient.generate(
                promptProvider.statusMessagePrompt(),
                orderContext);

        return new AiResponse(order.getOrderId(), message);
    }

    /*
     * Requirement 4:
     * TODOS:
     * - Retrieve the order details for the provided order ID.
     * - Determine cancellation eligibility based on the current order status.
     * An order is eligible for cancellation only when its status is PLACED.
     * - Build the order context using the order ID, burger name,
     * current order status, and cancellation eligibility.
     * - Get the cancellation advice prompt from PromptProvider.
     * - Pass the cancellation advice prompt and order context to OrderAiClient
     * to generate the AI-based cancellation advice.
     * - Create and return an AiResponse containing the order ID
     * and the generated cancellation advice.
     */
    @Override
    public AiResponse generateCancellationAdvice(
            Integer orderId) {

        OrderEntity order = getOrder(orderId);

        // Business rule decided in code, not by the AI
        boolean eligibleForCancellation = OrderStatus.PLACED.name()
                .equalsIgnoreCase(order.getOrderStatus());

        String orderContext = "Order ID: " + order.getOrderId()
                + "\nBurger Name: " + order.getBurgerName()
                + "\nOrder Status: " + order.getOrderStatus()
                + "\nEligible for Cancellation: " + (eligibleForCancellation ? "YES" : "NO");

        String message = orderAiClient.generate(
                promptProvider.cancellationAdvicePrompt(),
                orderContext);

        return new AiResponse(order.getOrderId(), message);
    }

    /*
     * Requirement 5:
     * TODOS:
     * - Retrieve the order from the repository using the provided order ID.
     * - If the order exists, return the corresponding OrderEntity.
     * - If the order is not found, throw OrderNotFoundException
     * with an appropriate message containing the order ID.
     */
    private OrderEntity getOrder(
            Integer orderId) {

        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(
                        "Order not found for ID: " + orderId));
    }
}
