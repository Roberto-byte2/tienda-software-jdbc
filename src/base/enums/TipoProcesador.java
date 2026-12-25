package base.enums;

/**
 * Enumeración que define las arquitecturas o configuraciones de procesador
 * admitidas por los programas del catálogo.
 *
 * <p>Mezcla arquitecturas de conjunto de instrucciones (como {@code x86_64} o
 * {@code ARM64}) y referencias de núcleos utilizadas en los formularios y filtros
 * de la aplicación.</p>
 */
public enum TipoProcesador {
    /** Arquitectura x86 de 32 bits. */
    X86_32("x86 (32 bits)"),
    /** Arquitectura x86 de 64 bits (AMD64 / Intel 64). */
    X86_64("x86_64 (64 bits)"),
    /** Arquitectura ARM de 64 bits (AArch64). */
    ARM64("ARM64"),
    /** Requisito o etiqueta de procesador de doble núcleo. */
    DUAL_CORE("Dual Core"),
    /** Requisito o etiqueta de procesador de cuatro núcleos. */
    QUAD_CORE("Quad Core"),
    /** Requisito o etiqueta de procesador de ocho núcleos. */
    OCTA_CORE("Octa Core");

    private final String valor;

    /**
     * Crea una constante de {@code TipoProcesador} con su etiqueta descriptiva.
     *
     * @param valor texto legible asociado al tipo de procesador
     */
    TipoProcesador(String valor) {
        this.valor = valor;
    }

    /**
     * Devuelve la etiqueta descriptiva del tipo de procesador.
     *
     * @return representación textual del procesador
     */
    public String getValor() {
        return valor;
    }
}