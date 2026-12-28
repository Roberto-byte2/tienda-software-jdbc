package gui;

import base.enums.*;
import com.github.lgooddatepicker.components.DatePicker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.net.URL;

/**
 * Ventana principal de la interfaz Swing de {@code PracticaUD2RobertoTorroba}.
 *
 * <p>Organiza la gestión del catálogo en pestañas (creadores, licencias,
 * software libre y software privativo), expone los controles y modelos de tabla
 * a {@link Controlador}, integra selectores {@link DatePicker} de
 * {@code LGoodDatePicker} y coordina los diálogos {@link OptionDialog} y
 * {@link SearchDialog}.</p>
 */
public class Vista extends JFrame {
    /** Panel raíz vinculado al formulario Swing. */
    private JPanel panel1;
    /** Contenedor de pestañas para las entidades del catálogo. */
    private JTabbedPane tabbedPanel1;
    /** Título base de la ventana principal. */
    private static final String TITULO_FRAME = "Tienda de Software";

    // Creador
    /** Panel de la pestaña de creadores. */
    private JPanel JpanelCreadores;
    /** Campo para el nombre del creador. */
    JTextField txtNombreCreador;
    /** Campo para la descripción del creador. */
    JTextArea txtDescripcionCreador;
    /** Campo para el país de origen del creador. */
    JTextField txtPaisCreador;
    /** Selector de fecha de fundación del creador. */
    DatePicker fechaFundacionCreador;
    /** Tabla de registros de creadores. */
    JTable creadoresTabla;
    /** Botón para añadir un creador. */
    JButton btnAnadirCreador;
    /** Botón para modificar el creador seleccionado. */
    JButton btnModificarCreador;
    /** Botón para eliminar el creador seleccionado. */
    JButton btnEliminarCreador;
    /** Botón para limpiar los campos del formulario de creadores. */
    JButton btnLimpiarCreador;

    // Licencia
    /** Panel de la pestaña de licencias. */
    private JPanel JpanelLicencias;
    /** Campo para el nombre de la licencia. */
    JTextField txtNombreLicencia;
    /** Área de texto para la descripción de la licencia. */
    JTextArea txtDescripcionLicencia;
    /** Desplegable de tipos de licencia poblado desde {@link TipoLicencia}. */
    JComboBox comboTipoLicencia;
    /** Selector de fecha de creación de la licencia. */
    DatePicker fechaCreacionLicencia;
    /** Tabla de registros de licencias. */
    JTable licenciasTabla;
    /** Botón para añadir una licencia. */
    JButton btnAnadirLicencia;
    /** Botón para modificar la licencia seleccionada. */
    JButton btnModificarLicencia;
    /** Botón para eliminar la licencia seleccionada. */
    JButton btnEliminarLicencia;
    /** Botón para limpiar los campos del formulario de licencias. */
    JButton btnLimpiarLicencias;

    // Libre
    /** Panel de la pestaña de software libre. */
    private JPanel JpanelLibre;
    /** Campo para el nombre del programa libre. */
    JTextField txtNombreLibre;
    /** Área de texto para la descripción del programa libre. */
    JTextArea txtDescripcionLibre;
    /** Desplegable de creadores disponibles para software libre. */
    JComboBox comboCreadorLibre;
    /** Desplegable de licencias disponibles para software libre. */
    JComboBox comboLicenciaLibre;
    /** Desplegable de sistemas operativos para software libre. */
    JComboBox comboSistemaOperativoLibre;
    /** Desplegable de categorías para software libre. */
    JComboBox comboTipoProductoLibre;
    /** Selector de fecha de publicación del software libre. */
    DatePicker fechaPublicacionLibre;
    /** Tabla de registros de software libre. */
    JTable softwareLibreTabla;
    /** Botón para añadir un registro de software libre. */
    JButton btnAnadirLibre;
    /** Botón para modificar el registro de software libre seleccionado. */
    JButton btnModificarLibre;
    /** Botón para eliminar el registro de software libre seleccionado. */
    JButton btnEliminarLibre;
    /** Botón para limpiar los campos de software libre. */
    JButton btnLimpiarLibre;

