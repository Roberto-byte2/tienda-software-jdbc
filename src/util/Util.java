package util;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;

public class Util {
    public static void mensajeError(String mensaje) {
        JOptionPane.showMessageDialog(null,
                mensaje,"Error",JOptionPane.ERROR_MESSAGE);
    }
    public static int mensajeConfirmacion(String mensaje,String titulo) {
        return JOptionPane.showConfirmDialog(null,mensaje,
                titulo,JOptionPane.YES_NO_OPTION);
    }
    public static void showErrorAlert(String mensaje) {
        JOptionPane.showMessageDialog(null,mensaje,
                "Error",JOptionPane.ERROR_MESSAGE);
    }
    public static void showWarningAlert(String mensaje) {
        JOptionPane.showMessageDialog(null,mensaje,
                "Aviso",JOptionPane.WARNING_MESSAGE);
    }
    public static void showInfoAlert(String mensaje) {
        JOptionPane.showMessageDialog(null,mensaje,
                "Informacion",JOptionPane.INFORMATION_MESSAGE);
    }
}
