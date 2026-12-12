package hojas;

import composite.ContextoCombate;
import composite.ElementoCombate;
import composite.ResultadoAtaque;

public class DefensaGuardia implements ElementoCombate {
    @Override
    public ResultadoAtaque ejecutar(ContextoCombate contexto) {
        return new ResultadoAtaque("Guardia defensiva preparada", 0, true);
    }
}