    // Privado
    /** Panel de la pestaña de software privativo. */
    private JPanel JpanelPrivado;
    /** Campo para el nombre del programa privativo. */
    JTextField txtNombrePrivado;
    /** Área de texto para la descripción del programa privativo. */
    JTextArea txtDescripcionPrivado;
    /** Desplegable de creadores disponibles para software privativo. */
    JComboBox comboCreadorPrivado;
    /** Desplegable de licencias disponibles para software privativo. */
    JComboBox comboLicenciaPrivado;
    /** Campo para el precio del software privativo. */
    JTextField txtPrecioPrivado;
    /** Desplegable de requisitos de RAM para software privativo. */
    JComboBox comboRamPrivado;
    /** Desplegable de procesadores para software privativo. */
    JComboBox comboProcesadorPrivado;
    /** Desplegable de categorías para software privativo. */
    JComboBox comboTipoProductoPrivado;
    /** Desplegable de sistemas operativos para software privativo. */
    JComboBox comboSistemaOperativoPrivado;
    /** Selector de fecha de publicación del software privativo. */
    DatePicker fechaPublicacionPrivado;
    /** Tabla de registros de software privativo. */
    JTable softwarePrivadoTabla;
    /** Botón para añadir un registro de software privativo. */
    JButton btnAnadirPrivado;
    /** Botón para modificar el registro de software privativo seleccionado. */
    JButton btnModificarPrivado;
    /** Botón para eliminar el registro de software privativo seleccionado. */
    JButton btnEliminarPrivado;
    /** Botón para limpiar los campos de software privativo. */
    JButton btnLimpiarPrivado;
    /** Contenedor de botones de creadores. */
    private JPanel panelbtnCreadores;
    /** Contenedor de botones de licencias. */
    private JPanel btnLicencia;
    /** Contenedor de botones de software libre. */
    private JPanel btmLibre;
    /** Contenedor de botones de software privativo. */
    private JPanel btnPrivado;
    /** ScrollPane de la tabla de licencias. */
    private JScrollPane jsLicencias;
    /** ScrollPane de la tabla de software libre. */
    private JScrollPane jsLibre;
    /** ScrollPane de la tabla de software privativo. */
    private JScrollPane jsPrivado;
    private JLabel lblEstadoConexion;
    private JLabel lblEstadoConexion1;
    private JLabel lblEstadoConexion2;
    private JLabel lblEstadoConexion3;
    private JLabel lblFecha;
    private JScrollPane jsCreador;

    // búsqueda
    /** Etiqueta de estado de conexión o mensajes de la barra inferior. */
    JLabel etiquetaEstado;

    // table model
    /** Modelo de tabla no editable para creadores. */
    DefaultTableModel dtmCreadores;
    /** Modelo de tabla no editable para licencias. */
    DefaultTableModel dtmLicencias;
    /** Modelo de tabla no editable para software libre. */
    DefaultTableModel dtmSoftwareLibre;
    /** Modelo de tabla no editable para software privativo. */
    DefaultTableModel dtmSoftwarePrivado;

    // menú
    /** Opción de menú para abrir la configuración de conexión. */
    JMenuItem itemOpciones;
    /** Opción de menú para cerrar la sesión actual de base de datos. */
    JMenuItem itemDesconectar;
    /** Opción de menú para abrir el diálogo de búsqueda. */
    JMenuItem itemBuscar;
    /** Opción de menú para mostrar el diálogo «Acerca de». */
    JMenuItem itemSobre;
    /** Opción de menú para salir de la aplicación. */
    JMenuItem itemSalir;

    /** Diálogo modal de configuración de base de datos. */
    OptionDialog optionDialog;
    /** Diálogo modal de búsqueda avanzada. */
    SearchDialog searchDialog;

    // cuadro de diálogo
    /** Diálogo modal previo a la apertura de opciones para validar contraseña. */
    JDialog adminPasswordDialog;
    /** Botón que confirma la contraseña de administración. */
    JButton btnValidate;
    /** Campo de contraseña para desbloquear opciones. */
    JPasswordField adminPassword;

    /**
     * Construye la ventana principal e inicializa su estructura Swing.
     */
    public Vista() {
        super(TITULO_FRAME);
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        initFrame();
    }

    /**
     * Configura el contenedor principal, áreas de texto, diálogos, menú,
     * modelos de tabla, combos de enumeraciones, estilos visuales y visibilidad.
     */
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

    /**
     * Instancia y personaliza los componentes {@link DatePicker} creados desde
     * el diseñador de formularios de IntelliJ IDEA.
     */
    private void createUIComponents() {
        fechaCreacionLicencia = new DatePicker();
        fechaCreacionLicencia.getComponentToggleCalendarButton()
                .setIcon(new ImageIcon(getClass().getResource("/img/calendario.png")));
        fechaCreacionLicencia.getComponentToggleCalendarButton()
                .setText("");
        fechaFundacionCreador = new DatePicker();
        fechaFundacionCreador.getComponentToggleCalendarButton()
                .setIcon(new ImageIcon(getClass().getResource("/img/calendario.png")));
        fechaFundacionCreador.getComponentToggleCalendarButton()
                .setText("");
        fechaPublicacionLibre = new DatePicker();
        fechaPublicacionLibre.getComponentToggleCalendarButton()
                .setIcon(new ImageIcon(getClass().getResource("/img/calendario.png")));
        fechaPublicacionLibre.getComponentToggleCalendarButton()
                .setText("");
        fechaPublicacionPrivado = new DatePicker();
        fechaPublicacionPrivado.getComponentToggleCalendarButton()
                .setIcon(new ImageIcon(getClass().getResource("/img/calendario.png")));
        fechaPublicacionPrivado.getComponentToggleCalendarButton()
                .setText("");
    }

