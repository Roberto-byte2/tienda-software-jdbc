package gui;

import util.Util;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Vector;


/**
 * Controlador principal del patrón MVC en {@code PracticaUD2RobertoTorroba}.
 *
 * <p>Coordina las interacciones entre {@link Vista} (incluidos {@link OptionDialog}
 * y {@link SearchDialog}) y {@link Modelo}: conecta a la base de datos, carga
 * las opciones de configuración, registra oyentes de eventos, sincroniza la
 * selección de tablas con los formularios y ejecuta las operaciones CRUD.</p>
 */

public class Controlador implements ActionListener, ListSelectionListener, WindowListener {
    /** Modelo de acceso a datos y configuración de la aplicación. */
    private final Modelo modelo;
    /** Ventana principal de la interfaz Swing. */
    private final Vista vista;
    /**
     * Bandera para evitar que una recarga de tablas limpie los formularios
     * cuando la selección queda vacía temporalmente.
     */
    boolean refrescar;

    /**
     * Construye el controlador, abre la conexión JDBC, carga la configuración,
     * registra los listeners y rellena las tablas y formularios iniciales.
     *
     * @param modelo instancia del modelo de datos
     * @param vista  instancia de la ventana principal
     */
    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
        modelo.conectar();
        conexion(modelo,vista);
        cargarOpciones();
        registrarListeners();
        refrescarTodo();
        iniciar();
    }

    private void conexion(Modelo modelo, Vista vista) {
        if (modelo.estaConectado()) {
            vista.actualizarEstadoConexion(true, "Conectado");
        } else {
            vista.actualizarEstadoConexion(false, "Sin Conexión");
        }
    }
    /**
     * Registra los oyentes de ventana, menú, diálogos y botones CRUD sobre los
     * componentes expuestos por {@link Vista}.
     */
    private void registrarListeners() {
        vista.addWindowListener(this);
        vista.itemOpciones.addActionListener(this);
        vista.itemDesconectar.addActionListener(this);
        vista.itemSobre.addActionListener(this);
        vista.itemSalir.addActionListener(this);
        vista.btnValidate.addActionListener(this);
        vista.optionDialog.btnOpcionesGuardar.addActionListener(this);

        vista.btnAnadirCreador.addActionListener(this);
        vista.btnModificarCreador.addActionListener(this);
        vista.btnLimpiarCreador.addActionListener(this);
        vista.btnEliminarCreador.addActionListener(this);

        vista.btnAnadirLicencia.addActionListener(this);
        vista.btnModificarLicencia.addActionListener(this);
        vista.btnLimpiarLicencias.addActionListener(this);
        vista.btnEliminarLicencia.addActionListener(this);

        vista.btnAnadirLibre.addActionListener(this);
        vista.btnModificarLibre.addActionListener(this);
        vista.btnLimpiarLibre.addActionListener(this);
        vista.btnEliminarLibre.addActionListener(this);

        vista.btnAnadirPrivado.addActionListener(this);
        vista.btnModificarPrivado.addActionListener(this);
        vista.btnLimpiarPrivado.addActionListener(this);
        vista.btnEliminarPrivado.addActionListener(this);

        vista.itemBuscar.addActionListener(this);
        vista.searchDialog.btnBuscar.setActionCommand("Buscar");
        vista.searchDialog.btnBuscar.addActionListener(this);
        vista.searchDialog.getRootPane().setDefaultButton(vista.searchDialog.btnBuscar);
        vista.searchDialog.btnBuscarCreador.addActionListener(this);
        vista.searchDialog.btnBuscarLicencia.addActionListener(this);
        vista.searchDialog.btnBuscarLibre.addActionListener(this);
        vista.searchDialog.btnBuscarPrivado.addActionListener(this);

    }

    /**
     * Inicializa la configuración de selección de filas en las cuatro tablas del
     * catálogo.
     */
    void iniciar() {
        configurarSeleccionCreadores();
        configurarSeleccionLicencias();
        configurarSeleccionLibre();
        configurarSeleccionPrivado();
    }

    /**
     * Despacha las acciones disparadas por menús, diálogos y botones CRUD de
     * {@link Vista} hacia los métodos correspondientes del controlador o del
     * modelo.
     *
     * @param e evento de acción recibido con su {@code actionCommand}
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Opciones":
                vista.adminPasswordDialog.setVisible(true);
                conexion(modelo,vista);
                break;

            case "abrirBusqueda":
                abrirBusqueda();
                break;

            case "Buscar":
                ejecutarBusqueda();
                break;

            case "Desconectar":
                modelo.desconectar();
                conexion(modelo,vista);
                break;

            case "Salir":
                salir();
                break;

            case "abrirOpciones":
                abrirOpciones();
                break;

            case "Sobre":
                Util.mostrarAcercaDe(vista);
                break;

            case "guardarOpciones":
                guardarOpciones();
                break;

            case "limpiarCreador":
                limpiarCamposCreador();
                break;

            case "limpiarLicencia":
                limpiarCamposLicencias();
                break;

            case "limpiarLibre":
                limpiarCamposLibre();
                break;

            case "limpiarPrivado":
                limpiarCamposPrivado();
                break;

            case "refrescar":
                refrescarTodo();
              //  conexion(modelo,vista);

                break;

            case "anadirCreador":
                anadirCreador();
                break;

            case "anadirLicencia":
                anadirLicencia();
                break;

            case "anadirLibre":
                anadirLibre();
                break;
            case "anadirPrivado":
                anadirPrivado();
                break;

            case "eliminarCreador":
                eliminarCreador();
                break;

            case "eliminarLicencia":
                eliminarLicencia();
                break;

            case "eliminarLibre":
                eliminarLibre();
                break;

            case "eliminarPrivado":
                eliminarPrivado();
                break;

            case "modificarCreador":
                modificarCreador();
                break;

            case "modificarLicencia":
                modificarLicencia();
                break;

            case "modificarLibre":
                modificarLibre();
                break;

            case "modificarPrivado":
                modificarPrivado();
                break;

            case "buscarCreador":
            case "buscarLicencia":
                cambioBuscar(false);
                break;

            case "buscarLibre":
            case "buscarPrivado":
                cambioBuscar(true);
                break;

            default:
                break;
        }

    }

    // ***** CREADORES *****


    /**
     * Valida los campos, comprueba duplicados e inserta un nuevo creador en
     * {@link Modelo}, refrescando la tabla y limpiando el formulario.
     */
    private void anadirCreador() {
        if (comprobarCreadoresVacio()) {
            Util.showErrorAlert("Rellena todos los campos");
        } else if (modelo.creadorYaExiste(vista.txtNombreCreador.getText().trim())) {
            Util.showErrorAlert("Ese creador ya existe\nIntroduce otro");
            vista.creadoresTabla.clearSelection();
        } else {
            modelo.insertarCreador(
                    vista.txtNombreCreador.getText().trim(),
                    vista.txtDescripcionCreador.getText().trim(),
                    vista.txtPaisCreador.getText().trim(),
                    vista.fechaFundacionCreador.getDate()
            );
        }
        refrescarCreadores();
        limpiarCamposCreador();
    }


    /**
     * Valida la selección y los campos del formulario de creadores, actualiza el
     * registro en {@link Modelo} y refresca la pestaña.
     */
    private void modificarCreador() {
        int row = vista.creadoresTabla.getSelectedRow();
        if (row == -1) {
            Util.showErrorAlert("Selecciona un creador de la tabla");
            return;
        }
        if (comprobarCreadoresVacio()) {
            Util.showErrorAlert("Rellena todos los campos");
            return;
        }
        int id = Integer.parseInt(String.valueOf(vista.creadoresTabla.getValueAt(row, 0)));
        modelo.modificarCreador(
                vista.txtNombreCreador.getText().trim(),
                vista.txtDescripcionCreador.getText().trim(),
                vista.txtPaisCreador.getText().trim(),
                vista.fechaFundacionCreador.getDate(),
                id
        );
        refrescarCreadores();
        limpiarCamposCreador();
    }


    /**
     * Elimina el creador seleccionado en {@code creadoresTabla}, limpia los
     * campos y recarga el catálogo de creadores.
     */
    private void eliminarCreador() {
        int row = vista.creadoresTabla.getSelectedRow();
        if (row != -1) {
            int id = Integer.parseInt(String.valueOf(vista.creadoresTabla.getValueAt(row, 0)));
            modelo.borrarCreador(id);
            limpiarCamposCreador();
            refrescarCreadores();
        } else {
            Util.showErrorAlert("Tienes que seleccionar una fila para poder eliminar");
        }
    }


    /**
     * Configura la selección simple de {@code creadoresTabla} y vuelca la fila
     * elegida en los campos del formulario de creadores.
     */
    private void configurarSeleccionCreadores() {
        vista.creadoresTabla.setRowSelectionAllowed(true);
        vista.creadoresTabla.setCellSelectionEnabled(false);
        ListSelectionModel model = vista.creadoresTabla.getSelectionModel();
        model.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        model.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            if (model.isSelectionEmpty()) {
                if (!refrescar) {
                    limpiarCamposCreador();
                }
                return;
            }
            int row = vista.creadoresTabla.getSelectedRow();
            if (row == -1) {
                return;
            }
            vista.txtNombreCreador.setText(String.valueOf(vista.creadoresTabla.getValueAt(row, 1)));
            vista.txtDescripcionCreador.setText(String.valueOf(vista.creadoresTabla.getValueAt(row, 2)));
            vista.txtPaisCreador.setText(String.valueOf(vista.creadoresTabla.getValueAt(row, 3)));
            vista.fechaFundacionCreador.setDate((Date.valueOf(String.valueOf(vista.creadoresTabla.getValueAt(row, 4)))).toLocalDate());
        });
    }

    /**
     * Restablece los campos de texto y la fecha del formulario de creadores.
     */
    private void limpiarCamposCreador() {
        vista.txtNombreCreador.setText("");
        vista.txtDescripcionCreador.setText("");
        vista.txtPaisCreador.setText("");
        vista.fechaFundacionCreador.clear();
    }

    /**
     * Recarga {@code creadoresTabla} desde {@link Modelo} y actualiza los
     * desplegables de creadores en los formularios de software.
     */
    private void refrescarCreadores() {
        refrescar = true;
        try (ResultSet rs = modelo.consultarCreadores()) {
            vista.creadoresTabla.setModel(construirModeloTabla(rs));
            cargarCombosCreadores();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            refrescar = false;
        }
    }

    /**
     * Comprueba si falta algún dato obligatorio en el formulario de creadores.
     *
     * @return {@code true} si algún campo de texto está vacío o la fecha es
     *         {@code null}
     */
    private boolean comprobarCreadoresVacio() {
        return vista.txtNombreCreador.getText().trim().isEmpty()
                || vista.txtDescripcionCreador.getText().trim().isEmpty()
                || vista.txtPaisCreador.getText().trim().isEmpty()
                || vista.fechaFundacionCreador.getDate() == null;
    }

    // ***** LICENCIAS *****

    /**
     * Valida los campos, comprueba duplicados e inserta una nueva licencia en
     * {@link Modelo}, refrescando la tabla y limpiando el formulario.
     */
    private void anadirLicencia() {
        if (comprobarLicenciasVacio()) {
            Util.showErrorAlert("Rellena todos los campos");
        } else if (modelo.existeNombreLicencia(vista.txtNombreLicencia.getText().trim())) {
            Util.showErrorAlert("Esa licencia ya existe\nIntroduce otra licencia");
            vista.licenciasTabla.clearSelection();
        } else {
            modelo.insertarLicencia(
                    vista.txtNombreLicencia.getText().trim(),
                    vista.txtDescripcionLicencia.getText().trim(),
                    String.valueOf(vista.comboTipoLicencia.getSelectedItem()),
                    vista.fechaCreacionLicencia.getDate()
            );
        }
        refrescarLicencias();
        limpiarCamposLicencias();
    }


    /**
     * Valida la selección y los campos del formulario de licencias, actualiza el
     * registro en {@link Modelo} y refresca la pestaña.
     */
    private void modificarLicencia() {
        int row = vista.licenciasTabla.getSelectedRow();
        if (row == -1) {
            Util.showErrorAlert("Selecciona una licencia de la tabla");
            return;
        }
        if (comprobarLicenciasVacio()) {
            Util.showErrorAlert("Rellena todos los campos");
            return;
        }
        int id = Integer.parseInt(String.valueOf(vista.licenciasTabla.getValueAt(row, 0)));
        modelo.modificarLicencia(
                vista.txtNombreLicencia.getText().trim(),
                vista.txtDescripcionLicencia.getText().trim(),
                String.valueOf(vista.comboTipoLicencia.getSelectedItem()),
                vista.fechaCreacionLicencia.getDate(),
                id
        );
        refrescarLicencias();
        limpiarCamposLicencias();
    }

    /**
     * Elimina la licencia seleccionada en {@code licenciasTabla}, limpia los
     * campos y recarga el catálogo de licencias.
     */
    private void eliminarLicencia() {
        int row = vista.licenciasTabla.getSelectedRow();
        if (row != -1) {
            int id = Integer.parseInt(String.valueOf(vista.licenciasTabla.getValueAt(row, 0)));
            modelo.borrarLicencia(id);
            limpiarCamposLicencias();
            refrescarLicencias();
        } else {
            Util.showErrorAlert("Tienes que seleccionar una fila para poder eliminar");
        }
    }

    /**
     * Configura la selección simple de {@code licenciasTabla} y sincroniza los
     * controles del formulario de licencias con la fila seleccionada.
     */
    private void configurarSeleccionLicencias() {
        vista.licenciasTabla.setRowSelectionAllowed(true);
        vista.licenciasTabla.setCellSelectionEnabled(false);
        ListSelectionModel model = vista.licenciasTabla.getSelectionModel();
        model.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        model.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            if (model.isSelectionEmpty()) {
                if (!refrescar) {
                    limpiarCamposLicencias();
                }
                return;
            }
            int row = vista.licenciasTabla.getSelectedRow();
            if (row == -1) {
                return;
            }
            vista.txtNombreLicencia.setText(String.valueOf(vista.licenciasTabla.getValueAt(row, 1)));
            vista.txtDescripcionLicencia.setText(String.valueOf(vista.licenciasTabla.getValueAt(row, 2)));
            vista.comboTipoLicencia.setSelectedItem(String.valueOf(vista.licenciasTabla.getValueAt(row, 3)));
            vista.fechaCreacionLicencia.setDate((Date.valueOf(String.valueOf(vista.licenciasTabla.getValueAt(row, 4)))).toLocalDate());
        });
    }


    /**
     * Restablece los campos, desplegable y fecha del formulario de licencias.
     */
    private void limpiarCamposLicencias() {
        vista.txtNombreLicencia.setText("");
        vista.txtDescripcionLicencia.setText("");
        vista.comboTipoLicencia.setSelectedIndex(-1);
        vista.fechaCreacionLicencia.clear();
    }

    /**
     * Recarga {@code licenciasTabla} desde {@link Modelo} y actualiza los
     * desplegables de licencias en los formularios de software.
     */
    private void refrescarLicencias() {
        refrescar = true;
        try (ResultSet rs = modelo.consultarLicencias()) {
            vista.licenciasTabla.setModel(construirModeloTabla(rs));
            cargarCombosLicencias();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            refrescar = false;
        }
    }

    /**
     * Comprueba si falta algún dato obligatorio en el formulario de licencias.
     *
     * @return {@code true} si falta texto, tipo de licencia o fecha
     */
    private boolean comprobarLicenciasVacio() {
        return vista.txtNombreLicencia.getText().trim().isEmpty()
                || vista.txtDescripcionLicencia.getText().trim().isEmpty()
                || vista.comboTipoLicencia.getSelectedIndex() == -1
                || vista.fechaCreacionLicencia.getDate() == null;
    }

    // ***** SOFTWARE LIBRE *****

    /**
     * Valida los campos, comprueba duplicados y registra un nuevo programa de
     * software libre en {@link Modelo}.
     */
    private void anadirLibre() {
        if (comprobarLibreVacio()) {
            Util.showErrorAlert("Rellena todos los campos");
        } else if (modelo.existeSoftwareLibre(vista.txtNombreLibre.getText().trim())) {
            Util.showErrorAlert("Ese software libre ya existe\nIntroduce otro");
            vista.softwareLibreTabla.clearSelection();
        } else {
            int idCreador = extraerIdCombo(vista.comboCreadorLibre.getSelectedItem());
            int idLicencia = extraerIdCombo(vista.comboLicenciaLibre.getSelectedItem());
            if (idCreador == -1 || idLicencia == -1) {
                Util.showErrorAlert("Selecciona un creador y una licencia válidos");
                return;
            }
            modelo.insertarSoftwareLibre(
                    vista.txtNombreLibre.getText().trim(),
                    vista.txtDescripcionLibre.getText().trim(),
                    idCreador,
                    idLicencia,
                    String.valueOf(vista.comboSistemaOperativoLibre.getSelectedItem()),
                    String.valueOf(vista.comboTipoProductoLibre.getSelectedItem()),
                    vista.fechaPublicacionLibre.getDate()
            );
            refrescarLibre();
            limpiarCamposLibre();
        }
    }


    /**
     * Valida la selección y los campos del formulario de software libre,
     * actualiza el registro en {@link Modelo} y refresca la pestaña.
     */
    private void modificarLibre() {
        int row = vista.softwareLibreTabla.getSelectedRow();
        if (row == -1) {
            Util.showErrorAlert("Selecciona un registro de software libre");
            return;
        }
        if (comprobarLibreVacio()) {
            Util.showErrorAlert("Rellena todos los campos");
            return;
        }
        int idCreador = extraerIdCombo(vista.comboCreadorLibre.getSelectedItem());
        int idLicencia = extraerIdCombo(vista.comboLicenciaLibre.getSelectedItem());
        if (idCreador == -1 || idLicencia == -1) {
            Util.showErrorAlert("Selecciona un creador y una licencia válidos");
            return;
        }
        int id = Integer.parseInt(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 0)));
        modelo.modificarSoftwareLibre(
                vista.txtNombreLibre.getText().trim(),
                vista.txtDescripcionLibre.getText().trim(),
                idCreador,
                idLicencia,
                String.valueOf(vista.comboSistemaOperativoLibre.getSelectedItem()),
                String.valueOf(vista.comboTipoProductoLibre.getSelectedItem()),
                vista.fechaPublicacionLibre.getDate(),
                id
        );
        refrescarLibre();
        limpiarCamposLibre();
    }


    /**
     * Elimina el registro seleccionado en {@code softwareLibreTabla} tras
     * obtener su identificador, limpia el formulario y refresca la tabla.
     */
    private void eliminarLibre() {
        int row = vista.softwareLibreTabla.getSelectedRow();
        if (row != -1) {
            int id = Integer.parseInt(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 0)));
            modelo.borrarSoftwareLibre(id);
            limpiarCamposLibre();
            refrescarLibre();
        } else {
            Util.showErrorAlert("Tienes que seleccionar una fila para poder eliminar");
        }
    }

    /**
     * Configura la selección simple de {@code softwareLibreTabla} y carga los
     * campos y desplegables correspondientes a la fila activa.
     */
    private void configurarSeleccionLibre() {
        vista.softwareLibreTabla.setRowSelectionAllowed(true);
        vista.softwareLibreTabla.setCellSelectionEnabled(false);
        ListSelectionModel model = vista.softwareLibreTabla.getSelectionModel();
        model.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        model.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            if (model.isSelectionEmpty()) {
                if (!refrescar) {
                    limpiarCamposLibre();
                }
                return;
            }
            int row = vista.softwareLibreTabla.getSelectedRow();
            if (row == -1) {
                return;
            }
            vista.txtNombreLibre.setText(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 1)));
            vista.txtDescripcionLibre.setText(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 2)));
            vista.comboCreadorLibre.setSelectedItem(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 3)));
            vista.comboLicenciaLibre.setSelectedItem(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 4)));
            vista.comboSistemaOperativoLibre.setSelectedItem(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 5)));
            vista.comboTipoProductoLibre.setSelectedItem(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 6)));
            vista.fechaPublicacionLibre.setDate((Date.valueOf(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 7)))).toLocalDate());
        });
    }

    /**
     * Restablece los campos, desplegables y fecha del formulario de software
     * libre.
     */
    private void limpiarCamposLibre() {
        vista.txtNombreLibre.setText("");
        vista.txtDescripcionLibre.setText("");
        vista.comboCreadorLibre.setSelectedIndex(-1);
        vista.comboLicenciaLibre.setSelectedIndex(-1);
        vista.comboSistemaOperativoLibre.setSelectedIndex(-1);
        vista.comboTipoProductoLibre.setSelectedIndex(-1);
        vista.fechaPublicacionLibre.clear();
    }

    /**
     * Recarga {@code softwareLibreTabla} desde la consulta actual del
     * {@link Modelo}.
     */
    private void refrescarLibre() {
        refrescar = true;
        try (ResultSet rs = modelo.consultarSoftwareLibre()) {
            vista.softwareLibreTabla.setModel(construirModeloTabla(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            refrescar = false;
        }
    }

    /**
     * Comprueba si falta algún dato obligatorio en el formulario de software
     * libre.
     *
     * @return {@code true} si falta algún campo de texto, selección o fecha
     */
    private boolean comprobarLibreVacio() {
        return vista.txtNombreLibre.getText().trim().isEmpty()
                || vista.txtDescripcionLibre.getText().trim().isEmpty()
                || vista.comboCreadorLibre.getSelectedIndex() == -1
                || vista.comboLicenciaLibre.getSelectedIndex() == -1
                || vista.comboTipoProductoLibre.getSelectedIndex() == -1
                || vista.comboSistemaOperativoLibre.getSelectedIndex() == -1
                || vista.fechaPublicacionLibre.getDate() == null;
    }


    // ***** SOFTWARE PRIVADO *****

    /**
     * Valida los campos, comprueba duplicados y parsea el precio para insertar
     * un nuevo registro de software privativo en {@link Modelo}.
     */
    private void anadirPrivado() {
        if (comprobarPrivadoVacio()) {
            Util.showErrorAlert("Rellena todos los campos");
        } else if (modelo.existeSoftwarePrivado(vista.txtNombrePrivado.getText().trim())) {
            Util.showErrorAlert("Ese software privado ya existe\nIntroduce otro");
            vista.softwarePrivadoTabla.clearSelection();
        } else {
            int idCreador = extraerIdCombo(vista.comboCreadorPrivado.getSelectedItem());
            int idLicencia = extraerIdCombo(vista.comboLicenciaPrivado.getSelectedItem());
            if (idCreador == -1 || idLicencia == -1) {
                Util.showErrorAlert("Selecciona un creador y una licencia válidos");
                return;
            }
            try {
                float precio = Float.parseFloat(vista.txtPrecioPrivado.getText().trim().replace(',', '.'));
                modelo.insertarSoftwarePrivado(
                        vista.txtNombrePrivado.getText().trim(),
                        vista.txtDescripcionPrivado.getText().trim(),
                        idCreador,
                        idLicencia,
                        precio,
                        String.valueOf(vista.comboRamPrivado.getSelectedItem()),
                        String.valueOf(vista.comboProcesadorPrivado.getSelectedItem()),
                        String.valueOf(vista.comboTipoProductoPrivado.getSelectedItem()),
                        String.valueOf(vista.comboSistemaOperativoPrivado.getSelectedItem()),
                        vista.fechaPublicacionPrivado.getDate()
                );
                refrescarPrivado();
                limpiarCamposPrivado();
            } catch (NumberFormatException nfe) {
                Util.showErrorAlert("Introduce un precio válido");
            }
        }
    }

    /**
     * Valida la selección y los campos del formulario de software privativo,
     * actualiza el registro en {@link Modelo} y refresca la pestaña.
     */
    private void modificarPrivado() {
        int row = vista.softwarePrivadoTabla.getSelectedRow();
        if (row == -1) {
            Util.showErrorAlert("Selecciona un registro de software privado");
            return;
        }
        if (comprobarPrivadoVacio()) {
            Util.showErrorAlert("Rellena todos los campos");
            return;
        }
        int idCreador = extraerIdCombo(vista.comboCreadorPrivado.getSelectedItem());
        int idLicencia = extraerIdCombo(vista.comboLicenciaPrivado.getSelectedItem());
        if (idCreador == -1 || idLicencia == -1) {
            Util.showErrorAlert("Selecciona un creador y una licencia válidos");
            return;
        }
        try {
            float precio = Float.parseFloat(vista.txtPrecioPrivado.getText().trim().replace(',', '.'));
            int id = Integer.parseInt(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 0)));
            modelo.modificarSoftwarePrivado(
                    vista.txtNombrePrivado.getText().trim(),
                    vista.txtDescripcionPrivado.getText().trim(),
                    idCreador,
                    idLicencia,
                    precio,
                    String.valueOf(vista.comboRamPrivado.getSelectedItem()),
                    String.valueOf(vista.comboProcesadorPrivado.getSelectedItem()),
                    String.valueOf(vista.comboTipoProductoPrivado.getSelectedItem()),
                    String.valueOf(vista.comboSistemaOperativoPrivado.getSelectedItem()),
                    vista.fechaPublicacionPrivado.getDate(),
                    id
            );
            refrescarPrivado();
            limpiarCamposPrivado();
        } catch (NumberFormatException nfe) {
            Util.showErrorAlert("Introduce un precio válido");
        }
    }

    /**
     * Elimina el registro seleccionado en {@code softwarePrivadoTabla} tras
     * obtener su identificador, limpia el formulario y refresca la tabla.
     */
    private void eliminarPrivado() {
        int row = vista.softwarePrivadoTabla.getSelectedRow();
        if (row != -1) {
            int id = Integer.parseInt(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 0)));
            modelo.borrarSoftwarePrivado(id);
            limpiarCamposPrivado();
            refrescarPrivado();
        } else {
            Util.showErrorAlert("Tienes que seleccionar una fila para poder eliminar");
        }
    }

    /**
     * Configura la selección simple de {@code softwarePrivadoTabla} y carga los
     * campos, precio y desplegables correspondientes a la fila activa.
     */
    private void configurarSeleccionPrivado() {
        vista.softwarePrivadoTabla.setRowSelectionAllowed(true);
        vista.softwarePrivadoTabla.setCellSelectionEnabled(false);
        ListSelectionModel model = vista.softwarePrivadoTabla.getSelectionModel();
        model.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        model.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            if (model.isSelectionEmpty()) {
                if (!refrescar) {
                    limpiarCamposPrivado();
                }
                return;
            }
            int row = vista.softwarePrivadoTabla.getSelectedRow();
            if (row == -1) {
                return;
            }
            vista.txtNombrePrivado.setText(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 1)));
            vista.txtDescripcionPrivado.setText(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 2)));
            vista.comboCreadorPrivado.setSelectedItem(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 3)));
            vista.comboLicenciaPrivado.setSelectedItem(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 4)));
            vista.txtPrecioPrivado.setText(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 5)));
            vista.comboRamPrivado.setSelectedItem(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 6)));
            vista.comboProcesadorPrivado.setSelectedItem(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 7)));
            vista.comboTipoProductoPrivado.setSelectedItem(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 8)));
            vista.comboSistemaOperativoPrivado.setSelectedItem(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 9)));
            vista.fechaPublicacionPrivado.setDate((Date.valueOf(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 10)))).toLocalDate());
        });
    }

    /**
     * Restablece los campos, precio, desplegables y fecha del formulario de
     * software privativo.
     */
    private void limpiarCamposPrivado() {
        vista.txtNombrePrivado.setText("");
        vista.txtDescripcionPrivado.setText("");
        vista.comboCreadorPrivado.setSelectedIndex(-1);
        vista.comboLicenciaPrivado.setSelectedIndex(-1);
        vista.txtPrecioPrivado.setText("");
        vista.comboTipoProductoPrivado.setSelectedIndex(-1);
        vista.comboRamPrivado.setSelectedIndex(-1);
        vista.comboProcesadorPrivado.setSelectedIndex(-1);
        vista.comboSistemaOperativoPrivado.setSelectedIndex(-1);
        vista.fechaPublicacionPrivado.clear();
    }

    /**
     * Recarga {@code softwarePrivadoTabla} desde la consulta actual del
     * {@link Modelo}.
     */
    private void refrescarPrivado() {
        refrescar = true;
        try (ResultSet rs = modelo.consultarSoftwarePrivado()) {
            vista.softwarePrivadoTabla.setModel(construirModeloTabla(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            refrescar = false;
        }
    }

    /**
     * Comprueba si falta algún dato obligatorio en el formulario de software
     * privativo.
     *
     * @return {@code true} si falta algún campo de texto, precio, selección o
     *         fecha
     */
    private boolean comprobarPrivadoVacio() {
        return vista.txtNombrePrivado.getText().trim().isEmpty()
                || vista.txtDescripcionPrivado.getText().trim().isEmpty()
                || vista.comboCreadorPrivado.getSelectedIndex() == -1
                || vista.comboLicenciaPrivado.getSelectedIndex() == -1
                || vista.txtPrecioPrivado.getText().trim().isEmpty()
                || vista.comboTipoProductoPrivado.getSelectedIndex() == -1
                || vista.comboRamPrivado.getSelectedIndex() == -1
                || vista.comboProcesadorPrivado.getSelectedIndex() == -1
                || vista.comboSistemaOperativoPrivado.getSelectedIndex() == -1
                || vista.fechaPublicacionPrivado.getDate() == null;
    }

    // ***** OPCIONES *****

    /**
     * Valida la contraseña de administración y, si coincide con la del
     * {@link Modelo}, abre {@link OptionDialog} precargado con los valores
     * actuales.
     */
    private void abrirOpciones() {
        if (String.valueOf(vista.adminPassword.getPassword()).equals(modelo.getAdminPassword())) {
            vista.adminPassword.setText("");
            vista.adminPasswordDialog.dispose();
            vista.optionDialog.txtIP.setText(modelo.getIp());
            vista.optionDialog.txtPuerto.setText(modelo.getPort());
            vista.optionDialog.txtUsuario.setText(modelo.getUser());
            vista.optionDialog.txtBase.setText(modelo.getBase());
            vista.optionDialog.pfPass.setText(modelo.getPassword());
            vista.optionDialog.pfAdmin.setText(modelo.getAdminPassword());

            vista.optionDialog.setLocationRelativeTo(vista);
            vista.optionDialog.setVisible(true);
        } else {
            Util.showErrorAlert("La contraseña no es correcta");
        }
    }

    /**
     * Vuelca los parámetros de conexión y administración almacenados en
     * {@link Modelo} sobre los campos de {@link OptionDialog}.
     */
    private void cargarOpciones() {
        vista.optionDialog.txtIP.setText(modelo.getIp());
        vista.optionDialog.txtUsuario.setText(modelo.getUser());
        vista.optionDialog.pfPass.setText(modelo.getPassword());
        vista.optionDialog.pfAdmin.setText(modelo.getAdminPassword());
    }


    /**
     * Persiste los nuevos parámetros de conexión en {@link Modelo}, cierra la
     * sesión y ventana actuales y reinicia el ciclo MVC con una nueva instancia.
     */
    private void guardarOpciones() {
        modelo.setPropValues(
                vista.optionDialog.txtIP.getText().trim(),
                vista.optionDialog.txtPuerto.getText().trim(),
                vista.optionDialog.txtBase.getText().trim(),
                vista.optionDialog.txtUsuario.getText().trim(),
                String.valueOf(vista.optionDialog.pfPass.getPassword()),
                String.valueOf(vista.optionDialog.pfAdmin.getPassword())
        );
        vista.optionDialog.dispose();
        modelo.desconectar();
        vista.dispose();
        new Controlador(new Modelo(), new Vista());
    }

    // ***** COMBO BOX *****

    /**
     * Extrae el identificador numérico de un elemento de desplegable con formato
     * {@code "id - nombre"}.
     *
     * @param item elemento seleccionado en el {@link JComboBox}
     * @return identificador entero parseado, o {@code -1} si es nulo o no válido
     */
    private int extraerIdCombo(Object item) {
        if (item == null) {
            return -1;
        }
        String texto = item.toString().trim();
        int separador = texto.indexOf(" - ");
        String idParte = separador > 0 ? texto.substring(0, separador).trim() : texto;
        try {
            return Integer.parseInt(idParte);
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    /**
     * Recarga los desplegables de creadores en los formularios de software libre
     * y privativo.
     */
    private void cargarCombosCreadores() {
        recargarCombos(vista.comboCreadorLibre, vista.comboCreadorPrivado, modelo.obtenerCreadoresCombo());
    }

    /**
     * Recarga los desplegables de licencias en los formularios de software libre
     * y privativo.
     */
    private void cargarCombosLicencias() {
        recargarCombos(vista.comboLicenciaLibre, vista.comboLicenciaPrivado, modelo.obtenerLicenciasCombo());
    }

    /**
     * Sustituye las opciones de dos {@link JComboBox} conservando, si es
     * posible, la selección previa de cada uno.
     *
     * @param comboLibre   desplegable de software libre
     * @param comboPrivado desplegable de software privativo
     * @param items        nueva lista de etiquetas formateadas
     */
    private void recargarCombos(JComboBox comboLibre, JComboBox comboPrivado, ArrayList<String> items) {
        Object prevLibre = comboLibre.getSelectedItem();
        Object prevPrivado = comboPrivado.getSelectedItem();

        comboLibre.removeAllItems();
        comboPrivado.removeAllItems();

        for (String item : items) {
            comboLibre.addItem(item);
            comboPrivado.addItem(item);
        }

        if (prevLibre != null) {
            comboLibre.setSelectedItem(prevLibre);
        }
        if (prevPrivado != null) {
            comboPrivado.setSelectedItem(prevPrivado);
        }
    }

    /**
     * Devuelve una nueva lista anteponiendo la opción comodín {@code "0 - Todos"}
     * a los elementos recibidos para poblar filtros desplegables.
     *
     * @param items lista original de opciones (por ejemplo, {@code "ID - Nombre"});
     *              si es {@code null}, solo se incluye la opción por defecto.
     * @return una nueva lista con {@code "0 - Todos"} en la primera posición.
     */
    private ArrayList<String> conOpcionTodos(ArrayList<String> items) {
        ArrayList<String> resultado = new ArrayList<>();
        resultado.add("0 - Todos");
        if (items != null) {
            resultado.addAll(items);
        }
        return resultado;
    }
    /**
     * Sustituye el contenido de un combo con los elementos indicados y
     * selecciona el primero si la lista no queda vacía.
     *
     * @param combo desplegable a actualizar
     * @param items lista de opciones a cargar; si es {@code null}, solo se vacía
     */
    private void recargarCombos(JComboBox combo, ArrayList<String> items) {
        combo.removeAllItems();
        for (String item : items) {
            combo.addItem(item);
        }
        if (combo.getItemCount() > 0) {
            combo.setSelectedIndex(0);
        }
    }

    // ***** BUSQUEDAS *****


    /**
     * Reinicia el estado de {@link SearchDialog} (tabla vacía, filtro limpio y
     * criterio por creador) y lo muestra centrado respecto a {@link Vista}.
     */
    private void abrirBusqueda() {
        vista.searchDialog.table1.setModel(new DefaultTableModel());
        vista.searchDialog.txtBusqueda.setText("");
        vista.searchDialog.btnBuscarCreador.setSelected(true);
        cargarCombosBusqueda();
        vista.searchDialog.panelFiltrosSoftware.setVisible(false);
        if (vista.searchDialog == null || vista.searchDialog.panelFiltrosSoftware == null) {
            return;
        }

        for (Component comp : vista.searchDialog.panelFiltrosSoftware.getComponents()) {
            if (comp instanceof JCheckBox) {
                ((JCheckBox) comp).setSelected(false);
            }
        }
        vista.searchDialog.setLocationRelativeTo(vista);
        vista.searchDialog.setVisible(true);
    }

    /**
     * Carga los combos de filtros de {@code SearchDialog} anteponiendo la opción
     * {@code "0 - Todos"} a los valores devueltos por el modelo.
     */
    private void cargarCombosBusqueda() {
        
        if (vista.searchDialog != null) {
            recargarCombos(vista.searchDialog.comboBoxBuscarCreadores, conOpcionTodos(modelo.obtenerCreadoresCombo()));
            recargarCombos(vista.searchDialog.comboBoxBuscarLicencias, conOpcionTodos(modelo.obtenerLicenciasCombo()));
        }
    }

    /**
     * Ejecuta la búsqueda en {@link Modelo} según el criterio seleccionado en
     * {@link SearchDialog}, vuelca el resultado en su tabla y avisa si no hay
     * coincidencias.
     */
    private void ejecutarBusqueda() {
        if ( vista.searchDialog == null) {
            return;
        }

        String texto =  vista.searchDialog.txtBusqueda.getText().trim();

        ResultSet rs = null;
        if ( vista.searchDialog.btnBuscarCreador.isSelected()) {
            rs = modelo.buscarCreadores(texto);
        } else if ( vista.searchDialog.btnBuscarLicencia.isSelected()) {
            rs = modelo.buscarLicencias(texto);
        } else if ( vista.searchDialog.btnBuscarLibre.isSelected()) {
            int idCreador = extraerIdCombo( vista.searchDialog.comboBoxBuscarCreadores.getSelectedItem());
            int idLicencia = extraerIdCombo( vista.searchDialog.comboBoxBuscarLicencias.getSelectedItem());
            ArrayList<String> sistemasOperativos = obtenerSistemasOperativosSeleccionados();
            rs = modelo.buscarSoftwareLibre(texto, idCreador, idLicencia, sistemasOperativos);
        } else if ( vista.searchDialog.btnBuscarPrivado.isSelected()) {
            int idCreador = extraerIdCombo( vista.searchDialog.comboBoxBuscarCreadores.getSelectedItem());
            int idLicencia = extraerIdCombo( vista.searchDialog.comboBoxBuscarLicencias.getSelectedItem());
            ArrayList<String> sistemasOperativos = obtenerSistemasOperativosSeleccionados();
            rs = modelo.buscarSoftwarePrivado(texto, idCreador, idLicencia, sistemasOperativos);
        }

        if (rs == null) {
            Util.showErrorAlert("No se pudo ejecutar la búsqueda");
            return;
        }

        try (ResultSet resultado = rs) {
             vista.searchDialog.table1.setModel(construirModeloTabla(resultado));
            if ( vista.searchDialog.table1.getRowCount() == 0) {
                Util.showErrorAlert("No se encontraron resultados para:  " + texto);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            Util.showErrorAlert("Error al leer los resultados de búsqueda");
        }
    }

    /**
     * Recopila los sistemas operativos marcados en los checkboxes de filtros de
     * {@code SearchDialog}.
     *
     * @return lista con los nombres de los sistemas operativos seleccionados;
     *         devuelve {@code null} si {@code SearchDialog} no está inicializado o
     *         si no hay ninguno marcado
     */
    private ArrayList<String> obtenerSistemasOperativosSeleccionados() {
        if (vista.searchDialog != null) {

            ArrayList<String> seleccionados = new ArrayList<>();

            agregarSiMarcado(vista.searchDialog.windows10CheckBox, "Windows 10", seleccionados);
            agregarSiMarcado(vista.searchDialog.windows11CheckBox, "Windows 11", seleccionados);
            agregarSiMarcado(vista.searchDialog.windowsSerCheckBox, "Windows Server", seleccionados);
            agregarSiMarcado(vista.searchDialog.macOSCheckBox, "macOS", seleccionados);
            agregarSiMarcado(vista.searchDialog.debianCheckBox, "Debian", seleccionados);
            agregarSiMarcado(vista.searchDialog.ubuntuCheckBox, "Ubuntu", seleccionados);
            agregarSiMarcado(vista.searchDialog.linuxMintCheckBox, "Linux Mint", seleccionados);
            agregarSiMarcado(vista.searchDialog.fedoraCheckBox, "Fedora", seleccionados);
            agregarSiMarcado(vista.searchDialog.redHatCheckBox, "Red Hat Enterprise Linux", seleccionados);
            agregarSiMarcado(vista.searchDialog.openSUSECheckBox, "openSUSE", seleccionados);
            agregarSiMarcado(vista.searchDialog.archCheckBox, "Arch Linux", seleccionados);
            agregarSiMarcado(vista.searchDialog.freeBSDCheckBox, "FreeBSD", seleccionados);
            agregarSiMarcado(vista.searchDialog.linuxGerCheckBox, "Linux (General)", seleccionados);
            agregarSiMarcado(vista.searchDialog.multiplataformaCheckBox, "Multiplataforma", seleccionados);

            return seleccionados.isEmpty() ? null : seleccionados;
        }
        return null;
    }

    /**
     * Añade a la lista destino el valor de base de datos asociado a una casilla
     * si esta existe, está marcada y aún no figura en la colección.
     *
     * @param check    casilla de verificación a comprobar
     * @param valorBD  identificador o nombre del sistema operativo en BD
     * @param destino  lista acumuladora de valores seleccionados
     */
    private void agregarSiMarcado(JCheckBox check, String valorBD, ArrayList<String> destino) {
        if (check != null && check.isSelected() && !destino.contains(valorBD)) {
            destino.add(valorBD);
        }
    }
    // ***** OTROS METODOS *****

    /**
     * Construye un {@link DefaultTableModel} no editable a partir de los datos y
     * metadatos de un {@link ResultSet}.
     *
     * <p>Utiliza {@code getColumnLabel(i)} para respetar los alias definidos en
     * las consultas SQL y vuelca todas las filas devueltas en memoria.</p>
     *
     * @param rs conjunto de resultados JDBC a transformar; si es {@code null},
     *           se devuelve un modelo vacío
     * @return modelo de tabla listo para asignar a un {@code JTable}
     * @throws SQLException si ocurre un error al leer metadatos o filas del
     *                      {@link ResultSet}
     */
    public DefaultTableModel construirModeloTabla(ResultSet rs) throws SQLException {
        DefaultTableModel modeloTabla = new DefaultTableModel();

        if (rs == null) {
            return modeloTabla;
        }

        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();

        Vector<String> columnNames = new Vector<>(columnCount);
        for (int i = 1; i <= columnCount; i++) {
            columnNames.add(metaData.getColumnLabel(i));
        }

        Vector<Vector<Object>> data = new Vector<>();
        while (rs.next()) {
            Vector<Object> row = new Vector<>(columnCount);
            for (int i = 1; i <= columnCount; i++) {
                row.add(rs.getObject(i));
            }
            data.add(row);
        }

        modeloTabla.setDataVector(data, columnNames);
        return modeloTabla;
    }
    /**
     * Refresca de forma secuencial las cuatro tablas del catálogo (creadores,
     * licencias, software libre y software privativo).
     */
    private void refrescarTodo() {
        refrescarCreadores();
        refrescarLicencias();
        refrescarLibre();
        refrescarPrivado();
    }

    /**
     * Restablece el cuadro de texto y la tabla de resultados de {@code SearchDialog}
     * y alterna la visibilidad del panel de filtros de software.
     *
     * @param mostrarFiltrosSoftware {@code true} para mostrar los filtros de software;
     *                               {@code false} para ocultarlos
     */
    private void cambioBuscar(boolean b) {
        vista.searchDialog.txtBusqueda.setText("");
        vista.searchDialog.table1.setModel(new DefaultTableModel());
        vista.searchDialog.panelFiltrosSoftware.setVisible(b);
    }

    // ***** SALIR *****

    /**
     * Solicita confirmación al usuario y, si acepta, cierra la conexión JDBC,
     * libera la ventana principal y finaliza el proceso.
     */
    private void salir() {
        int opcion = Util.mensajeConfirmacion(
                "¿Seguro que quieres salir de la aplicación?",
                "Confirmar salida"
        );
        if (opcion == JOptionPane.YES_OPTION) {
            modelo.desconectar();
            vista.dispose();
            System.exit(0);
        }
    }

    // ***** RESTO DE METODOS *****

    /**
     * Intercepta el cierre de la ventana principal para delegar en
     * {@link #salir()} y solicitar confirmación antes de desconectar.
     *
     * @param e evento de cierre de ventana
     */
    @Override
    public void windowClosing(WindowEvent e) {
        salir();
    }

    /**
     * {@inheritDoc}
     *
     * <p>La selección de cada tabla se gestiona mediante oyentes dedicados
     * registrados en {@link #iniciar()}.</p>
     *
     * @param e evento de cambio de selección de fila
     */
    @Override
    public void valueChanged(ListSelectionEvent e) {
        // La selección de cada tabla se gestiona en configurarSeleccion*()
    }

    /** {@inheritDoc} */
    @Override
    public void windowOpened(WindowEvent e) {
    }

    /** {@inheritDoc} */
    @Override
    public void windowClosed(WindowEvent e) {
    }

    /** {@inheritDoc} */
    @Override
    public void windowIconified(WindowEvent e) {
    }

    /** {@inheritDoc} */
    @Override
    public void windowDeiconified(WindowEvent e) {
    }

    /** {@inheritDoc} */
    @Override
    public void windowActivated(WindowEvent e) {
    }

    /** {@inheritDoc} */
    @Override
    public void windowDeactivated(WindowEvent e) {
    }
}