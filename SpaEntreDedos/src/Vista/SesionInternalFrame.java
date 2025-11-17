package vista;

import modelo.SesionTurno;
import persistencia.SesionData;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class SesionInternalFrame extends JInternalFrame {
    private JTextField tfInicio, tfFin, tfIdCliente, tfIdMasajista, tfIdConsultorio;
    private SesionData sesionData;
    private JTable table;
    private DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public SesionInternalFrame() {
        super("Gestión de Sesiones", true, true, true, true);
        setSize(800, 420);
        sesionData = new SesionData();
        initComponents();
        cargarTabla();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel form = new JPanel(new GridLayout(5,2,6,6));

        form.add(new JLabel("Inicio (YYYY-MM-DD HH:mm):"));
        tfInicio = new JTextField(); form.add(tfInicio);

        form.add(new JLabel("Fin (YYYY-MM-DD HH:mm):"));
        tfFin = new JTextField(); form.add(tfFin);

        form.add(new JLabel("ID Cliente:"));
        tfIdCliente = new JTextField(); form.add(tfIdCliente);

        form.add(new JLabel("ID Masajista:"));
        tfIdMasajista = new JTextField(); form.add(tfIdMasajista);

        form.add(new JLabel("ID Consultorio:"));
        tfIdConsultorio = new JTextField(); form.add(tfIdConsultorio);

        JButton btnAgregar = new JButton("Agregar Sesión");
        btnAgregar.addActionListener(e -> agregarSesion());
        JButton btnRefrescar = new JButton("Refrescar");
        btnRefrescar.addActionListener(e -> cargarTabla());

        JPanel botones = new JPanel();
        botones.add(btnAgregar);
        botones.add(btnRefrescar);

        panel.add(form, BorderLayout.NORTH);
        panel.add(botones, BorderLayout.CENTER);

        table = new JTable();
        panel.add(new JScrollPane(table), BorderLayout.SOUTH);

        add(panel);
    }

    private void agregarSesion() {
        try {
            LocalDateTime inicio = LocalDateTime.parse(tfInicio.getText().trim(), fmt);
            LocalDateTime fin = tfFin.getText().trim().isEmpty() ? null : LocalDateTime.parse(tfFin.getText().trim(), fmt);
            Integer idCli = tfIdCliente.getText().trim().isEmpty() ? null : Integer.parseInt(tfIdCliente.getText().trim());
            Integer idMas = tfIdMasajista.getText().trim().isEmpty() ? null : Integer.parseInt(tfIdMasajista.getText().trim());
            Integer idCons = tfIdConsultorio.getText().trim().isEmpty() ? null : Integer.parseInt(tfIdConsultorio.getText().trim());

            SesionTurno s = new SesionTurno();
            s.setFechaHoraInicio(inicio);
            s.setFechaHoraFin(fin);
            s.setIdCliente(idCli);
            s.setIdMasajista(idMas);
            s.setIdConsultorio(idCons);
            s.setEstado("confirmada");

            sesionData.insertar(s);
            JOptionPane.showMessageDialog(this, "Sesión creada ID: " + s.getId());
            cargarTabla();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error creando sesión: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarTabla() {
        List<SesionTurno> lista = sesionData.listarTodos();
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID","Inicio","Fin","ClienteID","MasajistaID","ConsultorioID","Estado"}, 0);
        for (SesionTurno s : lista) {
            model.addRow(new Object[]{
                s.getId(),
                s.getFechaHoraInicio() == null ? "" : s.getFechaHoraInicio().format(fmt),
                s.getFechaHoraFin() == null ? "" : s.getFechaHoraFin().format(fmt),
                s.getIdCliente(), s.getIdMasajista(), s.getIdConsultorio(), s.getEstado()
            });
        }
        table.setModel(model);
    }
}
