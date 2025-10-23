package introduction.app;

public enum Estado {
    PENDIENTE, COMPLETADA;

    @Override
    public String toString() {
        return switch (this) {
            case PENDIENTE -> "pendiente";
            case COMPLETADA -> "completada";
        };
    }
}
