package hojas;

import composite.ContextoCombate;
import composite.ElementoCombate;
import composite.ResultadoAtaque;

public class AtaqueEspada implements ElementoCombate {
    private final int dano;

    public AtaqueEspada(int dano) {
        this.dano = Math.max(0, dano);
    }

    @Override
    public ResultadoAtaque ejecutar(ContextoCombate contexto) {
        int danoReal = Math.max(1, dano - contexto.defensaObjetivo() / 4);
        return new ResultadoAtaque("Golpe de espada", danoReal, true);
    }
}
