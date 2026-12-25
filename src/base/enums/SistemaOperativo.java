package base.enums;

/**
 * Enumeración que representa los sistemas operativos soportados por las aplicaciones
 * registradas en {@code softwarelibre} y {@code softwareprivado}.
 *
 * <p>Cada constante asocia una etiqueta legible pensada para controles de interfaz
 * (como combos o filtros) y para mantener coherencia con los valores esperados en
 * persistencia.</p>
 */
public enum SistemaOperativo {
    /** Microsoft Windows 10. */
    WINDOWS_10("Windows 10"),
    /** Microsoft Windows 11. */
    WINDOWS_11("Windows 11"),
    /** Ediciones de servidor de Microsoft Windows. */
    WINDOWS_SERVER("Windows Server"),
    /** Distribución GNU/Linux Debian. */
    DEBIAN("Debian"),
    /** Distribución GNU/Linux Ubuntu. */
    UBUNTU("Ubuntu"),
    /** Distribución GNU/Linux Linux Mint. */
    LINUX_MINT("Linux Mint"),
    /** Distribución GNU/Linux Fedora. */
    FEDORA("Fedora"),
    /** Distribución empresarial Red Hat Enterprise Linux. */
    RED_HAT("Red Hat Enterprise Linux"),
    /** Distribución rolling-release Arch Linux. */
    ARCH_LINUX("Arch Linux"),
    /** Distribución GNU/Linux openSUSE. */
    OPENSUSE("openSUSE"),
    /** Categoría genérica para distribuciones Linux no listadas. */
    LINUX_GENERAL("Linux (General)"),
    /** Sistema operativo de escritorio de Apple. */
    MACOS("macOS"),
    /** Sistema operativo tipo Unix FreeBSD. */
    FREEBSD("FreeBSD"),
    /** Software ejecutable en múltiples sistemas operativos sin requerir uno concreto. */
    MULTIPLATAFORMA("Multiplataforma");

    private final String valor;

    /**
     * Crea una constante de {@code SistemaOperativo} con su representación textual.
     *
     * @param valor etiqueta legible asociada al sistema operativo
     */
    SistemaOperativo(String valor) {
        this.valor = valor;
    }

    /**
     * Devuelve la etiqueta legible asociada al sistema operativo.
     *
     * @return representación textual del sistema operativo
     */
    public String getValor() {
        return valor;
    }
}