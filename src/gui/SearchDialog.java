package gui;

import util.Util;

import javax.swing.*;
import java.awt.*;

/**
 * Diálogo modal de búsqueda y filtrado de registros en la interfaz Swing de
 * {@code PracticaUD2RobertoTorroba}.
 *
 * <p>Agrupa los criterios de consulta mediante un {@link ButtonGroup}
 * (creador, licencia, software libre o software privativo) y expone el campo
 * de texto, el botón de acción y la tabla de resultados para que
 * {@link Controlador} ejecute la consulta sobre {@link Modelo}.</p>
 */
public class SearchDialog extends JDialog {
    /** Panel raíz diseñado en el formulario Swing. */
    private JPanel panel1;
    /** Campo de texto donde se introduce el término de búsqueda. */
    JTextField txtBusqueda;
    /** Opción de búsqueda por creador o desarrollador. */
    JRadioButton btnBuscarCreador;
    /** Opción de búsqueda por licencia. */
    JRadioButton btnBuscarLicencia;
    /** Opción de búsqueda restringida a software libre. */
    JRadioButton btnBuscarLibre;
    /** Opción de búsqueda restringida a software privativo. */
    JRadioButton btnBuscarPrivado;
    /** Botón que dispara la búsqueda y actúa como botón por defecto del diálogo. */
    JButton btnBuscar;
    /** Tabla en la que se muestran las coincidencias devueltas. */
    JTable table1;
    JPanel panelFiltrosSoftware;
    JComboBox comboBoxBuscarCreadores;
    JComboBox comboBoxBuscarLicencias;
    JCheckBox windows10CheckBox;
    JCheckBox debianCheckBox;
    JCheckBox fedoraCheckBox;
    JCheckBox openSUSECheckBox;
    JCheckBox windows11CheckBox;
    JCheckBox ubuntuCheckBox;
    JCheckBox redHatCheckBox;
    JCheckBox freeBSDCheckBox;
    JCheckBox macOSCheckBox;
    JCheckBox linuxMintCheckBox;
    JCheckBox archCheckBox;
    JCheckBox linuxGerCheckBox;
    JCheckBox windowsSerCheckBox;
    JCheckBox multiplataformaCheckBox;
    /** Agrupación de radio buttons para garantizar exclusión mutua en el filtro. */
    private ButtonGroup grupoBusqueda;
    /** Ventana propietaria usada para centrar el diálogo. */
    private Frame owner;

    /**
     * Construye el diálogo modal de búsqueda asociado a la ventana principal.
     *
     * @param owner ventana padre que bloquea el diálogo mientras está abierto
     */
    public SearchDialog(Frame owner) {
        super(owner, "Buscar", true);
        this.owner = owner;
        initDialog();
    }

    /**
     * Inicializa el panel raíz (con respaldo si falta el enlace del formulario),
     * el grupo de criterios, el estilo del botón principal y el tamaño mínimo.
     */
    private void initDialog() {
        if (panel1 == null) {
            panel1 = new JPanel(new BorderLayout());
            panel1.add(new JLabel("Error: SearchDialog.form no está vinculado a panel1"), BorderLayout.CENTER);
        }
        if (panelFiltrosSoftware != null) {
            panelFiltrosSoftware.setVisible(false);
        }

        setContentPane(panel1);
        panel1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        grupoBusqueda = new ButtonGroup();
        grupoBusqueda.add(btnBuscarCreador);
        grupoBusqueda.add(btnBuscarLicencia);
        grupoBusqueda.add(btnBuscarLibre);
        grupoBusqueda.add(btnBuscarPrivado);
        if (btnBuscarCreador != null) {
            btnBuscarCreador.setSelected(true);
        }

        if (btnBuscar != null) {
            Util.estilizarBotonAzul(btnBuscar);
            getRootPane().setDefaultButton(btnBuscar);
        }

        pack();
        setMinimumSize(new Dimension(Math.max(getWidth(), 700), Math.max(getHeight(), 400)));
        setLocationRelativeTo(owner);
    }

}