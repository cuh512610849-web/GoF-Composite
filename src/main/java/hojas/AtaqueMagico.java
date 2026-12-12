package hojas;

import composite.ContextoCombate;
import composite.ElementoCombate;
import composite.ResultadoAtaque;

public class AtaqueMagico implements ElementoCombate {
    private final int dano;

    public AtaqueMagico(int dano) {
        this.dano = Math.max(0, dano);
    }

    @Override
    public ResultadoAtaque ejecutar(ContextoCombate contexto) {
        int danoReal = dano + (dano / 5);
        if (contexto.defensaObjetivo() >= 30) {
            danoReal -= 3;
        }
        return new ResultadoAtaque("Hechizo arcano", Math.max(1, danoReal), true);
    }
}
