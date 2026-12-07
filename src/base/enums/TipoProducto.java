package base.enums;

public enum TipoProducto {
    HERRAMIENTAS_SISTEMA("Herramientas del sistema"),
    DISCO_ALMACENAMIENTO("Disco y almacenamiento"),
    UTILIDADES("Utilidades"),
    OFIMATICA("Ofimática"),
    DESARROLLO("Desarrollo"),
    RED_SEGURIDAD("Red y seguridad"),
    MULTIMEDIA("Multimedia");

    private final String valor;

    TipoProducto(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}