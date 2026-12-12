package composite;

public record ResultadoAtaque(String descripcion, int dano, boolean exitoso) {
    public ResultadoAtaque {
        descripcion = descripcion == null ? "" : descripcion;
    }
}
