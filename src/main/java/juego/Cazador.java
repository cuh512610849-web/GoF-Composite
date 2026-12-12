package juego;

public class Cazador {
    private int vida = 120;
    private int energia = 100;
    private int pociones = 3;
    private int victorias = 0;

    public int obtenerVida() {
        return vida;
    }

    public int obtenerEnergia() {
        return energia;
    }

    public int obtenerPociones() {
        return pociones;
    }

    public int obtenerVictorias() {
        return victorias;
    }

    public boolean usarPocion() {
        if (pociones <= 0 || vida >= 120) {
            return false;
        }
        pociones--;
        vida = Math.min(120, vida + 35);
        return true;
    }

    public void recibirDano(int dano) {
        vida = Math.max(0, vida - Math.max(0, dano));
    }

    public boolean estaDerrotado() {
        return vida <= 0;
    }

    public void consumirEnergia(int cantidad) {
        energia = Math.max(0, energia - cantidad);
    }

    public void recuperarEnergia() {
        energia = Math.min(100, energia + 20);
    }

    public void sumarVictoria() {
        victorias++;
    }
}
