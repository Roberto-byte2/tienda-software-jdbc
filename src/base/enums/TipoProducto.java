package base.enums;

/**
 * Enumeración que define las categorías funcionales del software gestionado en
 * {@code PracticaUD2RobertoTorroba}.
 *
 * <p>Se emplea para clasificar y filtrar registros en la interfaz Swing y
 * mantener coherencia categórica entre las entidades de software libre y
 * privativo.</p>
 */
public enum TipoProducto {
    /** Aplicaciones de mantenimiento, diagnóstico o administración del sistema. */
    HERRAMIENTAS_SISTEMA("Herramientas del sistema"),
    /** Utilidades de particionado, clonación, respaldo o gestión de unidades. */
    DISCO_ALMACENAMIENTO("Disco y almacenamiento"),
    /** Herramientas auxiliares de uso general. */
    UTILIDADES("Utilidades"),
    /** Suites y aplicaciones de oficina, documentos y hojas de cálculo. */
    OFIMATICA("Ofimática"),
    /** Entornos, compiladores, editores y herramientas de programación. */
    DESARROLLO("Desarrollo"),
    /** Software de monitorización, cortafuegos, VPN o análisis de red. */
    RED_SEGURIDAD("Red y seguridad"),
    /** Reproductores, edición de audio/vídeo y tratamiento gráfico. */
    MULTIMEDIA("Multimedia");

    private final String valor;

    /**
     * Crea una constante de {@code TipoProducto} con su etiqueta descriptiva.
     *
     * @param valor categoría legible asociada al producto
     */
    TipoProducto(String valor) {
        this.valor = valor;
    }

    /**
     * Devuelve la etiqueta legible asociada a la categoría del producto.
     *
     * @return representación textual de {@code TipoProducto}
     */
    public String getValor() {
        return valor;
    }
}