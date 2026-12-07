package base.enums;

public enum TipoProcesador {
    X86_32("x86 (32 bits)"),
    X86_64("x86_64 (64 bits)"),
    ARM64("ARM64"),
    DUAL_CORE("Dual Core"),
    QUAD_CORE("Quad Core"),
    OCTA_CORE("Octa Core");

    private final String valor;

    TipoProcesador(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}