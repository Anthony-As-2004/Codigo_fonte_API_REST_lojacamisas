package com.projeto.lojacamisas.util;

public class ValidadorCpf {
    public static boolean isValido(String cpf) {
        if (cpf == null || !cpf.matches("\\d{11}") || cpf.matches("(\\d)\\1{10}")) {
            return false;
        }
        
        try {
            int d1 = 0, d2 = 0;
            for (int i = 0; i < 9; i++) {
                int digito = Character.getNumericValue(cpf.charAt(i));
                d1 += (10 - i) * digito;
                d2 += (11 - i) * digito;
            }
            d1 = 11 - (d1 % 11);
            if (d1 > 9) d1 = 0;
            d2 += 2 * d1;
            d2 = 11 - (d2 % 11);
            if (d2 > 9) d2 = 0;
            return d1 == Character.getNumericValue(cpf.charAt(9)) &&
                   d2 == Character.getNumericValue(cpf.charAt(10));
        } catch (Exception e) {
            return false;
        }
    }
}