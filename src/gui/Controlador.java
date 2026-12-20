package gui;

import util.Util;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import static java.sql.Date.valueOf;

public class Controlador implements ActionListener, ListSelectionListener, WindowListener {
    private final Modelo modelo;
    private final Vista vista;
    boolean refrescar;

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
        modelo.conectar();
        cargarOpciones();
        registrarListeners();
        addWindowListener(this);
        refrescarTodo();
        iniciar();
    }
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

        vista.creadoresTabla.getSelectionModel().addListSelectionListener(this);
        vista.licenciasTabla.getSelectionModel().addListSelectionListener(this);
        vista.softwareLibreTabla.getSelectionModel().addListSelectionListener(this);
        vista.softwarePrivadoTabla.getSelectionModel().addListSelectionListener(this);
    }
    private void addWindowListener(WindowListener listener) {
        vista.addWindowListener(listener);
    }

    void iniciar() {
        vista.creadoresTabla.setCellSelectionEnabled(true);
        ListSelectionModel cellSelectionModel = vista.creadoresTabla.getSelectionModel();
        cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        cellSelectionModel.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()
                        && !((ListSelectionModel) e.getSource()).isSelectionEmpty()) {
                    if (e.getSource().equals(vista.creadoresTabla.getSelectionModel())) {
                        int row = vista.creadoresTabla.getSelectedRow();
                        vista.txtNombreCreador.setText(String.valueOf(vista.creadoresTabla.getValueAt(row, 1)));
                        vista.txtDescripcionCreador.setText(String.valueOf(vista.creadoresTabla.getValueAt(row, 2)));
                        vista.txtPaisCreador.setText(String.valueOf(vista.creadoresTabla.getValueAt(row,3)));
                        vista.fechaFundacionCreador.setDate((valueOf(String.valueOf(vista.creadoresTabla.getValueAt(row, 4)))).toLocalDate());
                    } else if (e.getValueIsAdjusting()
                            && ((ListSelectionModel) e.getSource()).isSelectionEmpty() && !refrescar) {
                        if (e.getSource().equals(vista.creadoresTabla.getSelectionModel())) {
                            limpiarCamposCreador();
                        } else if (e.getSource().equals(vista.licenciasTabla.getSelectionModel())) {
                            limpiarCamposLicencias();
                        } else if (e.getSource().equals(vista.softwareLibreTabla.getSelectionModel())) {
                            limpiarCamposLibre();
                        } else if (e.getSource().equals(vista.softwarePrivadoTabla.getSelectionModel())){
                            limpiarCamposPrivado();
                        }
                    }
                }
            }
        });

        vista.licenciasTabla.setCellSelectionEnabled(true);
        ListSelectionModel cellSelectionModel2 = vista.licenciasTabla.getSelectionModel();
        cellSelectionModel2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        cellSelectionModel2.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()
                        && !((ListSelectionModel) e.getSource()).isSelectionEmpty()) {
                    if (e.getSource().equals(vista.licenciasTabla.getSelectionModel())) {
                        int row = vista.licenciasTabla.getSelectedRow();
                        vista.txtNombreLicencia.setText(String.valueOf(vista.licenciasTabla.getValueAt(row, 1)));
                        vista.txtDescripcionLicencia.setText(String.valueOf(vista.licenciasTabla.getValueAt(row, 2)));
                        vista.comboTipoLicencia.setSelectedItem(String.valueOf(vista.licenciasTabla.getValueAt(row,3)));
                        vista.fechaCreacionLicencia.setDate((valueOf(String.valueOf(vista.licenciasTabla.getValueAt(row, 4)))).toLocalDate());

                    } else if (e.getValueIsAdjusting()
                            && ((ListSelectionModel) e.getSource()).isSelectionEmpty() && !refrescar) {
                        if (e.getSource().equals(vista.creadoresTabla.getSelectionModel())) {
                            limpiarCamposCreador();
                        } else if (e.getSource().equals(vista.licenciasTabla.getSelectionModel())) {
                            limpiarCamposLicencias();
                        } else if (e.getSource().equals(vista.softwareLibreTabla.getSelectionModel())) {
                            limpiarCamposLibre();
                        } else if (e.getSource().equals(vista.softwarePrivadoTabla.getSelectionModel())) {
                            limpiarCamposPrivado();
                        }
                    }
                }
            }
        });

        vista.softwareLibreTabla.setCellSelectionEnabled(true);
        ListSelectionModel cellSelectionModel3 = vista.softwareLibreTabla.getSelectionModel();
        cellSelectionModel3.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        cellSelectionModel3.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()
                        && !((ListSelectionModel) e.getSource()).isSelectionEmpty()) {
                    if (e.getSource().equals(vista.softwareLibreTabla.getSelectionModel())) {
                        int row = vista.softwareLibreTabla.getSelectedRow();
                        vista.txtNombreLibre.setText(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 1)));
                        vista.txtDescripcionLibre.setText(String.valueOf(vista.softwareLibreTabla.getValueAt(row,2)));
                        vista.comboCreadorLibre.setSelectedItem(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 3)));
                        vista.comboLicenciaLibre.setSelectedItem(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 4)));
                        vista.comboSistemaOperativoLibre.setSelectedItem(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 5)));
                        vista.comboTipoProductoLibre.setSelectedItem(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 6)));
                        vista.fechaPublicacionLibre.setDate((valueOf(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 7)))).toLocalDate());

                    } else if (e.getValueIsAdjusting()
                            && ((ListSelectionModel) e.getSource()).isSelectionEmpty() && !refrescar) {
                        if (e.getSource().equals(vista.creadoresTabla.getSelectionModel())) {
                            limpiarCamposCreador();
                        } else if (e.getSource().equals(vista.licenciasTabla.getSelectionModel())) {
                            limpiarCamposLicencias();
                        } else if (e.getSource().equals(vista.softwareLibreTabla.getSelectionModel())) {
                            limpiarCamposLibre();
                        } else if (e.getSource().equals(vista.softwarePrivadoTabla.getSelectionModel())) {
                            limpiarCamposPrivado();
                        }
                    }
                }
            }
        });


    }


    private void cargarOpciones() {
        vista.optionDialog.txtIP.setText(modelo.getIp());
        vista.optionDialog.txtUsuario.setText(modelo.getUser());
        vista.optionDialog.pfPass.setText(modelo.getPassword());
        vista.optionDialog.pfAdmin.setText(modelo.getAdminPassword());
    }
    private void refrescarCreadores() {
        try (ResultSet rs = modelo.consultarCreadores()) {
            vista.creadoresTabla.setModel(modelo.construirModeloTabla(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        cargarCombosCreadores();
    }

    private void refrescarLicencias() {
        try (ResultSet rs = modelo.consultarLicencias()) {
            vista.licenciasTabla.setModel(modelo.construirModeloTabla(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        cargarCombosLicencias();
    }

    private void refrescarLibre() {
        try (ResultSet rs = modelo.consultarSoftwareLibre()) {
            vista.softwareLibreTabla.setModel(modelo.construirModeloTabla(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void refrescarPrivado() {
        try (ResultSet rs = modelo.consultarSoftwarePrivado()) {
            vista.softwarePrivadoTabla.setModel(modelo.construirModeloTabla(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void refrescarTodo() {
        refrescarCreadores();
        refrescarLicencias();
        refrescarLibre();
        refrescarPrivado();
        refrescar = false;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Opciones":
                vista.adminPasswordDialog.setVisible(true);
                break;
            case "Desconectar":
                modelo.desconectar();
                break;
            case "Salir":
                System.exit(0);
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
            case "anadirCreador":
                if(comprobarCreadoresVacio()){
                    Util.showErrorAlert("Rellena todos los campos");
                } else if (modelo.creadorYaExiste(vista.txtNombreCreador.getText())){
                    Util.showErrorAlert("Ese creador ya existe\n Introduce otro");
                    vista.creadoresTabla.clearSelection();
                } else {
                    modelo.insertarCreador(vista.txtNombreCreador.getText(),vista.txtDescripcionCreador.getText(),
                            vista.txtPaisCreador.getText(),vista.fechaFundacionCreador.getDate());
                }
                refrescarCreadores();
                limpiarCamposCreador();
                break;
            case "anadirLicencia":
                if (comprobarLicenciasVacio()){
                    Util.showErrorAlert("Rellena todos los campos");
                } else if (modelo.existeNombreLicencia(vista.txtNombreLicencia.getText())){
                    Util.showErrorAlert("Esa licencia ya existe\n Introduce otra licencia");
                    vista.creadoresTabla.clearSelection();
                } else {
                    modelo.insertarLicencia(vista.txtNombreLicencia.getText(),vista.txtDescripcionLicencia.getText(),
                            String.valueOf(vista.comboTipoLicencia.getSelectedItem()),
                            vista.fechaCreacionLicencia.getDate());
                }
                refrescarLicencias();
                limpiarCamposLicencias();
                break;

            case "anadirLibre":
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
                        break;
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
                break;
            case "anadirPrivado":
                if (comprobarPrivadoVacio()) {
                    Util.showErrorAlert("Rellena todos los campos");
                } else if (modelo.existeSoftwarePrivado(vista.txtNombrePrivado.getText().trim())) {
                    Util.showErrorAlert("Ese software libre ya existe\nIntroduce otro");
                    vista.softwarePrivadoTabla.clearSelection();
                } else {
                    int idCreador = extraerIdCombo(vista.comboCreadorPrivado.getSelectedItem());
                    int idLicencia = extraerIdCombo(vista.comboLicenciaPrivado.getSelectedItem());
                    if (idCreador == -1 || idLicencia == -1) {
                        Util.showErrorAlert("Selecciona un creador y una licencia válidos");
                        break;
                    }
                    modelo.insertarSoftwarePrivado(
                            vista.txtNombreLibre.getText().trim(),
                            vista.txtDescripcionLibre.getText().trim(),
                            idCreador,
                            idLicencia,
                            Float.parseFloat(vista.txtPrecioPrivado.getText()),
                            String.valueOf(vista.comboTipoProductoPrivado.getSelectedItem()),
                            String.valueOf(vista.comboRamPrivado.getSelectedItem()),
                            String.valueOf(vista.comboProcesadorPrivado.getSelectedItem()),
                            String.valueOf(vista.comboSistemaOperativoPrivado.getSelectedItem()),
                            vista.fechaPublicacionLibre.getDate()
                    );
                    refrescarPrivado();
                    limpiarCamposPrivado();
                }
            case "eliminarCreador":
                if (vista.creadoresTabla.getSelectedRow() != -1) {
                    modelo.borrarCreador(Integer.parseInt(String.valueOf(vista.creadoresTabla.getValueAt(vista.creadoresTabla.getSelectedRow(), 0))));
                    limpiarCamposCreador();
                    refrescarCreadores();
                }
                else {
                    Util.showErrorAlert("Tienes que seleccionar una fila para poder eliminar");
                }
                break;
            case "eliminarLicencia":
                if (vista.licenciasTabla.getSelectedRow() != -1) {
                    modelo.borrarLicencia(Integer.parseInt(String.valueOf(vista.licenciasTabla.getValueAt(vista.licenciasTabla.getSelectedRow(), 0))));
                    limpiarCamposLicencias();
                    refrescarLicencias();
                }
                else {
                    Util.showErrorAlert("Tienes que seleccionar una fila para poder eliminar");
                }
                break;
            case "eliminarLibre":
                if (vista.softwareLibreTabla.getSelectedRow() != -1) {
                    modelo.borrarSoftwareLibre(Integer.parseInt(String.valueOf(vista.softwareLibreTabla.getValueAt(vista.softwareLibreTabla.getSelectedRow(), 0))));
                    limpiarCamposLibre();
                    refrescarLibre();
                }
                else {
                    Util.showErrorAlert("Tienes que seleccionar una fila para poder eliminar");
                }
                break;
            case "eliminarPrivado":
                if (vista.softwarePrivadoTabla.getSelectedRow() != -1) {
                    modelo.borrarSoftwarePrivado(Integer.parseInt(String.valueOf(vista.softwarePrivadoTabla.getValueAt(vista.softwarePrivadoTabla.getSelectedRow(), 0))));
                    limpiarCamposPrivado();
                    refrescarPrivado();
                }
                else {
                    Util.showErrorAlert("Tienes que seleccionar una fila para poder eliminar");
                }
                break;

            default:
                break;
        }
    }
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

    private void limpiarCamposCreador(){
        vista.txtNombreCreador.setText("");
        vista.txtDescripcionCreador.setText("");
        vista.txtPaisCreador.setText("");
        vista.fechaFundacionCreador.setText("");
    }
    private void limpiarCamposLicencias(){
        vista.txtNombreLicencia.setText("");
        vista.txtDescripcionLicencia.setText("");
        vista.comboTipoLicencia.setSelectedIndex(-1);
        vista.fechaCreacionLicencia.setText("");
    }

    private void limpiarCamposLibre(){
        vista.txtNombreLibre.setText("");
        vista.txtDescripcionLibre.setText("");
        vista.comboCreadorLibre.setSelectedIndex(-1);
        vista.comboLicenciaLibre.setSelectedIndex(-1);
        vista.comboSistemaOperativoLibre.setSelectedIndex(-1);
        vista.comboTipoProductoLibre.setSelectedIndex(-1);
        vista.fechaPublicacionLibre.setText("");
    }
    private void limpiarCamposPrivado(){
        vista.txtNombrePrivado.setText("");
        vista.txtDescripcionPrivado.setText("");
        vista.comboCreadorPrivado.setSelectedIndex(-1);
        vista.comboLicenciaPrivado.setSelectedIndex(-1);
        vista.txtPrecioPrivado.setText("");
        vista.comboTipoProductoPrivado.setSelectedIndex(-1);
        vista.comboRamPrivado.setSelectedIndex(-1);
        vista.comboProcesadorPrivado.setSelectedIndex(-1);
        vista.comboSistemaOperativoPrivado.setSelectedIndex(-1);
        vista.fechaPublicacionPrivado.setText("");
    }
    private boolean comprobarCreadoresVacio(){
        return vista.txtNombreCreador.getText().isEmpty()  ||
        vista.txtDescripcionCreador.getText().isEmpty() ||
        vista.txtPaisCreador.getText().isEmpty() ||
        vista.fechaFundacionCreador.getText().isEmpty();
    }
    private boolean comprobarLicenciasVacio(){
        return vista.txtNombreLicencia.getText().isEmpty() ||
        vista.txtDescripcionLicencia.getText().isEmpty() ||
        vista.comboTipoLicencia.getSelectedIndex() == -1 ||
        vista.fechaCreacionLicencia.getText().isEmpty();
    }
    private boolean comprobarLibreVacio(){
        return vista.txtNombreLibre.getText().isEmpty() ||
        vista.txtDescripcionLibre.getText().isEmpty()  ||
        vista.comboCreadorLibre.getSelectedIndex() == -1 ||
        vista.comboLicenciaLibre.getSelectedIndex() == -1 ||
        vista.comboTipoProductoLibre.getSelectedIndex() == -1 ||
        vista.comboSistemaOperativoLibre.getSelectedIndex() == -1 ||
        vista.fechaPublicacionLibre.getText().isEmpty();
    }
    private boolean comprobarPrivadoVacio(){
        return vista.txtNombrePrivado.getText().isEmpty() ||
                vista.txtDescripcionPrivado.getText().isEmpty()  ||
                vista.comboCreadorPrivado.getSelectedIndex() == -1 ||
                vista.comboLicenciaPrivado.getSelectedIndex() == -1 ||
                vista.txtPrecioPrivado.getText().isEmpty() ||
                vista.comboTipoProductoPrivado.getSelectedIndex() == -1 ||
                vista.comboRamPrivado.getSelectedIndex()==-1 ||
                vista.comboProcesadorPrivado.getSelectedIndex() == -1 ||
                vista.comboSistemaOperativoPrivado.getSelectedIndex() == -1 ||
                vista.fechaPublicacionPrivado.getText().isEmpty();
    }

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

    private void cargarCombosCreadores() {
        Object prevLibre = vista.comboCreadorLibre.getSelectedItem();
        Object prevPrivado = vista.comboCreadorPrivado.getSelectedItem();

        vista.comboCreadorLibre.removeAllItems();
        vista.comboCreadorPrivado.removeAllItems();

        for (String item : modelo.obtenerCreadoresCombo()) {
            vista.comboCreadorLibre.addItem(item);
            vista.comboCreadorPrivado.addItem(item);
        }

        if (prevLibre != null) {
            vista.comboCreadorLibre.setSelectedItem(prevLibre);
        }
        if (prevPrivado != null) {
            vista.comboCreadorPrivado.setSelectedItem(prevPrivado);
        }
    }

    private void cargarCombosLicencias() {
        Object prevLibre = vista.comboLicenciaLibre.getSelectedItem();
        Object prevPrivado = vista.comboLicenciaPrivado.getSelectedItem();

        vista.comboLicenciaLibre.removeAllItems();
        vista.comboLicenciaPrivado.removeAllItems();

        for (String item : modelo.obtenerLicenciasCombo()) {
            vista.comboLicenciaLibre.addItem(item);
            vista.comboLicenciaPrivado.addItem(item);
        }

        if (prevLibre != null) {
            vista.comboLicenciaLibre.setSelectedItem(prevLibre);
        }
        if (prevPrivado != null) {
            vista.comboLicenciaPrivado.setSelectedItem(prevPrivado);
        }
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {

            }
        // Rellenar formulario o limpiar si la selección está vacía


    @Override public void windowClosing(WindowEvent e) { System.exit(0); }
    @Override public void windowOpened(WindowEvent e) {}
    @Override public void windowClosed(WindowEvent e) {}
    @Override public void windowIconified(WindowEvent e) {}
    @Override public void windowDeiconified(WindowEvent e) {}
    @Override public void windowActivated(WindowEvent e) {}
    @Override public void windowDeactivated(WindowEvent e) {}
}
