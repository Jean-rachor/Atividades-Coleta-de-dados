package org.example;

import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hora = 1;        // Contador para o ciclo
        double soma = 0;     // Variável para acumular a produção
        double producao;     // Variável para ler o valor atual

        // O ciclo vai repetir enquanto a hora for menor ou igual a 5
        while (hora <= 5) {
            System.out.print("Digite a produção da hora " + hora + ": ");
            producao = sc.nextDouble();
            soma = soma + producao; // Adiciona o valor digitado ao total
            hora++;                 // Incrementa o contador (importante!)
        }

        // Cálculo da média
        double media = soma / 5;

        // Exibição dos resultados
        System.out.println("\n--- Resultado Final ---");
        System.out.println("Soma total de peças: " + soma);
        System.out.println("Média horária: " + media + " peças/hora");

                sc.close();
            }
        }



