package exercicios_desafios;

public class MainExercicios {
    public static void main(String[] args) {
        String nome = "Pedro";
        String nom2 = "Tales";
        Conversor conversorMaiusculas = text -> text.toUpperCase();
        Conversor conversorMenoscula = text -> text.toLowerCase();


        String textoMaiusculo1 = conversorMaiusculas.converter(nome);
        String textoMaiusculo2 = conversorMaiusculas.converter(nom2);


        Validador<String> validadorStringNaoVazia = s -> !s.isEmpty();

        Validador<Integer> validadorNumeroPositivo = n -> n > 0;

        Validador<String> validadorSenhaForte = senha -> {
            if (senha.length() < 8) {
                return false;
            }
            return senha.matches(".*\\d.*");
        };

        // Testes
        System.out.println("--- Validação de String Não Vazia ---");
        System.out.println("Texto 'ola': " + validadorStringNaoVazia.validar("ola")); // true
        System.out.println("Texto '': " + validadorStringNaoVazia.validar("")); // false

        System.out.println("\n--- Validação de Número Positivo ---");
        System.out.println("Número 10: " + validadorNumeroPositivo.validar(10)); // true
        System.out.println("Número -5: " + validadorNumeroPositivo.validar(-5)); // false
        System.out.println("Número 0: " + validadorNumeroPositivo.validar(0)); // false

        System.out.println("\n--- Validação de Senha Forte ---");
        System.out.println("Senha 'abcde123': " + validadorSenhaForte.validar("abcde123")); // true
        System.out.println("Senha 'abcdefgh': " + validadorSenhaForte.validar("abcdefgh")); // false
        System.out.println("Senha 'a1': " + validadorSenhaForte.validar("a1")); // false

    }
}
