package base.enums;

public enum TipoRam {
    RAM_2GB("2 GB"),
    RAM_4GB("4 GB"),
    RAM_8GB("8 GB"),
    RAM_16GB("16 GB"),
    RAM_32GB("32 GB"),
    RAM_64GB("64 GB");

    private final String valor;

    TipoRam(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}