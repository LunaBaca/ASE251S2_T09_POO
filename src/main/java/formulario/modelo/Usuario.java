package formulario.modelo;

public class Usuario {
    private String nombre;
    private int edad;
    private String instituto;
    private String correo;
    private boolean aceptaTerminos;

    public Usuario(String nombre, int edad, String instituto, String correo, boolean aceptaTerminos) {
        this.nombre = nombre;
        this.edad = edad;
        this.instituto = instituto;
        this.correo = correo;
        this.aceptaTerminos = aceptaTerminos;
    }

    // Getters
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getInstituto() { return instituto; }
    public String getCorreo() { return correo; }
    public boolean isAceptaTerminos() { return aceptaTerminos; }

    // Setters (AGREGAR ESTOS MÉTODOS)
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setInstituto(String instituto) { this.instituto = instituto; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setAceptaTerminos(boolean aceptaTerminos) { this.aceptaTerminos = aceptaTerminos; }
}