package labyrinthe.models;
import lombok.Data;

@Data
public class PaymentCallback {
	    private String transaction_id;
	    private String reference;
	    private String status; // SUCCESS, FAILED, PENDING
	    private int amount;
	    private String currency;
	    private String operator;
	    private String phone_number;
	    private String message;
		public PaymentCallback(String transaction_id, String reference, String status, int amount, String currency,
				String operator, String phone_number, String message) {
			super();
			this.transaction_id = transaction_id;
			this.reference = reference;
			this.status = status;
			this.amount = amount;
			this.currency = currency;
			this.operator = operator;
			this.phone_number = phone_number;
			this.message = message;
		}
		public PaymentCallback() {
			super();
			// TODO Auto-generated constructor stub
		}
		public String getTransaction_id() {
			return transaction_id;
		}
		public void setTransaction_id(String transaction_id) {
			this.transaction_id = transaction_id;
		}
		public String getReference() {
			return reference;
		}
		public void setReference(String reference) {
			this.reference = reference;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public int getAmount() {
			return amount;
		}
		public void setAmount(int amount) {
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
		public String getPhone_number() {
			return phone_number;
		}
		public void setPhone_number(String phone_number) {
			this.phone_number = phone_number;
		}
		public String getMessage() {
			return message;
		}
		public void setMessage(String message) {
			this.message = message;
		}
	    
	    

}
