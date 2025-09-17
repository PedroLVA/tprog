package exercicios_desafios;

@FunctionalInterface
interface Validador<T> {
    boolean validar(T valor);
}
