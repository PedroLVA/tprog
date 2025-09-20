package desafio;

public class Desafio {
    public static void main(String[] args) {
        Validador<String> stringNaoVazia = (s) -> s != null && !s.trim().isEmpty();

        Validador<Integer> numeroPositivo = (n) -> n != null && n > 0;

        Validador<String> senhaValida = (senha) -> {
            if (senha == null || senha.length() < 8) {
                return false;
            }
            return senha.matches(".*[0-9].*");
        };

        System.out.println("--- Testando Validador de String Não Vazia ---");
        System.out.println("A string 'Java' é valida? " + stringNaoVazia.validar("Java"));
        System.out.println("A string '' é va0lida? " + stringNaoVazia.validar(""));
        System.out.println("A string '   ' é válida? " + stringNaoVazia.validar("   "));
        System.out.println("Um valor nulo é  válido " + stringNaoVazia.validar(null));

        System.out.println("\n--- Testando Validador de Número Positivo ---");
        System.out.println("O numero 10 é positivo? " + numeroPositivo.validar(10));
        System.out.println("O número -5 é positivo? " + numeroPositivo.validar(-5));
        System.out.println("O número 0 é positivo? " + numeroPositivo.validar(0));
        System.out.println("Um valor nulo é positivo ? " + numeroPositivo.validar(null));

        System.out.println("\n--- Testando Validador de Senha ---");
        System.out.println("A senha 'senha123' é válida ? " + senhaValida.validar("senha123"));
        System.out.println("A senha 'senhaforte' é válida? " + senhaValida.validar("senhaforte"));
        System.out.println("A senha 's123' e válida? " + senhaValida.validar("s123"));
        System.out.println("A senha 'outrasenhafortecomnumero9' é valida? " + senhaValida.validar("outrasenhafortecomnumero9"));
    }
}
