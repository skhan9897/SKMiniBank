package com.skpublicservicebankofindia.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.UUID;

public class JwtUtil {
    private static final String SECRET_KEY = "SKPublicServiceBankOfIndia_SecretKey_Secure2025";

    public static String generateToken(long userId, String username, String role) {
        long now = System.currentTimeMillis();
        long expiry = now + (24 * 60 * 60 * 1000); // 24 hours
        String payload = userId + ":" + username + ":" + role + ":" + expiry + ":" + UUID.randomUUID().toString();
        
        String encodedPayload = Base64.getUrlEncoder().encodeToString(payload.getBytes(StandardCharsets.UTF_8));
        String signature = generateSignature(encodedPayload);
        return encodedPayload + "." + signature;
    }

    public static boolean validateToken(String token) {
        if (token == null || !token.contains(".")) {
            return false;
        }
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 2) return false;
            String encodedPayload = parts[0];
            String signature = parts[1];

            if (!generateSignature(encodedPayload).equals(signature)) {
                return false;
            }

            String decodedPayload = new String(Base64.getUrlDecoder().decode(encodedPayload), StandardCharsets.UTF_8);
            String[] claims = decodedPayload.split(":");
            if (claims.length < 4) return false;

            long expiry = Long.parseLong(claims[3]);
            return System.currentTimeMillis() <= expiry;
        } catch (Exception e) {
            return false;
        }
    }

    public static String getUsernameFromToken(String token) {
        try {
            String[] parts = token.split("\\.");
            String decodedPayload = new String(Base64.getUrlDecoder().decode(parts[0]), StandardCharsets.UTF_8);
            return decodedPayload.split(":")[1];
        } catch (Exception e) {
            return null;
        }
    }

    public static long getUserIdFromToken(String token) {
        try {
            String[] parts = token.split("\\.");
            String decodedPayload = new String(Base64.getUrlDecoder().decode(parts[0]), StandardCharsets.UTF_8);
            return Long.parseLong(decodedPayload.split(":")[0]);
        } catch (Exception e) {
            return -1;
        }
    }

    public static String getRoleFromToken(String token) {
        try {
            String[] parts = token.split("\\.");
            String decodedPayload = new String(Base64.getUrlDecoder().decode(parts[0]), StandardCharsets.UTF_8);
            return decodedPayload.split(":")[2];
        } catch (Exception e) {
            return null;
        }
    }

    private static String generateSignature(String data) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest((data + SECRET_KEY).getBytes(StandardCharsets.UTF_8));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException("Signature generation failed", e);
        }
    }
}
