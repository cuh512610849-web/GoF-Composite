package ui;

import juego.BossRush;
import composite.ContextoCombate;
import compuesto.SecuenciaTactica;
import hojas.AtaqueEspada;
import hojas.AtaqueMagico;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Composite aplicado a Boss Rush");
        while (true) {
            System.out.println("\n1. Jugar Boss Rush");
            System.out.println("2. Ejecutar prueba clara de Composite");
            System.out.println("3. Salir");
            System.out.print("Selecciona una opcion: ");
            String opcion = entrada.nextLine().trim();
            if ("1".equals(opcion)) {
                new BossRush(entrada).iniciar();
            } else if ("2".equals(opcion)) {
                ejecutarPruebaComposite();
            } else if ("3".equals(opcion)) {
                System.out.println("Hasta pronto.");
                return;
            } else {
                System.out.println("Opcion no valida.");
            }
        }
    }

    private static void ejecutarPruebaComposite() {
        System.out.println("\n=== PRUEBA DE HOJA Y COMPUESTO ===");
        var hoja = new AtaqueEspada(18);
        var contexto = new ContextoCombate("Jefe de prueba", 10);
        var resultadoHoja = hoja.ejecutar(contexto);
        System.out.println("Hoja individual: " + resultadoHoja.descripcion()
                + " | dano=" + resultadoHoja.dano());

        var compuestoExterno = new SecuenciaTactica("Patron exterior");
        var compuestoInterno = new SecuenciaTactica("Patron interior");
        compuestoInterno.agregar(new AtaqueMagico(12));
        compuestoExterno.agregar(new AtaqueEspada(14));
        compuestoExterno.agregar(compuestoInterno);
        var resultadoCompuesto = compuestoExterno.ejecutar(contexto);
        System.out.println("Compuesto recursivo:" + System.lineSeparator()
                + resultadoCompuesto.descripcion()
                + " | dano total=" + resultadoCompuesto.dano());

        var temporal = new AtaqueEspada(20);
        compuestoExterno.agregar(temporal);
        System.out.println("Tras agregar temporal: "
                + compuestoExterno.obtenerHijos().size() + " hijos.");
        compuestoExterno.quitar(temporal);
        System.out.println("Tras quitar temporal: "
                + compuestoExterno.obtenerHijos().size() + " hijos.");
    }
}
