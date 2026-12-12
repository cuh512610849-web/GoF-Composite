package composite;

public interface ElementoCombate {
    ResultadoAtaque ejecutar(ContextoCombate contexto);

    default void agregar(ElementoCombate elemento) {
        throw new UnsupportedOperationException("Las hojas no permiten agregar elementos.");
    }

    default void quitar(ElementoCombate elemento) {
        throw new UnsupportedOperationException("Las hojas no permiten quitar elementos.");
    }

    default java.util.List<ElementoCombate> obtenerHijos() {
        return java.util.Collections.emptyList();
    }
}
