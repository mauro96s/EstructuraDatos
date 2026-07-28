package estructurasdatos;

public class ClienteModelo {
    
    private String nombre;
    private String cedula;

    public ClienteModelo(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void ver_datos() {
        System.out.println("Cedula: " + this.cedula + " | Nombre: " + this.nombre);
    }

    // Sobrescribimos equals para decirle a Java que dos clientes son "iguales"
    // si tienen la misma cedula, sin importar si ocupan distinto espacio en memoria.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        ClienteModelo otroCliente = (ClienteModelo) obj;
        return this.cedula.equals(otroCliente.cedula);
    }

    @Override
    public int hashCode() {
        return cedula.hashCode();
    }
}
