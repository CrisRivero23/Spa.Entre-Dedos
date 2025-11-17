package vista;

import javax.swing.*;

public class MainFrame extends JFrame {
    private JDesktopPane desktop;

    public MainFrame() {
        initUI();
    }

    private void initUI() {
        setTitle("Spa Entre Dedos - Sistema");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        desktop = new JDesktopPane();
        setContentPane(desktop);

        createMenu();
    }

    private void createMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuRegistro = new JMenu("Registro");
        JMenuItem mCliente = new JMenuItem("Clientes");
        mCliente.addActionListener(e -> {
            ClienteInternalFrame cif = new ClienteInternalFrame();
            desktop.add(cif);
            cif.setVisible(true);
        });
        JMenuItem mSesion = new JMenuItem("Sesiones");
        mSesion.addActionListener(e -> {
            SesionInternalFrame sif = new SesionInternalFrame();
            desktop.add(sif);
            sif.setVisible(true);
        });
        JMenuItem mMasajista = new JMenuItem("Masajistas");
        mMasajista.addActionListener(e -> {
            MasajistaInternalFrame mif = new MasajistaInternalFrame();
            desktop.add(mif);
            mif.setVisible(true);
        });
        JMenuItem mTratamiento = new JMenuItem("Tratamientos");
        mTratamiento.addActionListener(e -> {
            TratamientoInternalFrame tif = new TratamientoInternalFrame();
            desktop.add(tif);
            tif.setVisible(true);
        });

        menuRegistro.add(mCliente);
        menuRegistro.add(mMasajista);
        menuRegistro.add(mTratamiento);
        menuRegistro.add(mSesion);

        JMenu menuSalir = new JMenu("Sistema");
        JMenuItem mSalir = new JMenuItem("Salir");
        mSalir.addActionListener(e -> System.exit(0));
        menuSalir.add(mSalir);

        menuBar.add(menuRegistro);
        menuBar.add(menuSalir);

        setJMenuBar(menuBar);
    }

    public static void mostrar() {
        SwingUtilities.invokeLater(() -> {
            MainFrame f = new MainFrame();
            f.setVisible(true);
        });
    }

    public static void main(String[] args) {
        MainFrame.mostrar();
    }
}
