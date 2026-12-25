package base.enums;

/**
 * Enumeración que clasifica el modelo de licenciamiento del software registrado
 * en la aplicación.
 *
 * <p>Permite distinguir entre licencias de carácter público/abierto (asociadas {@code softwarelibre})
 * y licencias de uso comercial (asociadas a {@code softwareprivado}).</p>
 */
public enum TipoLicencia {
    /** Licencia pública o de código abierto. */
    PUBLICA("Pública"),
    /** Licencia privativa o comercial. */
    PRIVATIVA("Privativa");

    private final String valor;

    /**
     * Crea una constante de {@code TipoLicencia} con su etiqueta legible.
     *
     * @param valor nombre descriptivo del tipo de licencia
     */
    TipoLicencia(String valor) {
        this.valor = valor;
    }

    /**
     * Devuelve la etiqueta legible asociada al tipo de licencia.
     *
     * @return representación textual del tipo de licencia
     */
    public String getValor() {
        return valor;
    }
}