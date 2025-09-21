package formulario;

import formulario.vista.FormularioView;
import formulario.controlador.FormularioController;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            FormularioView vista = new FormularioView();
            FormularioController controlador = new FormularioController(vista); // La carga de datos ocurre aquí
            vista.setVisible(true);
        });
    }
}