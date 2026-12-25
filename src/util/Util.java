package util;

import javax.swing.*;
import java.awt.*;

/**
 * Clase de utilidades estáticas para la interfaz Swing de
 * {@code PracticaUD2RobertoTorroba}.
 *
 * <p>Centraliza diálogos modales de error, aviso, información y confirmación,
 * así como el estilo visual común aplicado a botones y ventanas emergentes.</p>
 */
public class Util {

    /**
     * Muestra un diálogo modal estándar de error sin componente padre.
     *
     * @param mensaje texto descriptivo del error a mostrar al usuario
     */
    public static void mensajeError(String mensaje) {
        JOptionPane.showMessageDialog(null,
                mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Muestra un diálogo modal de confirmación con opciones Sí/No y botones
     * estilizados.
     *
     * @param mensaje texto de la pregunta o advertencia previa a la acción
     * @param titulo título de la ventana del diálogo
     * @return constante de {@link JOptionPane} ({@code YES_OPTION},
     *         {@code NO_OPTION} o {@code CLOSED_OPTION} si se cierra sin elegir)
     */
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

    /**
     * Recorre recursivamente un contenedor Swing para aplicar
     * {@link #estilizarBotonAzul(JButton)} a todos los botones encontrados.
     *
     * @param container contenedor raíz sobre el que buscar botones
     */
    private static void estilizarBotonesDialogo(Container container) {
        for (Component comp : container.getComponents()) {
            if (comp instanceof JButton) {
                estilizarBotonAzul((JButton) comp);
            } else if (comp instanceof Container) {
                estilizarBotonesDialogo((Container) comp);
            }
        }
    }

    /**
     * Muestra un diálogo modal de error personalizado con botón «Aceptar»
     * estilizado y centrado en pantalla.
     *
     * @param mensaje texto descriptivo del error
     */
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

    /**
     * Muestra un diálogo modal de aviso sin componente padre.
     *
     * @param mensaje texto de advertencia a mostrar
     */
    public static void showWarningAlert(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje,
                "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    /**
     * Muestra un diálogo modal informativo sin componente padre.
     *
     * @param mensaje texto informativo a mostrar
     */
    public static void showInfoAlert(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje,
                "Informacion", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Aplica la paleta corporativa azul, márgenes y cursor de mano a un botón
     * Swing. Si el botón es {@code null}, no realiza ninguna acción.
     *
     * @param boton instancia de {@link JButton} a estilizar
     */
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

    /**
     * Muestra el diálogo «Acerca de» con los datos de la práctica, centrado
     * respecto al componente padre indicado.
     *
     * @param parent componente de referencia para posicionar el diálogo; puede
     *               ser {@code null}
     */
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