    /**
     * Construye la barra de menú principal y asigna los comandos de acción
     * consumidos por {@link Controlador}.
     */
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

    /**
     * Inicializa el diálogo modal de validación de contraseña previo a la
     * apertura de las opciones de administración.
     */
    private void setAdminDialog() {
        btnValidate = new JButton("Validar");
        btnValidate.setActionCommand("abrirOpciones");
        adminPassword = new JPasswordField();
        adminPassword.setPreferredSize(new Dimension(100, 26));
        Object[] options = new Object[]{adminPassword, btnValidate};
        JOptionPane jop = new JOptionPane("Introduce la contraseña",
                JOptionPane.WARNING_MESSAGE, JOptionPane.YES_NO_OPTION, null, options);
        adminPasswordDialog = new JDialog(this, "Opciones", true);
        adminPasswordDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        adminPasswordDialog.setContentPane(jop);
        adminPasswordDialog.pack();
        adminPasswordDialog.setLocationRelativeTo(this);
    }

    /**
     * Configura los {@link DefaultTableModel} para cada pestaña del catálogo.
     */
    private void setTableModels(){
        this.dtmCreadores = new DefaultTableModel();
        this.creadoresTabla.setModel(dtmCreadores);
        this.dtmLicencias = new DefaultTableModel();
        this.licenciasTabla.setModel(dtmLicencias);
        this.dtmSoftwareLibre = new DefaultTableModel();
        this.softwareLibreTabla.setModel(dtmSoftwareLibre);
        this.dtmSoftwarePrivado = new DefaultTableModel();
        this.softwarePrivadoTabla.setModel(dtmSoftwarePrivado);
    }

    /**
     * Rellena los desplegables de los formularios con los valores de las
     * enumeraciones de {@code base.enums} y deja la selección vacía.
     */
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

    /**
     * Aplica el estilo azul corporativo a un botón delegando en
     * {@link util.Util#estilizarBotonAzul(JButton)}.
     *
     * @param boton botón a estilizar
     */
    private void personalizarBoton(JButton boton) {
        util.Util.estilizarBotonAzul(boton);
    }

    /**
     * Aplica la estética general de barra de menú, pestañas y cabeceras de
     * tabla.
     */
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

    /**
     * Sustituye las cabeceras de las pestañas por etiquetas centradas con
     * padding y fuerza el repintado al cambiar de pestaña.
     *
     * @param tabs componente de pestañas a estilizar; si es {@code null}, no
     *             hace nada
     */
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
        tabs.repaint();
    }

    /**
     * Configura las cabeceras de las tablas del catálogo con fondo azul, texto
     * blanco en negrita y reordenación deshabilitada.
     *
     * @param azul   color de fondo de las cabeceras
     * @param blanco color de texto de las cabeceras
     */
    private void estilizarTablas(Color azul, Color blanco) {
        JTable[] tablas = {
                creadoresTabla, licenciasTabla, softwareLibreTabla, softwarePrivadoTabla, searchDialog.table1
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
    /**
     * Sale un indicadador si el usuario esta conectado a la base de datos o no
     * @param conectado
     * @param mensaje
     */
    public void actualizarEstadoConexion(boolean conectado, String mensaje) {
        if (lblEstadoConexion == null || lblEstadoConexion1 == null || lblEstadoConexion2 == null
                || lblEstadoConexion3 == null ) {
            return;
        }
        lblEstadoConexion.setText(conectado ? "● " + mensaje : "○ " + mensaje);
        lblEstadoConexion.setForeground(conectado ? new Color(34, 139, 34) : new Color(178, 34, 34));
        lblEstadoConexion1.setText(conectado ? "● " + mensaje : "○ " + mensaje);
        lblEstadoConexion1.setForeground(conectado ? new Color(34, 139, 34) : new Color(178, 34, 34));
        lblEstadoConexion2.setText(conectado ? "● " + mensaje : "○ " + mensaje);
        lblEstadoConexion2.setForeground(conectado ? new Color(34, 139, 34) : new Color(178, 34, 34));
        lblEstadoConexion3.setText(conectado ? "● " + mensaje : "○ " + mensaje);
        lblEstadoConexion3.setForeground(conectado ? new Color(34, 139, 34) : new Color(178, 34, 34));
    }
}