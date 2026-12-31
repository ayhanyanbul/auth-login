package com.bank.platform.account.service;

import org.springframework.stereotype.Component;

import java.math.BigInteger;
import java.security.SecureRandom;

@Component
public class IbanGenerator {

    private static final String BANK_CODE = "00099";
    private static final String RESERVE = "0";

    private final SecureRandom random = new SecureRandom();

    public String generate() {
        String accountNumber = String.format("%016d", random.nextLong(10_000_000_000_000_000L));
        String bban = BANK_CODE + RESERVE + accountNumber;
        int remainder = new BigInteger(bban + "292700").mod(BigInteger.valueOf(97)).intValue();
        return "TR" + String.format("%02d", 98 - remainder) + bban;
    }
}