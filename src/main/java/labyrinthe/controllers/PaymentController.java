package labyrinthe.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import labyrinthe.models.PayementRequest;
import labyrinthe.models.PaymentCallback;
import labyrinthe.services.PaymentService;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // Endpoint pour initier un paiement depuis l'app mobile
    @PostMapping("/initiate")
    public Map<String, Object> initiatePayment(@RequestBody PayementRequest request) {
        return paymentService.initiatePayment(request);
    }

    // Endpoint pour recevoir le callback de Labyrinthe
    @PostMapping("/callback")
    public String paymentCallback(@RequestBody PaymentCallback callback) {
        System.out.println("Callback reçu : " + callback);
        // TODO: vérifier transaction_id, stocker en base, mettre à jour commande
        if ("SUCCESS".equals(callback.getStatus())) {
            System.out.println("Paiement validé pour la référence : " + callback.getReference());
        } else {
            System.out.println("Paiement échoué pour la référence : " + callback.getReference());
        }
        return "OK";
    }

}
