package compuesto;

import composite.ContextoCombate;
import composite.ElementoCombate;
import composite.ResultadoAtaque;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SecuenciaTactica implements ElementoCombate {
    private final String nombre;
    private final List<ElementoCombate> hijos = new ArrayList<>();

    public SecuenciaTactica(String nombre) {
        this.nombre = nombre == null ? "Secuencia" : nombre;
    }

    @Override
    public void agregar(ElementoCombate elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("El elemento no puede ser nulo.");
        }
        hijos.add(elemento);
    }

    @Override
    public void quitar(ElementoCombate elemento) {
        hijos.remove(elemento);
    }

    @Override
    public List<ElementoCombate> obtenerHijos() {
        return Collections.unmodifiableList(hijos);
    }

    @Override
    public ResultadoAtaque ejecutar(ContextoCombate contexto) {
        int danoTotal = 0;
        List<String> acciones = new ArrayList<>();
        acciones.add("Inicio de " + nombre);
        for (ElementoCombate hijo : hijos) {
            ResultadoAtaque resultado = hijo.ejecutar(contexto);
            danoTotal += resultado.dano();
            acciones.add("  " + resultado.descripcion() + ": " + resultado.dano() + " de dano");
        }
        acciones.add("Fin de " + nombre);
        return new ResultadoAtaque(String.join(System.lineSeparator(), acciones), danoTotal, true);
    }

    public String obtenerNombre() {
        return nombre;
    }
}
