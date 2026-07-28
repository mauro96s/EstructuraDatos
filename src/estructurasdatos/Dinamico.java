package estructurasdatos;

import java.util.ArrayList;
import java.util.List;

public class Dinamico {

    private List<ClienteModelo> objListaClientes;

    public Dinamico() {
        this.objListaClientes = new ArrayList<>();
    }
    
    // size(): Devuelve la cantidad de elementos que tiene la lista actualmente
    public int obtenerNumeroElementos() {
        return objListaClientes.size();
    }
    
    // isEmpty(): Verifica si la lista no tiene ningun elemento. Devuelve true o false
    public boolean esVacia(){
        return objListaClientes.isEmpty();
    }
    
    // add(elemento): Agrega un nuevo elemento al final de la lista
    public void agregarCliente(ClienteModelo objCliente) {
        this.objListaClientes.add(objCliente);
    }
    
    // add(indice, elemento): Inserta un elemento en una posicion especifica, moviendo los demas
    public void agregarClientePosicion(int index, ClienteModelo objCliente) {
        this.objListaClientes.add(index, objCliente);
    }

    // metodo para ver los elementos de la lista
    public void verInfo() {
        for (ClienteModelo objCliente : objListaClientes) {
            objCliente.ver_datos();
        }
    }
    
    // get(indice): Obtiene el elemento en una posicion
    public ClienteModelo obtenerClientePorIndice(int index) {
        // Siempre es bueno validar que la posicion exista
        if (index >= 0 && index < objListaClientes.size()) {
            return objListaClientes.get(index);
        }
        System.out.println("Indice fuera de rango.");
        return null; 
    }
    
    // contains(elemento): Comprueba si un elemento especifico existe dentro de la lista
    public boolean existeCliente(ClienteModelo objCliente) {
        // Funciona buscando por cedula gracias a que sobrescribimos equals() en ClienteModelo
        return objListaClientes.contains(objCliente);
    }
    
    // indexOf(elemento): Devuelve la posicion numerica del cliente
    public int posicionDeCliente(ClienteModelo cliente) {
        // Busca por cedula gracias al equals() y retorna -1 si no lo encuentra
        return objListaClientes.indexOf(cliente);
    }
    
    // set(indice, elemento): Reemplaza un elemento
    public void modificarCliente(int index, ClienteModelo nuevoCliente) {
        if (index >= 0 && index < objListaClientes.size()) {
            objListaClientes.set(index, nuevoCliente);
            System.out.println("Cliente modificado correctamente.");
        } else {
            System.out.println("No se puede modificar, el indice no existe.");
        }
    }

    // remove(indice): Elimina por posicion
    public void eliminarPorPosicion(int index) {
        if (index >= 0 && index < objListaClientes.size()) {
            objListaClientes.remove(index);
            System.out.println("Cliente eliminado por posicion.");
        } else {
            System.out.println("Indice fuera de rango.");
        }
    }
    
    // remove(elemento): Elimina buscandolo directamente
    public void eliminarPorObjeto(ClienteModelo cliente) {
        // Gracias al equals(), busca al cliente que tenga la misma cedula y lo elimina.
        // remove() devuelve true si lo logro eliminar, false si no existia
        boolean eliminado = objListaClientes.remove(cliente);
        if (eliminado) {
            System.out.println("Cliente eliminado correctamente.");
        } else {
            System.out.println("No se pudo eliminar porque no se encontro el cliente.");
        }
    }
    
    // clear(): Vacia toda la lista
    public void vaciarLista() {
        objListaClientes.clear();
        System.out.println("La lista ha sido vaciada por completo.");
    }
    
    // toArray(): Convierte la lista en un array normal
    public ClienteModelo[] convertirAArreglo() {
        return objListaClientes.toArray(new ClienteModelo[0]);
    }

}
