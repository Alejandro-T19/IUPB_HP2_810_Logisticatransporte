import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.ListSelectionModel;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import modelos.Envio;
import servicios.EnvioServicio;

public class FrmLogistica extends JFrame {

    private JTextField txtNumero, txtCliente, txtDistancia, txtPeso;
    private JComboBox cmbTipo;
    private DefaultTableModel tableModel;
    private JTable tabla;

    private List<Envio> envios = new ArrayList<Envio>();

    public FrmLogistica() {

        setTitle("Operador Logístico");
        setSize(620, 480);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ── Toolbar con íconos ────────────────────────────────────────────────
        JToolBar tb = new JToolBar();

        JButton btnGuardar = new JButton();
        btnGuardar.setIcon(new ImageIcon(getClass().getResource("/iconos/Guardar.png")));
        btnGuardar.setToolTipText("Agregar envío");
        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                btnGuardarClick();
            }
        });
        tb.add(btnGuardar);

        JButton btnRetirar = new JButton();
        btnRetirar.setIcon(new ImageIcon(getClass().getResource("/iconos/Retirar.png")));
        btnRetirar.setToolTipText("Retirar el envío seleccionado");
        btnRetirar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                btnRetirarClick();
            }
        });
        tb.add(btnRetirar);

        // ── Panel formulario ──────────────────────────────────────────────────
        JPanel pnlFormulario = new JPanel();
        pnlFormulario.setPreferredSize(new Dimension(pnlFormulario.getWidth(), 90));
        pnlFormulario.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
        pnlFormulario.setLayout(null);
        pnlFormulario.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel lblNumero = new JLabel("Número");
        lblNumero.setBounds(10, 10, 70, 25);
        pnlFormulario.add(lblNumero);

        txtNumero = new JTextField();
        txtNumero.setBounds(80, 10, 80, 25);
        pnlFormulario.add(txtNumero);

        JLabel lblTipo = new JLabel("Tipo");
        lblTipo.setBounds(170, 10, 40, 25);
        pnlFormulario.add(lblTipo);

        cmbTipo = new JComboBox(new String[]{"Terrestre", "Aéreo", "Marítimo"});
        cmbTipo.setBounds(215, 10, 100, 25);
        pnlFormulario.add(cmbTipo);

        JLabel lblCliente = new JLabel("Cliente");
        lblCliente.setBounds(10, 45, 70, 25);
        pnlFormulario.add(lblCliente);

        txtCliente = new JTextField();
        txtCliente.setBounds(80, 45, 80, 25);
        pnlFormulario.add(txtCliente);

        JLabel lblDistancia = new JLabel("Distancia en Km");
        lblDistancia.setBounds(170, 45, 110, 25);
        pnlFormulario.add(lblDistancia);

        txtDistancia = new JTextField();
        txtDistancia.setBounds(285, 45, 80, 25);
        pnlFormulario.add(txtDistancia);

        JLabel lblPeso = new JLabel("Peso");
        lblPeso.setBounds(375, 10, 40, 25);
        pnlFormulario.add(lblPeso);

        txtPeso = new JTextField();
        txtPeso.setBounds(415, 10, 80, 25);
        pnlFormulario.add(txtPeso);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(375, 45, 120, 25);
        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                limpiarFormulario();
            }
        });
        pnlFormulario.add(btnCancelar);

        // ── Tabla ─────────────────────────────────────────────────────────────
        String[] columnas = {"Tipo", "Código", "Cliente", "Peso", "Distancia", "Costo"};
        tableModel = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tabla = new JTable(tableModel);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setRowHeight(22);
        tabla.getTableHeader().setBackground(new Color(200, 200, 200));
        tabla.setGridColor(Color.LIGHT_GRAY);

        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object valor,
                    boolean seleccionada, boolean enfocada, int fila, int columna) {
                Component componente = super.getTableCellRendererComponent(t, valor,
                        seleccionada, enfocada, fila, columna);
                if (!seleccionada) {
                    String tipoEnvio = (String) tableModel.getValueAt(fila, 0);
                    if (tipoEnvio.equals("Terrestre")) {
                        componente.setBackground(new Color(230, 240, 255));
                    } else if (tipoEnvio.equals("Aéreo")) {
                        componente.setBackground(new Color(255, 240, 220));
                    } else if (tipoEnvio.equals("Marítimo")) {
                        componente.setBackground(new Color(220, 255, 230));
                    } else {
                        componente.setBackground(Color.WHITE);
                    }
                }
                return componente;
            }
        });

        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // ── Panel central ─────────────────────────────────────────────────────
        JPanel pnlCentro = new JPanel(new BorderLayout(6, 6));
        pnlCentro.setBackground(Color.WHITE);
        pnlCentro.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        pnlCentro.add(pnlFormulario, BorderLayout.NORTH);
        pnlCentro.add(scrollTabla, BorderLayout.CENTER);

        getContentPane().add(tb, BorderLayout.NORTH);
        getContentPane().add(pnlCentro, BorderLayout.CENTER);

        cargarDatos();
    }

    private void cargarDatos() {
        List<Envio> ejemplos = EnvioServicio.getEjemplos();
        for (Envio envio : ejemplos) {
            envios.add(envio);
            agregarFila(envio);
        }
    }

    private void btnGuardarClick() {
        try {
            String codigo = txtNumero.getText().trim();
            String cliente = txtCliente.getText().trim();
            String tipo = (String) cmbTipo.getSelectedItem();
            double distancia = Double.parseDouble(txtDistancia.getText().trim());
            double peso = Double.parseDouble(txtPeso.getText().trim());

            if (codigo.isEmpty() || cliente.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Por favor complete todos los campos.", "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (EnvioServicio.existeCodigo(envios, codigo)) {
                JOptionPane.showMessageDialog(this,
                        "Ya existe un envío con ese número.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Envio nuevo = EnvioServicio.crearEnvio(tipo, codigo, cliente, peso, distancia);
            envios.add(nuevo);
            agregarFila(nuevo);
            limpiarFormulario();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Peso y Distancia deben ser valores numéricos.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnRetirarClick() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un envío de la lista.", "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        String codigo = (String) tableModel.getValueAt(fila, 1);
        for (int i = 0; i < envios.size(); i++) {
            if (envios.get(i).getCodigo().equals(codigo)) {
                envios.remove(i);
                break;
            }
        }
        tableModel.removeRow(fila);
    }

    private void limpiarFormulario() {
        txtNumero.setText("");
        txtCliente.setText("");
        txtDistancia.setText("");
        txtPeso.setText("");
        cmbTipo.setSelectedIndex(0);
    }

    private void agregarFila(Envio envio) {
        tableModel.addRow(new Object[]{
            envio.getTipo(),
            envio.getCodigo(),
            envio.getCliente(),
            envio.getPeso(),
            envio.getDistancia(),
            envio.calcularTarifa()
        });
    }
}
