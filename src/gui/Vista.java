package gui;

import base.enums.*;
import com.github.lgooddatepicker.components.DatePicker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Vista extends JFrame{
    private JPanel panel1;
    private JTabbedPane tabbedPanel1;
    private static final String TITULO_FRAME = "Tienda de Software";

    // Creador
    private JPanel JpanelCreadores;
    JTextField txtNombreCreador;
    JTextField txtDescripcionCreador;
    JTextField txtPaisCreador;
    DatePicker fechaFundacionCreador;
    private JTable creadoresTabla;
    JButton btnAnadirCreador;
    JButton btnModificarCreador;
    JButton btnEliminarCreador;
    JButton btnLimpiarCreador;

    // Licencia
    private JPanel JpanelLicencias;
    JTextField txtNombreLicencia;
    JTextArea txtDescripcionLicencia;
    JComboBox comboTipoLicencia;
    DatePicker fechaCreacionLicencia;
    private JTable licenciasTabla;
    JButton btnAnadirLicencia;
    JButton btnModificarLicencia;
    JButton btnEliminarLicencia;
    JButton btnLimpiarLicencias;

    // Libre
    private JPanel JpanelLibre;
    JTextField txtNombreLibre;
    JTextArea txtDescripcionLibre;
    JComboBox comboCreadorLibre;
    JComboBox comboLicenciaLibre;
    JComboBox comboSistemaOperativoLibre;
    JComboBox comboTipoProductoLibre;
    DatePicker fechaPublicacionLibre;
    private JTable softwareLibreTabla;
    JButton btnAnadirLibre;
    JButton btnModificarLibre;
    JButton btnEliminarLibre;
    JButton btnLimpiarLibre;

    // Privado
    private JPanel JpanelPrivado;
    JTextField txtNombrePrivado;
    JTextArea txtDescripcionPrivado;
    JComboBox comboCreadorPrivado;
    JComboBox comboLicenciaPrivado;
    JTextField txtPrecioPrivado;
    JComboBox comboRamPrivado;
    JComboBox comboProcesadorPrivado;
    JComboBox comboTipoProductoPrivado;
    JComboBox comboSistemaOperativoPrivado;
    DatePicker fechaPublicacionPrivado;
    private JTable softwarePrivadoTabla;
    JButton btnAnadirPrivado;
    JButton btnModificarPrivado;
    JButton btnEliminarPrivado;
    JButton btnLimpiarPrivado;
    private JPanel panelbtnCreadores;
    private JPanel btnLicencia;
    private JPanel btmLibre;
    private JPanel btnPrivado;


    //busqueda
    JLabel etiquetaEstado;

    //table model
    DefaultTableModel dtmCreadores;
    DefaultTableModel dtmLicencias;
    DefaultTableModel dtmSoftwareLibre;
    DefaultTableModel dtmSoftwarePrivado;

    //menu
    JMenuItem itemOpciones;
    JMenuItem itemDesconectar;
    JMenuItem itemSalir;
    //OptionDialog optionDialog;

    //cuadro dialogo
    JDialog adminPasswordDialog;
    JButton btnValidate;
    JPasswordField adminPassword;

    public Vista() {
        super(TITULO_FRAME);
        initFrame();
    }

    public void initFrame() {
        this.setContentPane(panel1);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.pack();
        this.setSize(new Dimension(this.getWidth() + 200, this.getHeight()));
        this.setLocationRelativeTo(null);
        this.setVisible(true);
        //cuadro dialogo
       // optionDialog = new OptionDialog(this);
        setMenu();
        setAdminDialog();
        setEnumComboBox();
        setTableModels();
    }

    private void setMenu() {
        JMenuBar mbBar = new JMenuBar();
        JMenu menu = new JMenu("Archivo");
        itemOpciones = new JMenuItem("Opciones");
        itemOpciones.setActionCommand("Opciones");
        itemDesconectar = new JMenuItem("Desconectar");
        itemDesconectar.setActionCommand("Desconectar");
        itemSalir = new JMenuItem("Salir");
        itemSalir.setActionCommand("Salir");
        menu.add(itemOpciones);
        menu.add(itemDesconectar);
        menu.add(itemSalir);
        mbBar.add(menu);
        mbBar.add(Box.createHorizontalGlue());
        this.setJMenuBar(mbBar);
    }

    private void setAdminDialog() {
        btnValidate =  new JButton("Validar");
        btnValidate.setActionCommand("abrirOpciones");
        adminPassword= new JPasswordField();
        adminPassword.setPreferredSize(new Dimension(100,26));
        Object[] options = new Object[] {adminPassword,btnValidate};
        JOptionPane jop = new JOptionPane("Introduce la contraseña",
                JOptionPane.WARNING_MESSAGE,JOptionPane.YES_NO_OPTION,null,options);
        adminPasswordDialog = new JDialog(this,"Opciones",true);
        adminPasswordDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        adminPasswordDialog.setContentPane(jop);
        adminPasswordDialog.pack();
        adminPasswordDialog.setLocationRelativeTo(this);
    }

    private void setTableModels() {
        this.dtmCreadores = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Descripción", "País", "Fecha fundación"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        this.creadoresTabla.setModel(dtmCreadores);

        this.dtmLicencias = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Descripción", "Tipo licencia", "Fecha creación"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        this.licenciasTabla.setModel(dtmLicencias);

        this.dtmSoftwareLibre = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Descripción", "Creador", "Licencia", "SO", "Tipo producto", "Fecha publicación"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        this.softwareLibreTabla.setModel(dtmSoftwareLibre);

        this.dtmSoftwarePrivado = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Descripción", "Creador", "Licencia", "Precio", "RAM", "Procesador", "Tipo producto", "SO", "Fecha publicación"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        this.softwarePrivadoTabla.setModel(dtmSoftwarePrivado);
    }

    private void setEnumComboBox() {
        for (TipoLicencia constant : TipoLicencia.values()) {
            comboTipoLicencia.addItem(constant.getValor());
        }
        comboTipoLicencia.setSelectedIndex(-1);

        for (SistemaOperativo constant : SistemaOperativo.values()) {
            comboSistemaOperativoLibre.addItem(constant.getValor());
            comboSistemaOperativoPrivado.addItem(constant.getValor());
        }
        comboSistemaOperativoLibre.setSelectedIndex(-1);
        comboSistemaOperativoPrivado.setSelectedIndex(-1);

        for (TipoProducto constant : TipoProducto.values()) {
            comboTipoProductoLibre.addItem(constant.getValor());
            comboTipoProductoPrivado.addItem(constant.getValor());
        }
        comboTipoProductoLibre.setSelectedIndex(-1);
        comboTipoProductoPrivado.setSelectedIndex(-1);

        for (TipoRam constant : TipoRam.values()) {
            comboRamPrivado.addItem(constant.getValor());
        }
        comboRamPrivado.setSelectedIndex(-1);

        for (TipoProcesador constant : TipoProcesador.values()) {
            comboProcesadorPrivado.addItem(constant.getValor());
        }
        comboProcesadorPrivado.setSelectedIndex(-1);
    }

}
