package base.enums;

/**
 * Enumeración que define los requisitos mínimos o recomendados de memoria RAM
 * para el software gestionado en {@code PracticaUD2RobertoTorroba}.
 *
 * <p>Facilita la selección homogénea en formularios Swing y filtros del catálogo,
 * evitando entradas libres inconsistentes en la capa de persistencia.</p>
 */
public enum TipoRam {
    /** Requisito de 2 GB de memoria RAM. */
    RAM_2GB("2 GB"),
    /** Requisito de 4 GB de memoria RAM. */
    RAM_4GB("4 GB"),
    /** Requisito de 8 GB de memoria RAM. */
    RAM_8GB("8 GB"),
    /** Requisito de 16 GB de memoria RAM. */
    RAM_16GB("16 GB"),
    /** Requisito de 32 GB de memoria RAM. */
    RAM_32GB("32 GB"),
    /** Requisito de 64 GB de memoria RAM. */
    RAM_64GB("64 GB");

    private final String valor;

    /**
     * Crea una constante de {@code TipoRam} con su etiqueta legible.
     *
     * @param valor capacidad de memoria formateada para mostrar en interfaz
     */
    TipoRam(String valor) {
        this.valor = valor;
    }

    /**
     * Devuelve la etiqueta legible asociada a la capacidad de RAM.
     *
     * @return representación textual de la memoria RAM
     */
    public String getValor() {
        return valor;
    }
}