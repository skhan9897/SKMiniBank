package com.skpublicservicebankofindia.model;

import java.math.BigDecimal;

public class Card {
    private long cardId;
    private long accountId;
    private String maskedCardNumber;
    private String cardHolderName;
    private int expiryMonth;
    private int expiryYear;
    private String cardType; // VIRTUAL, PHYSICAL
    private String network;  // RUPAY, VISA, MASTERCARD
    private boolean isActive;
    private boolean isBlocked;
    private BigDecimal dailyOnlineLimit;
    private BigDecimal dailyAtmLimit;

    public long getCardId() { return cardId; }
    public void setCardId(long cardId) { this.cardId = cardId; }

    public long getAccountId() { return accountId; }
    public void setAccountId(long accountId) { this.accountId = accountId; }

    public String getMaskedCardNumber() { return maskedCardNumber; }
    public void setMaskedCardNumber(String maskedCardNumber) { this.maskedCardNumber = maskedCardNumber; }

    public String getCardHolderName() { return cardHolderName; }
    public void setCardHolderName(String cardHolderName) { this.cardHolderName = cardHolderName; }

    public int getExpiryMonth() { return expiryMonth; }
    public void setExpiryMonth(int expiryMonth) { this.expiryMonth = expiryMonth; }

    public int getExpiryYear() { return expiryYear; }
    public void setExpiryYear(int expiryYear) { this.expiryYear = expiryYear; }

    public String getCardType() { return cardType; }
    public void setCardType(String cardType) { this.cardType = cardType; }

    public String getNetwork() { return network; }
    public void setNetwork(String network) { this.network = network; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public boolean isBlocked() { return isBlocked; }
    public void setBlocked(boolean blocked) { isBlocked = blocked; }

    public BigDecimal getDailyOnlineLimit() { return dailyOnlineLimit; }
    public void setDailyOnlineLimit(BigDecimal dailyOnlineLimit) { this.dailyOnlineLimit = dailyOnlineLimit; }

    public BigDecimal getDailyAtmLimit() { return dailyAtmLimit; }
    public void setDailyAtmLimit(BigDecimal dailyAtmLimit) { this.dailyAtmLimit = dailyAtmLimit; }
}
