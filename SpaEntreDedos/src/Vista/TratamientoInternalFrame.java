package vista;

import modelo.Tratamiento;
import persistencia.TratamientoData;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TratamientoInternalFrame extends JInternalFrame {
    private JTextField tfNombre, tfTipo, tfDuracion, tfCosto;
    private TratamientoData tratamientoData;
    private JTable table;

    public TratamientoInternalFrame() {
        super("Gestión de Tratamientos", true, true, true, true);
        setSize(700, 380);
        tratamientoData = new TratamientoData();
        initComponents();
        cargarTabla();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel form = new JPanel(new GridLayout(5,2,5,5));

        form.add(new JLabel("Nombre:"));
        tfNombre = new JTextField(); form.add(tfNombre);

        form.add(new JLabel("Tipo:"));
        tfTipo = new JTextField(); form.add(tfTipo);

        form.add(new JLabel("Duración (min):"));
        tfDuracion = new JTextField(); form.add(tfDuracion);

        form.add(new JLabel("Costo ($):"));
        tfCosto = new JTextField(); form.add(tfCosto);

        JButton btnAgregar = new JButton("Guardar");
        btnAgregar.addActionListener(e -> agregarTratamiento());
        JButton btnBaja = new JButton("Baja Lógica");
        btnBaja.addActionListener(e -> bajaTratamiento());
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

    private void agregarTratamiento() {
        try {
            Tratamiento t = new Tratamiento();
            t.setNombre(tfNombre.getText().trim());
            t.setTipo(tfTipo.getText().trim());
            t.setDuracionMin(Integer.parseInt(tfDuracion.getText().trim()));
            t.setCosto(Double.parseDouble(tfCosto.getText().trim()));
            t.setEstado("activo");
            tratamientoData.insertar(t);
            JOptionPane.showMessageDialog(this, "Tratamiento guardado con ID: " + t.getId());
            limpiarForm();
            cargarTabla();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Duración o costo invalido.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void bajaTratamiento() {
        String id = JOptionPane.showInputDialog(this, "Ingrese ID de tratamiento a dar de baja:");
        if (id != null && !id.trim().isEmpty()) {
            try {
                tratamientoData.bajaLogica(Integer.parseInt(id.trim()));
                JOptionPane.showMessageDialog(this, "Baja logica realizada.");
                cargarTabla();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en baja: " + ex.getMessage());
            }
        }
    }

    private void limpiarForm() {
        tfNombre.setText("");
        tfTipo.setText("");
        tfDuracion.setText("");
        tfCosto.setText("");
    }

    private void cargarTabla() {
        List<Tratamiento> lista = tratamientoData.listarActivos();
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Nombre","Tipo","Duración","Costo","Estado"}, 0);
        for (Tratamiento t : lista) {
            model.addRow(new Object[]{t.getId(), t.getNombre(), t.getTipo(), t.getDuracionMin(), t.getCosto(), t.getEstado()});
        }
        table.setModel(model);
    }
}
