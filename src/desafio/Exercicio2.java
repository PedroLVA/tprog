package desafio;

public class Exercicio2 {
    public static void main(String[] args) {
        Mensagem formatador = (texto) -> System.out.println("[MENSAGEM]: " + texto);

        formatador.exibir("Bem vindo ao mundo das interfaces funcionais");
        formatador.exibir("Este e um teste do lambda.");
    }
}
