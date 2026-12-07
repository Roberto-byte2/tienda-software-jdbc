package base.enums;

public enum TipoLicencia {
    PUBLICA("Pública"),
    PRIVATIVA("Privativa");

    private final String valor;

    TipoLicencia(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}