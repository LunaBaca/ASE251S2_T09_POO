package formulario.controlador;

import formulario.modelo.Usuario;
import formulario.vista.FormularioView;
import formulario.vista.TablaView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.ArrayList;

public class FormularioController {
    private FormularioView vista;
    private ArrayList<Usuario> listaUsuarios;
    private DefaultTableModel modeloTabla;
    private int indiceUsuarioEditando = -1;
    private static final String ARCHIVO_DATOS = "usuarios.txt"; // <-- Nombre del archivo

    public FormularioController(FormularioView vista) {
        this.vista = vista;
        this.listaUsuarios = new ArrayList<>();
        String[] columnas = {"Nombre", "Edad", "Instituto", "Correo"};
        this.modeloTabla = new DefaultTableModel(columnas, 0);

        cargarUsuarios(); // <-- Cargar los datos al iniciar

        initController();
    }

    private void initController() {
        vista.btnEnviar.addActionListener(e -> registrarOActualizarUsuario());
        vista.btnMostrarDatos.addActionListener(e -> mostrarDatos());
    }

    private void registrarOActualizarUsuario() {
        try {
            String nombre = vista.txtNombre.getText();
            int edad = Integer.parseInt(vista.txtEdad.getText());
            String instituto = vista.txtInstituto.getText();
            String correo = vista.txtCorreo.getText();
            boolean acepta = vista.chkTerminos.isSelected();

            if (nombre.isEmpty() || instituto.isEmpty() || correo.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Todos los campos son obligatorios.");
                return;
            }

            if (!acepta) {
                JOptionPane.showMessageDialog(vista, "Debes aceptar los términos.");
                return;
            }

            if (indiceUsuarioEditando == -1) {
                // Modo: Registrar nuevo usuario
                Usuario usuario = new Usuario(nombre, edad, instituto, correo, acepta);
                listaUsuarios.add(usuario);
                JOptionPane.showMessageDialog(vista, "✅ Registro exitoso.");
            } else {
                // Modo: Actualizar usuario existente
                Usuario usuarioAEditar = listaUsuarios.get(indiceUsuarioEditando);
                usuarioAEditar.setNombre(nombre);
                usuarioAEditar.setEdad(edad);
                usuarioAEditar.setInstituto(instituto);
                usuarioAEditar.setCorreo(correo);
                usuarioAEditar.setAceptaTerminos(acepta);

                JOptionPane.showMessageDialog(vista, "✅ Usuario actualizado.");
                indiceUsuarioEditando = -1; // Resetear el modo de edición
                vista.btnEnviar.setText("Registrar"); // Restaurar el texto del botón
            }

            guardarUsuarios(); // <-- Guardar los cambios en el archivo

            // Limpiar los campos del formulario
            vista.txtNombre.setText("");
            vista.txtEdad.setText("");
            vista.txtInstituto.setText("");
            vista.txtCorreo.setText("");
            vista.chkTerminos.setSelected(false);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Edad inválida. Debe ser un número.");
        }
    }

    private void mostrarDatos() {
        // Limpiar el modelo de la tabla antes de volver a llenarlo para evitar duplicación
        modeloTabla.setRowCount(0);
        for (Usuario u : listaUsuarios) {
            Object[] fila = {u.getNombre(), u.getEdad(), u.getInstituto(), u.getCorreo()};
            modeloTabla.addRow(fila);
        }

        TablaView tablaView = new TablaView(modeloTabla);

        // Agregar los listeners a los botones de la nueva ventana
        tablaView.btnEliminar.addActionListener(e -> {
            int filaSeleccionada = tablaView.tablaUsuarios.getSelectedRow();
            if (filaSeleccionada != -1) {
                listaUsuarios.remove(filaSeleccionada);
                modeloTabla.removeRow(filaSeleccionada);
                guardarUsuarios(); // Guardar los cambios al eliminar
                JOptionPane.showMessageDialog(tablaView, "Usuario eliminado.");
            } else {
                JOptionPane.showMessageDialog(tablaView, "Seleccione una fila para eliminar.");
            }
        });

        tablaView.btnEditar.addActionListener(e -> {
            int filaSeleccionada = tablaView.tablaUsuarios.getSelectedRow();
            if (filaSeleccionada != -1) {
                Usuario usuarioAEditar = listaUsuarios.get(filaSeleccionada);
                vista.txtNombre.setText(usuarioAEditar.getNombre());
                vista.txtEdad.setText(String.valueOf(usuarioAEditar.getEdad()));
                vista.txtInstituto.setText(usuarioAEditar.getInstituto());
                vista.txtCorreo.setText(usuarioAEditar.getCorreo());
                vista.chkTerminos.setSelected(usuarioAEditar.isAceptaTerminos());

                indiceUsuarioEditando = filaSeleccionada;
                vista.btnEnviar.setText("Guardar Cambios");

                tablaView.dispose();
            } else {
                JOptionPane.showMessageDialog(tablaView, "Seleccione una fila para editar.");
            }
        });

        tablaView.setVisible(true);
    }

    // --- Métodos para Persistencia de Datos ---

    private void guardarUsuarios() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_DATOS))) {
            for (Usuario u : listaUsuarios) {
                writer.println(u.getNombre() + "," + u.getEdad() + "," + u.getInstituto() + "," + u.getCorreo() + "," + u.isAceptaTerminos());
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(vista, "Error al guardar los datos: " + e.getMessage());
        }
    }

    private void cargarUsuarios() {
        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO_DATOS))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 5) {
                    String nombre = datos[0];
                    int edad = Integer.parseInt(datos[1]);
                    String instituto = datos[2];
                    String correo = datos[3];
                    boolean acepta = Boolean.parseBoolean(datos[4]);
                    Usuario usuario = new Usuario(nombre, edad, instituto, correo, acepta);
                    listaUsuarios.add(usuario);
                }
            }
        } catch (FileNotFoundException e) {
            // No hacer nada si el archivo no existe, simplemente se creará al guardar el primer usuario.
        } catch (IOException e) {
            JOptionPane.showMessageDialog(vista, "Error al cargar los datos: " + e.getMessage());
        }
    }
}