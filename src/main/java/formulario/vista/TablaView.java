package formulario.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TablaView extends JFrame {

    public JTable tablaUsuarios;
    public JButton btnEliminar; // Nuevo botón
    public JButton btnEditar; // Nuevo botón

    public TablaView(DefaultTableModel modeloTabla) {
        setTitle("📋 Datos de Usuarios Registrados");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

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
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel panelContenedorTabla = new JPanel(new BorderLayout());
        panelContenedorTabla.setBackground(Color.WHITE);
        panelContenedorTabla.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        tablaUsuarios = new JTable(modeloTabla);
        tablaUsuarios.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaUsuarios.setRowHeight(25);
        tablaUsuarios.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        tablaUsuarios.getTableHeader().setBackground(new Color(230, 230, 230));
        tablaUsuarios.getTableHeader().setForeground(Color.BLACK);
        tablaUsuarios.getTableHeader().setReorderingAllowed(false);
        tablaUsuarios.setGridColor(new Color(220, 220, 220));
        tablaUsuarios.setShowGrid(true);

        JScrollPane scrollPane = new JScrollPane(tablaUsuarios);
        scrollPane.getViewport().setBackground(Color.WHITE);
        panelContenedorTabla.add(scrollPane, BorderLayout.CENTER);

        // Panel para los botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBotones.setOpaque(false); // Hacer el panel de botones transparente para ver el fondo degradado

        btnEliminar = new JButton("Eliminar Seleccionado");
        btnEliminar.setBackground(new Color(220, 53, 69)); // Rojo
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFont(new Font("Segoe UI", Font.BOLD, 16));

        btnEditar = new JButton("Editar Seleccionado");
        btnEditar.setBackground(new Color(255, 193, 7)); // Amarillo
        btnEditar.setForeground(Color.BLACK);
        btnEditar.setFont(new Font("Segoe UI", Font.BOLD, 16));

        panelBotones.add(btnEliminar);
        panelBotones.add(btnEditar);

        panelPrincipal.add(panelContenedorTabla, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH); // Añadir panel de botones al sur

        add(panelPrincipal);
    }
}