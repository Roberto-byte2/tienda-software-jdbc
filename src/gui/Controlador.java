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
    }

    void iniciar() {
        configurarSeleccionCreadores();
        configurarSeleccionLicencias();
        configurarSeleccionLibre();
        configurarSeleccionPrivado();
    }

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
            vista.fechaFundacionCreador.setDate(aLocalDate(vista.creadoresTabla.getValueAt(row, 4)));
        });
    }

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
            vista.fechaCreacionLicencia.setDate(aLocalDate(vista.licenciasTabla.getValueAt(row, 4)));
        });
    }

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
            vista.fechaPublicacionLibre.setDate(aLocalDate(vista.softwareLibreTabla.getValueAt(row, 7)));
        });
    }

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
            vista.fechaPublicacionPrivado.setDate(aLocalDate(vista.softwarePrivadoTabla.getValueAt(row, 10)));
        });
    }

    private LocalDate aLocalDate(Object valor) {
        if (valor == null) {
            return null;
        }
        if (valor instanceof LocalDate) {
            return (LocalDate) valor;
        }
        if (valor instanceof Date) {
            return ((Date) valor).toLocalDate();
        }
        if (valor instanceof java.util.Date) {
            return ((java.util.Date) valor).toInstant()
                    .atZone(java.time.ZoneId.systemDefault())
                    .toLocalDate();
        }
        String texto = valor.toString().trim();
        if (texto.isEmpty() || "null".equalsIgnoreCase(texto)) {
            return null;
        }
        return LocalDate.parse(texto.length() >= 10 ? texto.substring(0, 10) : texto);
    }

    private void cargarOpciones() {
        vista.optionDialog.txtIP.setText(modelo.getIp());
        vista.optionDialog.txtUsuario.setText(modelo.getUser());
        vista.optionDialog.pfPass.setText(modelo.getPassword());
        vista.optionDialog.pfAdmin.setText(modelo.getAdminPassword());
    }

    private void refrescarCreadores() {
        refrescar = true;
        try (ResultSet rs = modelo.consultarCreadores()) {
            vista.creadoresTabla.setModel(modelo.construirModeloTabla(rs));
            cargarCombosCreadores();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            refrescar = false;
        }
    }

    private void refrescarLicencias() {
        refrescar = true;
        try (ResultSet rs = modelo.consultarLicencias()) {
            vista.licenciasTabla.setModel(modelo.construirModeloTabla(rs));
            cargarCombosLicencias();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            refrescar = false;
        }
    }

    private void refrescarLibre() {
        refrescar = true;
        try (ResultSet rs = modelo.consultarSoftwareLibre()) {
            vista.softwareLibreTabla.setModel(modelo.construirModeloTabla(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            refrescar = false;
        }
    }

    private void refrescarPrivado() {
        refrescar = true;
        try (ResultSet rs = modelo.consultarSoftwarePrivado()) {
            vista.softwarePrivadoTabla.setModel(modelo.construirModeloTabla(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            refrescar = false;
        }
    }

    private void refrescarTodo() {
        refrescarCreadores();
        refrescarLicencias();
        refrescarLibre();
        refrescarPrivado();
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
                break;
            case "anadirCreador":
                if (comprobarCreadoresVacio()) {
                    Util.showErrorAlert("Rellena todos los campos");
                } else if (modelo.creadorYaExiste(vista.txtNombreCreador.getText())) {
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
                break;
            case "anadirLicencia":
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
                    Util.showErrorAlert("Ese software privado ya existe\nIntroduce otro");
                    vista.softwarePrivadoTabla.clearSelection();
                } else {
                    int idCreador = extraerIdCombo(vista.comboCreadorPrivado.getSelectedItem());
                    int idLicencia = extraerIdCombo(vista.comboLicenciaPrivado.getSelectedItem());
                    if (idCreador == -1 || idLicencia == -1) {
                        Util.showErrorAlert("Selecciona un creador y una licencia válidos");
                        break;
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
                break;
            case "eliminarCreador": {
                int row = vista.creadoresTabla.getSelectedRow();
                if (row != -1) {
                    int id = Integer.parseInt(String.valueOf(vista.creadoresTabla.getValueAt(row, 0)));
                    modelo.borrarCreador(id);
                    limpiarCamposCreador();
                    refrescarCreadores();
                } else {
                    Util.showErrorAlert("Tienes que seleccionar una fila para poder eliminar");
                }
                break;
            }
            case "eliminarLicencia": {
                int row = vista.licenciasTabla.getSelectedRow();
                if (row != -1) {
                    int id = Integer.parseInt(String.valueOf(vista.licenciasTabla.getValueAt(row, 0)));
                    modelo.borrarLicencia(id);
                    limpiarCamposLicencias();
                    refrescarLicencias();
                } else {
                    Util.showErrorAlert("Tienes que seleccionar una fila para poder eliminar");
                }
                break;
            }
            case "eliminarLibre": {
                int row = vista.softwareLibreTabla.getSelectedRow();
                if (row != -1) {
                    int id = Integer.parseInt(String.valueOf(vista.softwareLibreTabla.getValueAt(row, 0)));
                    modelo.borrarSoftwareLibre(id);
                    limpiarCamposLibre();
                    refrescarLibre();
                } else {
                    Util.showErrorAlert("Tienes que seleccionar una fila para poder eliminar");
                }
                break;
            }
            case "eliminarPrivado": {
                int row = vista.softwarePrivadoTabla.getSelectedRow();
                if (row != -1) {
                    int id = Integer.parseInt(String.valueOf(vista.softwarePrivadoTabla.getValueAt(row, 0)));
                    modelo.borrarSoftwarePrivado(id);
                    limpiarCamposPrivado();
                    refrescarPrivado();
                } else {
                    Util.showErrorAlert("Tienes que seleccionar una fila para poder eliminar");
                }
                break;
            }
            case "modificarCreador": {
                int row = vista.creadoresTabla.getSelectedRow();
                if (row == -1) {
                    Util.showErrorAlert("Selecciona un creador de la tabla");
                    break;
                }
                if (comprobarCreadoresVacio()) {
                    Util.showErrorAlert("Rellena todos los campos");
                    break;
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
                break;
            }
            case "modificarLicencia": {
                int row = vista.licenciasTabla.getSelectedRow();
                if (row == -1) {
                    Util.showErrorAlert("Selecciona una licencia de la tabla");
                    break;
                }
                if (comprobarLicenciasVacio()) {
                    Util.showErrorAlert("Rellena todos los campos");
                    break;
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
                break;
            }
            case "modificarLibre": {
                int row = vista.softwareLibreTabla.getSelectedRow();
                if (row == -1) {
                    Util.showErrorAlert("Selecciona un registro de software libre");
                    break;
                }
                if (comprobarLibreVacio()) {
                    Util.showErrorAlert("Rellena todos los campos");
                    break;
                }
                int idCreador = extraerIdCombo(vista.comboCreadorLibre.getSelectedItem());
                int idLicencia = extraerIdCombo(vista.comboLicenciaLibre.getSelectedItem());
                if (idCreador == -1 || idLicencia == -1) {
                    Util.showErrorAlert("Selecciona un creador y una licencia válidos");
                    break;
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
                break;
            }
            case "modificarPrivado": {
                int row = vista.softwarePrivadoTabla.getSelectedRow();
                if (row == -1) {
                    Util.showErrorAlert("Selecciona un registro de software privado");
                    break;
                }
                if (comprobarPrivadoVacio()) {
                    Util.showErrorAlert("Rellena todos los campos");
                    break;
                }
                int idCreador = extraerIdCombo(vista.comboCreadorPrivado.getSelectedItem());
                int idLicencia = extraerIdCombo(vista.comboLicenciaPrivado.getSelectedItem());
                if (idCreador == -1 || idLicencia == -1) {
                    Util.showErrorAlert("Selecciona un creador y una licencia válidos");
                    break;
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
                break;
            }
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

    private void limpiarCamposCreador() {
        vista.txtNombreCreador.setText("");
        vista.txtDescripcionCreador.setText("");
        vista.txtPaisCreador.setText("");
        vista.fechaFundacionCreador.clear();
    }

    private void limpiarCamposLicencias() {
        vista.txtNombreLicencia.setText("");
        vista.txtDescripcionLicencia.setText("");
        vista.comboTipoLicencia.setSelectedIndex(-1);
        vista.fechaCreacionLicencia.clear();
    }

    private void limpiarCamposLibre() {
        vista.txtNombreLibre.setText("");
        vista.txtDescripcionLibre.setText("");
        vista.comboCreadorLibre.setSelectedIndex(-1);
        vista.comboLicenciaLibre.setSelectedIndex(-1);
        vista.comboSistemaOperativoLibre.setSelectedIndex(-1);
        vista.comboTipoProductoLibre.setSelectedIndex(-1);
        vista.fechaPublicacionLibre.clear();
    }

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

    private boolean comprobarCreadoresVacio() {
        return vista.txtNombreCreador.getText().trim().isEmpty()
                || vista.txtDescripcionCreador.getText().trim().isEmpty()
                || vista.txtPaisCreador.getText().trim().isEmpty()
                || vista.fechaFundacionCreador.getDate() == null;
    }

    private boolean comprobarLicenciasVacio() {
        return vista.txtNombreLicencia.getText().trim().isEmpty()
                || vista.txtDescripcionLicencia.getText().trim().isEmpty()
                || vista.comboTipoLicencia.getSelectedIndex() == -1
                || vista.fechaCreacionLicencia.getDate() == null;
    }

    private boolean comprobarLibreVacio() {
        return vista.txtNombreLibre.getText().trim().isEmpty()
                || vista.txtDescripcionLibre.getText().trim().isEmpty()
                || vista.comboCreadorLibre.getSelectedIndex() == -1
                || vista.comboLicenciaLibre.getSelectedIndex() == -1
                || vista.comboTipoProductoLibre.getSelectedIndex() == -1
                || vista.comboSistemaOperativoLibre.getSelectedIndex() == -1
                || vista.fechaPublicacionLibre.getDate() == null;
    }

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
        // La selección de cada tabla se gestiona en configurarSeleccion*()
    }

    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(0);
    }

    @Override
    public void windowOpened(WindowEvent e) {
    }

    @Override
    public void windowClosed(WindowEvent e) {
    }

    @Override
    public void windowIconified(WindowEvent e) {
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
    }

    @Override
    public void windowActivated(WindowEvent e) {
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
    }
}