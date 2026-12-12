package composite;

public record ContextoCombate(String nombreObjetivo, int defensaObjetivo) {
    public ContextoCombate {
        nombreObjetivo = nombreObjetivo == null ? "objetivo" : nombreObjetivo;
        defensaObjetivo = Math.max(0, defensaObjetivo);
    }
}
