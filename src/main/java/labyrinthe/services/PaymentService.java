package labyrinthe.services;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import labyrinthe.models.PayementRequest;
import lombok.Data;

@Data
@Service
public class PaymentService {

    // Token Labyrinthe sécurisé côté serveur
    private final String TOKEN = "$2y$12$RV5ADv4AY4IU3yhPjG5N8.bqyWU4ymmodrsU/CAsrAl4wDI6xgesS";

    private final String LABYRINTHE_API_URL = "https://api.labyrinthe-rdc.com/api/V1/payment/mobile";

    public Map<String, Object> initiatePayment(PayementRequest request) {

        // Validation des champs essentiels
        if (request.getPhoneNumber() == null || request.getPhoneNumber().isEmpty()) {
            throw new IllegalArgumentException("Le numéro de téléphone est requis");
        }

        if (request.getPhoneNumber().length() != 10) {
            throw new IllegalArgumentException("Le numéro de téléphone doit faire 10 chiffres");
        }

        if (request.getCallbackUrl() == null || request.getCallbackUrl().isEmpty()) {
            throw new IllegalArgumentException("Le callback est requis");
        }

        RestTemplate restTemplate = new RestTemplate();

        // Header JSON classique (pas besoin de BearerAuth car token dans le corps)
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Corps de la requête avec le token
        Map<String, Object> body = new HashMap<>();
        body.put("token", TOKEN); // <-- ton token ici
        body.put("phone", request.getPhoneNumber());
        body.put("amount", request.getAmount());
        body.put("currency", request.getCurrency());
        body.put("operator", request.getOperator());
        body.put("reference", request.getReference());
        body.put("description", request.getDescription());
        body.put("country", request.getCountry());
        body.put("callback", request.getCallbackUrl());
        body.put("fee", request.getFee());
        body.put("amountCustomer", request.getAmountCustomer());

        // Provider (optionnel)
        Map<String, Object> providerMap = new HashMap<>();
        if (request.getProvider() != null) {
            providerMap.put("id", request.getProvider().getId());
            providerMap.put("name", request.getProvider().getName());
            providerMap.put("country", request.getProvider().getCountry());
        }
        body.put("provider", providerMap);

        // Création de l’entité HTTP
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        // Appel API Labyrinthe
        ResponseEntity<Map> response = restTemplate.exchange(
                LABYRINTHE_API_URL,
                HttpMethod.POST,
                entity,
                Map.class
        );

        return response.getBody();
    }
}
