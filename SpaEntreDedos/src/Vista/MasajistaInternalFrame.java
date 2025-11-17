package vista;

import modelo.Masajista;
import persistencia.MasajistaData;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MasajistaInternalFrame extends JInternalFrame {
    private JTextField tfNombre, tfMatricula, tfTelefono, tfEspecialidad;
    private MasajistaData masajistaData;
    private JTable table;

    public MasajistaInternalFrame() {
        super("Gestión de Masajistas", true, true, true, true);
        setSize(700, 380);
        masajistaData = new MasajistaData();
        initComponents();
        cargarTabla();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel form = new JPanel(new GridLayout(5,2,5,5));

        form.add(new JLabel("Nombre:"));
        tfNombre = new JTextField(); form.add(tfNombre);

        form.add(new JLabel("Matrícula:"));
        tfMatricula = new JTextField(); form.add(tfMatricula);

        form.add(new JLabel("Teléfono:"));
        tfTelefono = new JTextField(); form.add(tfTelefono);

        form.add(new JLabel("Especialidad:"));
        tfEspecialidad = new JTextField(); form.add(tfEspecialidad);

        JButton btnAgregar = new JButton("Guardar");
        btnAgregar.addActionListener(e -> agregarMasajista());
        JButton btnBaja = new JButton("Baja Lógica");
        btnBaja.addActionListener(e -> bajaMasajista());
        JButton btnRefrescar = new JButton("Refrescar");
        btnRefrescar.addActionListener(e -> cargarTabla());
        form.add(btnAgregar);
        form.add(btnRefrescar);
        form.add(btnBaja);

        panel.add(form, BorderLayout.NORTH);

        table = new JTable();
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        add(panel);
    }

    private void agregarMasajista() {
        try {
            Masajista m = new Masajista();
            m.setNombre(tfNombre.getText().trim());
            m.setMatricula(tfMatricula.getText().trim());
            m.setTelefono(tfTelefono.getText().trim());
            m.setEspecialidad(tfEspecialidad.getText().trim());
            m.setEstado("activo");
            masajistaData.insertar(m);
            JOptionPane.showMessageDialog(this, "Masajista guardado con ID: " + m.getId());
            limpiarForm();
            cargarTabla();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void bajaMasajista() {
        String id = JOptionPane.showInputDialog(this, "Ingrese ID de masajista a dar de baja:");
        if (id != null && !id.trim().isEmpty()) {
            try {
                masajistaData.bajaLogica(Integer.parseInt(id.trim()));
                JOptionPane.showMessageDialog(this, "Baja lógica realizada.");
                cargarTabla();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en baja: " + ex.getMessage());
            }
        }
    }

    private void limpiarForm() {
        tfNombre.setText("");
        tfMatricula.setText("");
        tfTelefono.setText("");
        tfEspecialidad.setText("");
    }

    private void cargarTabla() {
        List<Masajista> lista = masajistaData.listarActivos();
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Nombre","Matricula","Tel","Especialidad","Estado"}, 0);
        for (Masajista m : lista) {
            model.addRow(new Object[]{m.getId(), m.getNombre(), m.getMatricula(), m.getTelefono(), m.getEspecialidad(), m.getEstado()});
        }
        table.setModel(model);
    }
}
