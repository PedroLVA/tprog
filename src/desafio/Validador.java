package desafio;

@FunctionalInterface
interface Validador<T> {
    boolean validar(T valor);
}