package juego;

import composite.ContextoCombate;
import composite.ElementoCombate;
import compuesto.SecuenciaTactica;
import hojas.AtaqueEspada;
import hojas.AtaqueMagico;
import hojas.DefensaGuardia;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BossRush {
    private final Scanner entrada;
    private final Cazador cazador = new Cazador();

    public BossRush(Scanner entrada) {
        this.entrada = entrada;
    }

    public void iniciar() {
        List<Jefe> jefes = crearJefes();
        System.out.println("=== BOSS RUSH: JERARQUIA DE COMBATE ===");
        for (Jefe jefe : jefes) {
            if (cazador.estaDerrotado()) {
                break;
            }
            combatir(jefe);
        }

        if (cazador.obtenerVictorias() == jefes.size()) {
            System.out.println("\nVICTORIA TOTAL: has vencido el Boss Rush.");
        } else {
            System.out.println("\nDERROTA: el cazador ha sido vencido.");
        }
    }

    private List<Jefe> crearJefes() {
        List<Jefe> jefes = new ArrayList<>();
        jefes.add(new Jefe("Guardián Oxido", 75, 8, "Maestro de las columnas de acero."));
        jefes.add(new Jefe("Bruja de Ceniza", 95, 18, "Controla patrones mágicos imposibles."));
        jefes.add(new Jefe("El Último Titán", 125, 25, "La última defensa del santuario."));
        return jefes;
    }

    private void combatir(Jefe jefe) {
        System.out.println("\n=== JEFE " + jefe.obtenerNombre() + " ===");
        System.out.println(jefe.obtenerDescripcion());

        while (!jefe.estaDerrotado() && !cazador.estaDerrotado()) {
            mostrarEstado(jefe);
            System.out.println("1. Ejecutar combinación individual");
            System.out.println("2. Ejecutar combinación compuesta");
            System.out.println("3. Gestionar combinación compuesta");
            System.out.println("4. Usar pocion");
            System.out.println("5. Ver demostración recursiva");
            System.out.print("Selecciona una opcion: ");
            String opcion = entrada.nextLine().trim();

            switch (opcion) {
                case "1" -> ejecutarHoja(jefe);
                case "2" -> ejecutarCombinacion(jefe);
                case "3" -> gestionarCombinacion();
                case "4" -> usarPocion();
                case "5" -> demostrarComposite(jefe);
                default -> System.out.println("Opcion no valida.");
            }

            if (!jefe.estaDerrotado() && !cazador.estaDerrotado()) {
                int danoJefe = 8 + jefe.obtenerDefensa() / 10;
                cazador.recibirDano(danoJefe);
                System.out.println(jefe.obtenerNombre() + " contraataca por " + danoJefe + " de dano.");
            }
        }

        if (jefe.estaDerrotado()) {
            cazador.sumarVictoria();
            cazador.recuperarEnergia();
            System.out.println(jefe.obtenerNombre() + " ha sido derrotado.");
        }
    }

    private void mostrarEstado(Jefe jefe) {
        System.out.println("Cazador: vida=" + cazador.obtenerVida()
                + " energia=" + cazador.obtenerEnergia()
                + " pociones=" + cazador.obtenerPociones());
        System.out.println(jefe.obtenerNombre() + ": vida=" + jefe.obtenerVida());
    }

    private void ejecutarHoja(Jefe jefe) {
        ElementoCombate hoja = new AtaqueEspada(18);
        ejecutarElemento(hoja, jefe);
    }

    private SecuenciaTactica crearCombinacion() {
        SecuenciaTactica combo = new SecuenciaTactica("Combo principal");
        combo.agregar(new AtaqueEspada(14));
        SecuenciaTactica magia = new SecuenciaTactica("Ráfaga arcana");
        magia.agregar(new AtaqueMagico(12));
        magia.agregar(new DefensaGuardia());
        combo.agregar(magia);
        return combo;
    }

    private void ejecutarCombinacion(Jefe jefe) {
        ejecutarElemento(crearCombinacion(), jefe);
    }

    private void ejecutarElemento(ElementoCombate elemento, Jefe jefe) {
        ContextoCombate contexto = new ContextoCombate(jefe.obtenerNombre(), jefe.obtenerDefensa());
        var resultado = elemento.ejecutar(contexto);
        System.out.println(resultado.descripcion());
        jefe.recibirDano(resultado.dano());
        cazador.consumirEnergia(5);
    }

    private void gestionarCombinacion() {
        SecuenciaTactica combo = crearCombinacion();
        AtaqueEspada ataqueTemporal = new AtaqueEspada(22);
        System.out.println("\nGestion de hijos del Composite:");
        System.out.println("Antes: " + combo.obtenerHijos().size() + " hijos.");
        combo.agregar(ataqueTemporal);
        System.out.println("Despues de agregar: " + combo.obtenerHijos().size() + " hijos.");
        combo.quitar(ataqueTemporal);
        System.out.println("Despues de quitar: " + combo.obtenerHijos().size() + " hijos.");
    }

    private void usarPocion() {
        if (cazador.usarPocion()) {
            System.out.println("Pocion usada. Vida recuperada.");
        } else {
            System.out.println("No hay pociones disponibles o la vida ya esta completa.");
        }
    }

    private void demostrarComposite(Jefe jefe) {
        ElementoCombate hoja = new AtaqueEspada(16);
        System.out.println("\nPrueba del cliente: hoja individual");
        ejecutarElemento(hoja, jefe);

        SecuenciaTactica exterior = new SecuenciaTactica("Patron exterior");
        SecuenciaTactica interior = new SecuenciaTactica("Patron interior");
        interior.agregar(new AtaqueMagico(10));
        exterior.agregar(new AtaqueEspada(12));
        exterior.agregar(interior);

        System.out.println("Prueba del cliente: compuesto recursivo");
        ejecutarElemento(exterior, jefe);

        ElementoCombate temporal = new AtaqueEspada(20);
        exterior.agregar(temporal);
        System.out.println("Agregado temporal. Hijos: " + exterior.obtenerHijos().size());
        ejecutarElemento(exterior, jefe);
        exterior.quitar(temporal);
        System.out.println("Temporal retirado. Hijos: " + exterior.obtenerHijos().size());
    }
}
