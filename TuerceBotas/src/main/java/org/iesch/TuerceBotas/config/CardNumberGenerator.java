package org.iesch.TuerceBotas.config;

import java.security.SecureRandom;

public class CardNumberGenerator {

    private static final SecureRandom random = new SecureRandom();

    public static String generateCardNumber(){
        return String.format("TB-%04d-%04d-%04d",
                random.nextInt(10000),
                random.nextInt(10000),
                random.nextInt(10000));
    }
}
