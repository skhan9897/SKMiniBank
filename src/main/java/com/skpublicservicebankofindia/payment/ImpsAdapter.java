package com.skpublicservicebankofindia.payment;

import java.math.BigDecimal;
import java.util.UUID;

public class ImpsAdapter implements PaymentProviderAdapter {
    @Override
    public String getProviderName() {
        return "IMPS";
    }

    @Override
    public boolean isSandbox() {
        return true;
    }

    @Override
    public PaymentResponse processPayment(String sourceAccount, String destinationAccount, BigDecimal amount, String reference) {
        String ptxId = "IMPS-SANDBOX-" + UUID.randomUUID().toString().substring(0, 8);
        return new PaymentResponse(true, ptxId, "IMPS Immediate Settlement Simulated Successfully.");
    }
}
