package org.example;
import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);//Função input é utilizada para ler o numero que for colocado

        Scanner sensor = new Scanner(System.in);

        System.out.print("Digite nome do sensor: ");

        String s = sensor.nextLine(); // Lê a linha anterior e poe o valor gerado

        Scanner valor = new Scanner(System.in); //Variavel valor é substituida pelo valor alocado pela pessoa
        System.out.print("Digite sua quantas unidades: ");
        int v = sensor.nextInt();

        System.out.println("Sensor " + s + " registado com o valor " + v +
                " unidades.");

        input.close();

    }
}


