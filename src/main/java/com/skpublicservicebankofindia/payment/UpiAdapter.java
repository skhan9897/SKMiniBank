package com.skpublicservicebankofindia.payment;

import java.math.BigDecimal;
import java.util.UUID;

public class UpiAdapter implements PaymentProviderAdapter {
    @Override
    public String getProviderName() {
        return "UPI";
    }

    @Override
    public boolean isSandbox() {
        return true;
    }

    @Override
    public PaymentResponse processPayment(String sourceAccount, String destinationAccount, BigDecimal amount, String reference) {
        // Sandbox UPI Adapter logic
        String ptxId = "UPI-SANDBOX-" + UUID.randomUUID().toString().substring(0, 8);
        return new PaymentResponse(true, ptxId, "UPI Sandbox Transfer Simulated Successfully.");
    }
}
