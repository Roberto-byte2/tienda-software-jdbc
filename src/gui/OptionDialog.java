package gui;

import util.Util;

import javax.swing.*;
import java.awt.*;

/**
 * Diálogo modal de configuración de conexión a la base de datos en la interfaz
 * Swing de {@code PracticaUD2RobertoTorroba}.
 *
 * <p>Permite editar los parámetros de acceso (dirección IP, puerto, nombre de
 * base de datos, usuario y credenciales) y expone los controles necesarios para
 * que {@link Controlador} lea o aplique los ajustes sobre {@link Modelo}.</p>
 */
public class OptionDialog extends JDialog {
    /** Panel raíz diseñado en el formulario Swing. */
    private JPanel panel1;
    /** Campo para la dirección IP o host del servidor de base de datos. */
    JTextField txtIP;
    /** Campo para el puerto de conexión del servidor. */
    JTextField txtPuerto;
    /** Campo para el nombre de usuario de conexión. */
    JTextField txtUsuario;
    /** Campo de contraseña para el usuario de la aplicación. */
    JPasswordField pfPass;
    /** Campo de contraseña para operaciones administrativas o de conexión. */
    JPasswordField pfAdmin;
    /** Botón para guardar y aplicar los parámetros de configuración. */
    public JButton btnOpcionesGuardar;
    /** Campo para el nombre de la base de datos. */
    JTextField txtBase;
    /** Ventana propietaria usada para centrar el diálogo. */
    private Frame owner;

    /**
     * Construye el diálogo modal de opciones asociado a una ventana principal.
     *
     * @param owner ventana padre que bloquea el diálogo mientras está abierto
     */
    public OptionDialog(Frame owner) {
        super(owner, "Opciones", true);
        this.owner = owner;
        initDialog();
    }

    /**
     * Configura el contenedor principal, márgenes, botón estilizado, tamaño y
     * posición relativa del diálogo.
     */
    public void initDialog() {
        this.setContentPane(panel1);
        this.panel1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Util.estilizarBotonAzul(btnOpcionesGuardar);
        this.pack();
        this.setSize(new Dimension(this.getWidth() + 200, this.getHeight()));
        this.setLocationRelativeTo(owner);
    }
}