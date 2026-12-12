package compuesto;

import composite.ContextoCombate;
import hojas.AtaqueEspada;
import hojas.AtaqueMagico;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SecuenciaTacticaPrueba {
    @Test
    void hojaYCompuestoUsanLaMismaOperacion() {
        ContextoCombate contexto = new ContextoCombate("Jefe", 10);
        AtaqueEspada hoja = new AtaqueEspada(20);

        SecuenciaTactica compuesto = new SecuenciaTactica("Combo");
        compuesto.agregar(hoja);
        compuesto.agregar(new AtaqueMagico(10));

        assertTrue(hoja.ejecutar(contexto).exitoso());
        assertTrue(compuesto.ejecutar(contexto).exitoso());
        assertTrue(compuesto.ejecutar(contexto).dano() > 0);
    }

    @Test
    void recorridoEsRecursivoYPermiteAgregarQuitar() {
        ContextoCombate contexto = new ContextoCombate("Jefe", 5);
        SecuenciaTactica exterior = new SecuenciaTactica("Exterior");
        SecuenciaTactica interior = new SecuenciaTactica("Interior");
        AtaqueEspada temporal = new AtaqueEspada(15);
        interior.agregar(new AtaqueMagico(8));
        exterior.agregar(new AtaqueEspada(10));
        exterior.agregar(interior);

        assertEquals(2, exterior.obtenerHijos().size());
        exterior.agregar(temporal);
        assertEquals(3, exterior.obtenerHijos().size());
        exterior.quitar(temporal);
        assertEquals(2, exterior.obtenerHijos().size());

        var resultado = exterior.ejecutar(contexto);
        assertTrue(resultado.descripcion().contains("Inicio de Exterior"));
        assertTrue(resultado.descripcion().contains("Inicio de Interior"));
        assertTrue(resultado.descripcion().contains("Fin de Interior"));
    }
}
