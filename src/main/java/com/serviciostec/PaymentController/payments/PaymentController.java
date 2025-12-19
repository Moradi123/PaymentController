package com.serviciostec.PaymentController.payments;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class PaymentController {

    private static final String STRIPE_API_KEY = "sk_test_51Sg0dJLkju0GqPxRqzLapO5s2pnWJ0FzSZoWa8li14GeRW8eUgBCH1uVscYAFo36ivg8tBPULNowXYY14nzqWwuF00ltEtQHzu";

    public PaymentController() {
        Stripe.apiKey = STRIPE_API_KEY;
    }

    // La app llamará a esta URL: http://IP_DE_TU_PC:8080/api/checkout
    @PostMapping("/checkout")
    public Map<String, String> crearIntentoDePago() {
        Map<String, String> respuesta = new HashMap<>();

        try {
            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(15000L)
                    .setCurrency("clp")
                    .setAutomaticPaymentMethods(
                            PaymentIntentCreateParams.AutomaticPaymentMethods.builder()
                                    .setEnabled(true)
                                    .build()
                    )
                    .build();

            PaymentIntent intent = PaymentIntent.create(params);

            respuesta.put("clientSecret", intent.getClientSecret());

        } catch (StripeException e) {
            respuesta.put("error", e.getMessage());
        }

        return respuesta;
    }
}