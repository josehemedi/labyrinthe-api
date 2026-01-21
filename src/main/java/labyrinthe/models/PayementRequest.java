package labyrinthe.models;

import lombok.Data;

@Data
public class PayementRequest {

    // Infos de base
    private String phoneNumber;    // numéro du client
    private double amount;         // montant à payer
    private String currency;       // ex: "USD"
    private String operator;       // ex: AIRTEL, MPESA, ORANGE
    private String reference;      // référence unique pour la transaction
    private String description;    // description optionnelle
    private String country;        // code pays ISO, ex: "CD" pour RDC
    private String callbackUrl;    // URL de callback pour notification
    
    // Infos sur les frais et le fournisseur
    private double fee;            // frais appliqués
    private double amountCustomer; // montant réel payé par le client
    private Provider provider;     // informations du fournisseur

    @Data
    public static class Provider {
        private int id;
        private String name;       // ex: "M-Pesa"
        private String country;
		public Provider(int id, String name, String country) {
			super();
			this.id = id;
			this.name = name;
			this.country = country;
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getCountry() {
			return country;
		}
		public void setCountry(String country) {
			this.country = country;
		} 
        
        
    }

    // Constructeur complet
    public PayementRequest(String phoneNumber, double amount, String currency, String operator,
                           String reference, String description, String country, String callbackUrl,
                           double fee, double amountCustomer, Provider provider) {
        this.phoneNumber = phoneNumber;
        this.amount = amount;
        this.currency = currency;
        this.operator = operator;
        this.reference = reference;
        this.description = description;
        this.country = country;
        this.callbackUrl = callbackUrl;
        this.fee = fee;
        this.amountCustomer = amountCustomer;
        this.provider = provider;
    }

    // Constructeur vide
    public PayementRequest() {}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getCallbackUrl() {
		return callbackUrl;
	}

	public void setCallbackUrl(String callbackUrl) {
		this.callbackUrl = callbackUrl;
	}

	public double getFee() {
		return fee;
	}

	public void setFee(double fee) {
		this.fee = fee;
	}

	public double getAmountCustomer() {
		return amountCustomer;
	}

	public void setAmountCustomer(double amountCustomer) {
		this.amountCustomer = amountCustomer;
	}

	public Provider getProvider() {
		return provider;
	}

	public void setProvider(Provider provider) {
		this.provider = provider;
	}
    
    // on devrait place des Accesseurs 
    

}
