package gui;

import base.enums.*;
import com.github.lgooddatepicker.components.DatePicker;
import util.Util;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;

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
    JTable creadoresTabla;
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
    JTable licenciasTabla;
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
    JTable softwareLibreTabla;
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
    JTable softwarePrivadoTabla;
    JButton btnAnadirPrivado;
    JButton btnModificarPrivado;
    JButton btnEliminarPrivado;
    JButton btnLimpiarPrivado;
    private JPanel panelbtnCreadores;
    private JPanel btnLicencia;
    private JPanel btmLibre;
    private JPanel btnPrivado;
    private JScrollPane jsLicencias;
    private JScrollPane jsLibre;
    private JScrollPane jsPrivado;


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
    JMenuItem itemBuscar;
    JMenuItem itemSobre;
    JMenuItem itemSalir;

    OptionDialog optionDialog;
    SearchDialog searchDialog;

    //cuadro dialogo
    JDialog adminPasswordDialog;
    JButton btnValidate;
    JPasswordField adminPassword;

    public Vista() {
        super(TITULO_FRAME);
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        initFrame();
    }
    public void initFrame() {
        URL iconUrl = getClass().getResource("/img/logo.png");
        if (iconUrl != null) {
            this.setIconImage(new ImageIcon(iconUrl).getImage());
        }

        this.setMinimumSize(new Dimension(500, 400));
        panel1.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        this.setContentPane(panel1);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        jsLicencias.setPreferredSize(new Dimension(0, 80));
        jsLibre.setPreferredSize(new Dimension(0, 80));
        jsPrivado.setPreferredSize(new Dimension(0, 80));
        txtDescripcionLicencia.setRows(4);
        txtDescripcionLicencia.setLineWrap(true);
        txtDescripcionLicencia.setWrapStyleWord(true);
        txtDescripcionLibre.setRows(4);
        txtDescripcionLibre.setLineWrap(true);
        txtDescripcionLibre.setWrapStyleWord(true);
        txtDescripcionPrivado.setRows(4);
        txtDescripcionPrivado.setLineWrap(true);
        txtDescripcionPrivado.setWrapStyleWord(true);
        optionDialog = new OptionDialog(this);
        searchDialog = new SearchDialog(this);
        setMenu();
        setAdminDialog();
        setEnumComboBox();
        setTableModels();
        aplicarEstilos();

        JButton[] botonesNormales = {
                btnValidate,
                btnAnadirCreador, btnAnadirLicencia, btnAnadirLibre, btnAnadirPrivado,
                btnModificarCreador, btnModificarLicencia, btnModificarLibre, btnModificarPrivado,
                btnLimpiarCreador, btnLimpiarLicencias, btnLimpiarLibre, btnLimpiarPrivado
        };
        for (JButton b : botonesNormales) {
            if (b != null) {
                personalizarBoton(b);
            }
        }

        JButton[] botonesEliminar = {
                btnEliminarCreador, btnEliminarLicencia, btnEliminarLibre, btnEliminarPrivado
        };
        Color rojoEliminar = new Color(169, 68, 66);
        for (JButton b : botonesEliminar) {
            if (b != null) {
                personalizarBoton(b);
                b.setBackground(rojoEliminar);
            }
        }
        this.pack();
        this.setSize(new Dimension(this.getWidth() + 200, this.getHeight()));
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void createUIComponents() {
        fechaCreacionLicencia =new DatePicker();
        fechaCreacionLicencia.getComponentToggleCalendarButton()
                .setIcon(new ImageIcon(getClass().getResource("/img/calendario.png")));
        fechaCreacionLicencia.getComponentToggleCalendarButton()
                .setText("");
        fechaFundacionCreador =new DatePicker();
        fechaFundacionCreador.getComponentToggleCalendarButton()
                .setIcon(new ImageIcon(getClass().getResource("/img/calendario.png")));
        fechaFundacionCreador.getComponentToggleCalendarButton()
                .setText("");
        fechaPublicacionLibre =new DatePicker();
        fechaPublicacionLibre.getComponentToggleCalendarButton()
                .setIcon(new ImageIcon(getClass().getResource("/img/calendario.png")));
        fechaPublicacionLibre.getComponentToggleCalendarButton()
                .setText("");
        fechaPublicacionPrivado =new DatePicker();
        fechaPublicacionPrivado.getComponentToggleCalendarButton()
                .setIcon(new ImageIcon(getClass().getResource("/img/calendario.png")));
        fechaPublicacionPrivado.getComponentToggleCalendarButton()
                .setText("");

    }

    private void setMenu() {
        JMenuBar mbBar = new JMenuBar();
        JMenu menu = new JMenu("Archivo");
        itemOpciones = new JMenuItem("Opciones");
        itemOpciones.setActionCommand("Opciones");
        itemDesconectar = new JMenuItem("Desconectar");
        itemDesconectar.setActionCommand("Desconectar");
        itemBuscar = new JMenuItem("Buscar");
        itemBuscar.setActionCommand("abrirBusqueda");
        itemSobre = new JMenuItem("Sobre");
        itemSobre.setActionCommand("Sobre");
        itemSalir = new JMenuItem("Salir");
        itemSalir.setActionCommand("Salir");
        menu.add(itemOpciones);
        menu.add(itemDesconectar);
        menu.add(itemBuscar);
        menu.add(itemSobre);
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
    private void personalizarBoton(JButton boton) {
      util.Util.estilizarBotonAzul(boton);
    }
    private void aplicarEstilos() {
        Color azul = new Color(55, 85, 115);
        Color blanco = Color.WHITE;

        JMenuBar menuBar = getJMenuBar();
        if (menuBar != null) {
            menuBar.setBorder(BorderFactory.createEmptyBorder());
            menuBar.setBorderPainted(false);
        }

        estilizarPestanas(tabbedPanel1);
        estilizarTablas(azul, blanco);

    }

    private void estilizarPestanas(JTabbedPane tabs) {
        if (tabs == null) {
            return;
        }

        for (int i = 0; i < tabs.getTabCount(); i++) {
            String titulo = tabs.getTitleAt(i);
            JLabel lbl = new JLabel(titulo, SwingConstants.CENTER) {};
            lbl.setOpaque(false);
            lbl.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
            tabs.setTabComponentAt(i, lbl);
        }

        tabs.addChangeListener(e -> tabs.repaint());
        tabs.repaint();
    }
    private void estilizarTablas(Color azul, Color blanco) {
        JTable[] tablas = {
                creadoresTabla, licenciasTabla, softwareLibreTabla, softwarePrivadoTabla
        };

        for (JTable tabla : tablas) {
            if (tabla == null) {
                continue;
            }
            JTableHeader header = tabla.getTableHeader();
            if (header == null) {
                continue;
            }
            header.setReorderingAllowed(false);
            header.setPreferredSize(new Dimension(header.getPreferredSize().width, 30));

            header.setDefaultRenderer((table, value, isSelected, hasFocus, row, column) -> {
                JLabel lbl = new JLabel(value != null ? value.toString() : "", SwingConstants.CENTER) {
                    @Override
                    protected void paintComponent(Graphics g) {
                        g.setColor(azul);
                        g.fillRect(0, 0, getWidth(), getHeight());
                        super.paintComponent(g);
                    }
                };
                lbl.setOpaque(false);
                lbl.setForeground(blanco);
                lbl.setFont(table.getTableHeader().getFont().deriveFont(Font.BOLD));
                lbl.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 1, azul.darker()),
                        BorderFactory.createEmptyBorder(4, 6, 4, 6)
                ));
                return lbl;
            });

            header.repaint();
        }
    }


}
