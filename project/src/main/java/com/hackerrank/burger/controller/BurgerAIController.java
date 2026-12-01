package com.hackerrank.burger.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hackerrank.burger.ai.AiResponse;
import com.hackerrank.burger.service.OrderService;

@RestController
@RequestMapping("/api/ai")
public class BurgerAIController {

  private final OrderService orderService;

  public BurgerAIController(
      OrderService orderService) {
    this.orderService = orderService;
  }

  @GetMapping("/{orderId}/ai/order-status-message")
  public ResponseEntity<AiResponse> generateStatusMessage(
      @PathVariable Integer orderId) {

    AiResponse response = orderService.generateStatusMessage(
        orderId);

    return ResponseEntity.ok(response);
  }

  @GetMapping("/{orderId}/ai/cancellation-advice")
  public ResponseEntity<AiResponse> generateCancellationAdvice(
      @PathVariable Integer orderId) {

    AiResponse response = orderService
        .generateCancellationAdvice(
            orderId);

    return ResponseEntity.ok(response);
  }
}
