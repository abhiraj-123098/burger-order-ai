package com.hackerrank.burger.service;

import com.hackerrank.burger.ai.AiResponse;

public interface OrderService {
  AiResponse generateStatusMessage(
      Integer orderId);

  AiResponse generateCancellationAdvice(
      Integer orderId);
}
