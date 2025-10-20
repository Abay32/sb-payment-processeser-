package com.api.payment.stripegateway.controllers;

import com.api.payment.stripegateway.dto.ProductRequest;
import com.api.payment.stripegateway.dto.StripeResponse;
import com.api.payment.stripegateway.service.PaymentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/product")
@AllArgsConstructor
public class PaymentController {
    private PaymentService paymentService;

    @PostMapping("checkout")
    public ResponseEntity<StripeResponse> checkOutProduct(
            @RequestBody ProductRequest productRequest
            ){
        StripeResponse paymentResponse = paymentService.checkOutProducts(productRequest);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(paymentResponse);

    }
}
