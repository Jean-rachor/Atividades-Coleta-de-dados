package org.example;
public class exercicio5 {
    public static void main(String[] args) {
        double valorBruto = 512;
        double resultado = converterEscala(valorBruto);

        // Exibe o resultado formatado
        System.out.printf("O valor na escala de 0-100%% é: %.2f%%\n", resultado);
        System.out.println("Teste de gitHub");
    }

    /**
     * Método estático que converte uma leitura de 10 bits (0-1023)
     * para uma escala percentual (0-100%).
     */
    public static double converterEscala(double valor) {

        double escala = (valor / 1023.0) * 100; // Aplicando a fórmula: (valor / 1023.0) * 100

        return escala; // Retorna o valor calculado
    }
}

