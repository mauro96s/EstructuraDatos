package estructurasdatos;

import java.util.Scanner;

public class EstructurasDatos {
    
    // se crea el metodo constructor de la clase
    public static void main(String[] args) {
        // todo lo dinamico
        System.out.println("------ARREGLOS DINAMICOS------");
        Scanner obj_teclado = new Scanner(System.in);
        System.out.print("Escriba el nombre: ");
        String nombre = obj_teclado.next();
        System.out.print("Escriba la cedula: ");
        String cedula = obj_teclado.next();
        
        ClienteModelo obj_cliente = new ClienteModelo(nombre, cedula);
        
        Dinamico objLista = new Dinamico();
        objLista.agregarCliente(obj_cliente);
        objLista.verInfo();
        
        System.out.println("Buscar cliente");
        System.out.println("Escriba la cedula");
        cedula = obj_teclado.next();
        
        //todo lo estatico
        System.out.println("\n------ARREGLOS ESTATICOS------");
        Estatico.crearArreglo_estatico();
        Estatico.imprimir_datos();
        
    }
    
    
    
}
