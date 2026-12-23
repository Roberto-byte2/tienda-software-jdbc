package gui;

import util.Util;

import javax.swing.*;
import java.awt.*;

public class SearchDialog extends JDialog {
    private JPanel panel1;
    JTextField txtBusqueda;
    JRadioButton btnBuscarCreador;
    JRadioButton btnBuscarLicencia;
    JRadioButton btnBuscarLibre;
    JRadioButton btnBuscarPrivado;
    public JButton btnBuscar;
    JTable table1;
    private ButtonGroup grupoBusqueda;
    private Frame owner;

    public SearchDialog(Frame owner) {
        super(owner, "Buscar", true);
        this.owner = owner;
        initDialog();
    }
    private void initDialog() {
        if (panel1 == null) {
            panel1 = new JPanel(new BorderLayout());
            panel1.add(new JLabel("Error: SearchDialog.form no está vinculado a panel1"), BorderLayout.CENTER);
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