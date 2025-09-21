package formulario.vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FormularioView extends JFrame {
    public JTextField txtNombre;
    public JTextField txtEdad;
    public JTextField txtInstituto;
    public JTextField txtCorreo;
    public JCheckBox chkTerminos;
    public JButton btnEnviar;
    public JButton btnMostrarDatos; // Nuevo componente

    public FormularioView() {
        setTitle("📋 Formulario de Registro");
        setSize(700, 550); // Reducido el tamaño ya que no hay área de texto de registros
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(46, 80, 119),
                        0, getHeight(), new Color(121, 215, 190)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panelPrincipal.setLayout(new GridBagLayout());
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setPreferredSize(new Dimension(600, 450));
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(30, 40, 30, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 5, 10, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font fuente = new Font("Segoe UI", Font.PLAIN, 18);

        txtNombre = crearCampoTexto(350, 35);
        txtEdad = crearCampoTexto(150, 35);
        txtInstituto = crearCampoTexto(350, 35);
        txtCorreo = crearCampoTexto(350, 35);

        JLabel lblNombre = new JLabel("Nombre:"); lblNombre.setFont(fuente);
        JLabel lblEdad = new JLabel("Edad:"); lblEdad.setFont(fuente);
        JLabel lblInstituto = new JLabel("Instituto:"); lblInstituto.setFont(fuente);
        JLabel lblCorreo = new JLabel("Correo:"); lblCorreo.setFont(fuente);
        JLabel lblTerminos = new JLabel("Acepto términos:"); lblTerminos.setFont(fuente);

        chkTerminos = new JCheckBox();
        chkTerminos.setBackground(Color.WHITE);

        btnEnviar = new JButton("Registrar");
        btnEnviar.setBackground(new Color(0, 123, 255));
        btnEnviar.setForeground(Color.WHITE);
        btnEnviar.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnEnviar.setPreferredSize(new Dimension(200, 50));

        // Nuevo botón para mostrar datos
        btnMostrarDatos = new JButton("Mostrar Datos");
        btnMostrarDatos.setBackground(new Color(40, 167, 69)); // Color verde
        btnMostrarDatos.setForeground(Color.WHITE);
        btnMostrarDatos.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnMostrarDatos.setPreferredSize(new Dimension(200, 50));

        // Agregar componentes al panel
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST; panelFormulario.add(lblNombre, gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.gridwidth = 2; panelFormulario.add(txtNombre, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.WEST; panelFormulario.add(lblEdad, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 2; panelFormulario.add(txtEdad, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.WEST; panelFormulario.add(lblInstituto, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.gridwidth = 2; panelFormulario.add(txtInstituto, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.WEST; panelFormulario.add(lblCorreo, gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.gridwidth = 2; panelFormulario.add(txtCorreo, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 4; gbc.anchor = GridBagConstraints.WEST; panelFormulario.add(lblTerminos, gbc);
        gbc.gridx = 1; gbc.gridy = 4; gbc.anchor = GridBagConstraints.WEST; panelFormulario.add(chkTerminos, gbc);

        // Sección de botones, uno al lado del otro
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        panelFormulario.add(btnEnviar, gbc);

        gbc.gridx = 1; gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.CENTER;
        panelFormulario.add(btnMostrarDatos, gbc);

        panelPrincipal.add(panelFormulario);
        add(panelPrincipal);
    }

    private JTextField crearCampoTexto(int ancho, int alto) {
        JTextField campo = new JTextField();
        campo.setPreferredSize(new Dimension(ancho, alto));
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        return campo;
    }
}