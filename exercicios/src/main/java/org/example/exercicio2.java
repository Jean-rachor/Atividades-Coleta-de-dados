package org.example;


import java.util.Random;
public class exercicio2 {
    public static void main(String[] args) {


    Random random = new Random();//Ativa a fução random com random

    float valor = random.nextFloat() * 100f;//Random gera o valor de 0.0 a 100.0 e armazena na variável 'valor'

    if (90 > valor) {
        System.out.println("ALERTA: Nível Crítico - Abrir Válvula de Escoamento!");
    }
    else if (10 > valor){
        System.out.println("ALERTA: Nível Baixo - Ativar Bomba de Enchimento!");
    }
    else {
        System.out.println( "Sistema Estável");
    }
}
}
