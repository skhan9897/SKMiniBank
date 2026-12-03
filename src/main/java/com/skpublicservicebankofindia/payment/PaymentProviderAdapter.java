package com.skpublicservicebankofindia.payment;

import java.math.BigDecimal;

public interface PaymentProviderAdapter {
    String getProviderName();
    boolean isSandbox();
    PaymentResponse processPayment(String sourceAccount, String destinationAccount, BigDecimal amount, String reference);
    
    class PaymentResponse {
        private final boolean success;
        private final String providerTransactionId;
        private final String message;

        public PaymentResponse(boolean success, String providerTransactionId, String message) {
            this.success = success;
            this.providerTransactionId = providerTransactionId;
            this.message = message;
        }

        public boolean isSuccess() { return success; }
        public String getProviderTransactionId() { return providerTransactionId; }
        public String getMessage() { return message; }
    }
}
