package org.example;
public class exercicio4 {
    public static void main(String[] args) {
        int[] historico = {1, 0, 1, 1}; //Exemplo de dados
        int contadorOperacao = 0; //Variável para guardar a contagem


        for (int i = 0; i < historico.length; i++) {//Função array vai do índice 0 até o final

            if (historico[i] == 1) {//Verifica se o valor é igual a 1
                contadorOperacao++; //Se for 1, soma no contador
            }
        }

        // Exibe o resultado final
        System.out.println("A máquina esteve 'Em Operação' " + contadorOperacao + " vezes.");

        // Opcional: Calcular a porcentagem de operação
        double percentual = (contadorOperacao / (double) historico.length) * 100;
        System.out.println("Disponibilidade: " + percentual + "%");
    }
}
