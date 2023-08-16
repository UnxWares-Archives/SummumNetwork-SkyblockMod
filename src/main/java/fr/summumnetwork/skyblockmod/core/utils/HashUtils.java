package fr.summumnetwork.skyblockmod.core.utils;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public enum HashUtils {

    SHA_1("SHA-1"),
    SHA_256("SHA-256")
    ;

    private final String algorithm;

    HashUtils(String algorithm) {
        this.algorithm = algorithm;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public String hash(String str) {
        try {
            MessageDigest digest = MessageDigest.getInstance(this.getAlgorithm());
            byte[] hash = digest.digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder result = new StringBuilder(2 * hash.length);

            for (byte b : hash) {
                String hex = Integer.toHexString(b & 0xFF);

                (hex.length() > 1 ? result : result.append('0')).append(hex);
            }
            return result.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new UnsupportedOperationException(this.getAlgorithm() + " is not supported on this platform", e);
        }
    }
}
