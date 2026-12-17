package com.gerador;

import java.security.SecureRandom;

public class GeradorSenha {
    
    public static String gerar(int tamanho, boolean maiusculas, boolean minusculas, boolean numeros, boolean simbolos) {
        // Se nada for marcado, usa todos os tipos
        if (!maiusculas && !minusculas && !numeros && !simbolos) {
            maiusculas = true;
            minusculas = true;
            numeros = true;
            simbolos = true;
        }

        StringBuilder caracteresPermitidos = new StringBuilder();
        
        if (maiusculas) caracteresPermitidos.append("ABCDEFGHIJKLMNOPQRSTUVWXYZ");
        if (minusculas) caracteresPermitidos.append("abcdefghijklmnopqrstuvwxyz");
        if (numeros) caracteresPermitidos.append("0123456789");
        if (simbolos) caracteresPermitidos.append("!@#$%&*");

        // SecureRandom é indicado para senhas, ao contrário de Random
        SecureRandom random = new SecureRandom();
        StringBuilder senha = new StringBuilder();
        
        for (int i = 0; i < tamanho; i++) {
            int indice = random.nextInt(caracteresPermitidos.length());
            senha.append(caracteresPermitidos.charAt(indice));
        }
        
        return senha.toString();
    }
}
