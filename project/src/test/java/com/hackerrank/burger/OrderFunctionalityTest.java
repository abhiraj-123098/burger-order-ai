package com.hackerrank.burger;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.hackerrank.burger.ai.AiResponse;
import com.hackerrank.burger.controller.BurgerAIController;
import com.hackerrank.burger.exceptions.GlobalExceptionHandler;
import com.hackerrank.burger.exceptions.OrderNotFoundException;
import com.hackerrank.burger.service.OrderService;

class OrderFunctionalityTest {

        private static final Integer ORDER_ID = 73;

        // =========================================================
        // BASE APPLICATION TEST
        // Status endpoint should return service response
        // =========================================================

        @Test
        void statusEndpointReturnsServiceResponse() throws Exception {

                OrderService orderService = mock(OrderService.class);

                when(orderService.generateStatusMessage(ORDER_ID))
                                .thenReturn(
                                                new AiResponse(
                                                                ORDER_ID,
                                                                "Generated status message"));

                MockMvc mockMvc = controllerFor(orderService);

                mockMvc.perform(
                                get(
                                                "/api/ai/{orderId}/ai/order-status-message",
                                                ORDER_ID))
                                .andExpect(status().isOk())
                                .andExpect(
                                                jsonPath("$.orderId")
                                                                .value(ORDER_ID))
                                .andExpect(
                                                jsonPath("$.message")
                                                                .value("Generated status message"));

                verify(orderService)
                                .generateStatusMessage(ORDER_ID);
        }

        // =========================================================
        // BASE APPLICATION TEST
        // Cancellation endpoint should return service response
        // =========================================================

        @Test
        void cancellationEndpointReturnsServiceResponse()
                        throws Exception {

                OrderService orderService = mock(OrderService.class);

                when(orderService.generateCancellationAdvice(ORDER_ID))
                                .thenReturn(
                                                new AiResponse(
                                                                ORDER_ID,
                                                                "Generated cancellation advice"));

                MockMvc mockMvc = controllerFor(orderService);

                mockMvc.perform(
                                get(
                                                "/api/ai/{orderId}/ai/cancellation-advice",
                                                ORDER_ID))
                                .andExpect(status().isOk())
                                .andExpect(
                                                jsonPath("$.orderId")
                                                                .value(ORDER_ID))
                                .andExpect(
                                                jsonPath("$.message")
                                                                .value("Generated cancellation advice"));

                verify(orderService)
                                .generateCancellationAdvice(ORDER_ID);
        }

        // =========================================================
        // BASE APPLICATION TEST
        // Missing status order should produce HTTP 404
        // =========================================================

        @Test
        void missingOrderForStatusEndpointReturnsNotFound()
                        throws Exception {

                OrderService orderService = mock(OrderService.class);

                when(orderService.generateStatusMessage(ORDER_ID))
                                .thenThrow(
                                                new OrderNotFoundException(
                                                                "Order not found for ID: "
                                                                                + ORDER_ID));

                controllerFor(orderService)
                                .perform(
                                                get(
                                                                "/api/ai/{orderId}/ai/order-status-message",
                                                                ORDER_ID))
                                .andExpect(status().isNotFound())
                                .andExpect(
                                                jsonPath("$.status")
                                                                .value(404))
                                .andExpect(
                                                jsonPath("$.message")
                                                                .value(
                                                                                "Order not found for ID: "
                                                                                                + ORDER_ID));
        }

        // =========================================================
        // BASE APPLICATION TEST
        // Missing cancellation order should produce HTTP 404
        // =========================================================

        @Test
        void missingOrderForCancellationEndpointReturnsNotFound()
                        throws Exception {

                OrderService orderService = mock(OrderService.class);

                when(orderService.generateCancellationAdvice(ORDER_ID))
                                .thenThrow(
                                                new OrderNotFoundException(
                                                                "Order not found for ID: "
                                                                                + ORDER_ID));

                controllerFor(orderService)
                                .perform(
                                                get(
                                                                "/api/ai/{orderId}/ai/cancellation-advice",
                                                                ORDER_ID))
                                .andExpect(status().isNotFound())
                                .andExpect(
                                                jsonPath("$.status")
                                                                .value(404))
                                .andExpect(
                                                jsonPath("$.message")
                                                                .value(
                                                                                "Order not found for ID: "
                                                                                                + ORDER_ID));
        }

        // =========================================================
        // HELPER
        // =========================================================

        private static MockMvc controllerFor(
                        OrderService orderService) {

                return MockMvcBuilders
                                .standaloneSetup(
                                                new BurgerAIController(orderService))
                                .setControllerAdvice(
                                                new GlobalExceptionHandler())
                                .build();
        }
}