package desafio;

public class Exercicio1 {
    public static void main(String[] args) {
        Conversor paraMaiusculas = (texto) -> texto.toUpperCase();
        Conversor inverterString = (texto) -> new StringBuilder(texto).reverse().toString();

        System.out.println("--- Testando Conversor para Maiusculas--");
        System.out.println(paraMaiusculas.converter("java e divertido "));
        System.out.println(paraMaiusculas.converter("Lambda Expressions"));

        System.out.println("\n--- Testando Conversor para Inverter String ---");
        System.out.println(inverterString.converter("socorram me subi no onibus em marrocos"));
        System.out.println(inverterString.converter("amor"));
    }
}