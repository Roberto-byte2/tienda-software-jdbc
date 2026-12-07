package base.enums;

public enum SistemaOperativo {
    WINDOWS_10("Windows 10"),
    WINDOWS_11("Windows 11"),
    WINDOWS_SERVER("Windows Server"),
    DEBIAN("Debian"),
    UBUNTU("Ubuntu"),
    LINUX_MINT("Linux Mint"),
    FEDORA("Fedora"),
    RED_HAT("Red Hat Enterprise Linux"),
    ARCH_LINUX("Arch Linux"),
    OPENSUSE("openSUSE"),
    LINUX_GENERAL("Linux (General)"),
    MACOS("macOS"),
    FREEBSD("FreeBSD"),
    MULTIPLATAFORMA("Multiplataforma");

    private final String valor;

    SistemaOperativo(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}