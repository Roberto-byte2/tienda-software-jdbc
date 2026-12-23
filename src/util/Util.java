package util;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.Set;

public class Util {
    public static void mensajeError(String mensaje) {
        JOptionPane.showMessageDialog(null,
                mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static int mensajeConfirmacion(String mensaje, String titulo) {
        JOptionPane pane = new JOptionPane(
                mensaje,
                JOptionPane.QUESTION_MESSAGE,
                JOptionPane.YES_NO_OPTION
        );

        JDialog dialog = pane.createDialog(titulo);
        estilizarBotonesDialogo(dialog);
        dialog.setVisible(true);
        dialog.dispose();

        Object valor = pane.getValue();
        return (valor instanceof Integer) ? (Integer) valor : JOptionPane.CLOSED_OPTION;
    }

    private static void estilizarBotonesDialogo(Container container) {
        for (Component comp : container.getComponents()) {
            if (comp instanceof JButton) {
                estilizarBotonAzul((JButton) comp);
            } else if (comp instanceof Container) {
                estilizarBotonesDialogo((Container) comp);
            }
        }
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


