package juego;

public class Jefe {
    private final String nombre;
    private int vida;
    private final int defensa;
    private final String descripcion;

    public Jefe(String nombre, int vida, int defensa, String descripcion) {
        this.nombre = nombre;
        this.vida = vida;
        this.defensa = defensa;
        this.descripcion = descripcion;
    }

    public String obtenerNombre() {
        return nombre;
    }

    public int obtenerVida() {
        return vida;
    }

    public int obtenerDefensa() {
        return defensa;
    }

    public String obtenerDescripcion() {
        return descripcion;
    }

    public void recibirDano(int dano) {
        vida = Math.max(0, vida - Math.max(0, dano));
    }

    public boolean estaDerrotado() {
        return vida <= 0;
    }
}
