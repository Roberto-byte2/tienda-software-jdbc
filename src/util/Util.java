package util;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;

public class Util {
    public static void mensajeError(String mensaje) {
        JOptionPane.showMessageDialog(null,
                mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static int mensajeConfirmacion(String mensaje, String titulo) {
        return JOptionPane.showConfirmDialog(null, mensaje,
                titulo, JOptionPane.YES_NO_OPTION);
    }

    public static void showErrorAlert(String mensaje) {
        JButton btnAceptar = new JButton("Aceptar");
        estilizarBotonAzul(btnAceptar);

        JOptionPane pane = new JOptionPane(
                mensaje,
                JOptionPane.ERROR_MESSAGE,
                JOptionPane.DEFAULT_OPTION,
                null,
                new Object[]{btnAceptar},
                btnAceptar
        );

        JDialog dialog = pane.createDialog(null, "Error");
        btnAceptar.addActionListener(e -> dialog.dispose());
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }
    public static void showWarningAlert(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje,
                "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    public static void showInfoAlert(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje,
                "Informacion", JOptionPane.INFORMATION_MESSAGE);
    }



    public static void estilizarBotonAzul(JButton boton) {
        if (boton == null) {
            return;
        }
        boton.setContentAreaFilled(true);
        boton.setOpaque(true);
        boton.setBackground(new java.awt.Color(55, 85, 115));
        boton.setForeground(java.awt.Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setMargin(new java.awt.Insets(8, 15, 8, 15));
        boton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }


    public static void mostrarAcercaDe(java.awt.Component parent) {
        JButton btnAceptar = new JButton("Aceptar");
        estilizarBotonAzul(btnAceptar);

        JOptionPane pane = new JOptionPane(
                "<html><div style='text-align:center;'>"
                        + "<b>Tienda de software (PracticaUD2RobertoTorroba)</b><br><br>"
                        + "Autor: Roberto Torroba"
                        + "</div></html>",
                JOptionPane.INFORMATION_MESSAGE,
                JOptionPane.DEFAULT_OPTION,
                null,
                new Object[]{btnAceptar},
                btnAceptar
        );
        JDialog dialog = pane.createDialog(parent, "Sobre");
        btnAceptar.addActionListener(e -> dialog.dispose());
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }
}
