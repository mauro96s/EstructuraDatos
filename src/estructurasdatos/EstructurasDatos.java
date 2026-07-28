package estructurasdatos;

import java.util.Scanner;

public class EstructurasDatos {
    
    public static void main(String[] args) {
        Scanner objTeclado = new Scanner(System.in);
        Dinamico objLista = new Dinamico();
        
        System.out.println("------ ARREGLOS DINAMICOS ------");
        
        // 1. add(elemento)
        System.out.println("\n--> 1. add(elemento)");
        System.out.println("Vamos a agregar el primer cliente.");
        System.out.print("Escriba el nombre: ");
        String nombre1 = objTeclado.next();
        System.out.print("Escriba la cedula: ");
        String cedula1 = objTeclado.next();
        ClienteModelo c1 = new ClienteModelo(nombre1, cedula1);
        
        System.out.println("\nVamos a agregar el segundo cliente.");
        System.out.print("Escriba el nombre: ");
        String nombre2 = objTeclado.next();
        System.out.print("Escriba la cedula: ");
        String cedula2 = objTeclado.next();
        ClienteModelo c2 = new ClienteModelo(nombre2, cedula2);
        
        objLista.agregarCliente(c1);
        objLista.agregarCliente(c2);
        System.out.println("\nLista actual:");
        objLista.verInfo();
        
        // 2. size() y isEmpty()
        System.out.println("\n--> 2. size() y isEmpty()");
        System.out.println("Total de clientes: " + objLista.obtenerNumeroElementos());
        System.out.println("Esta vacia?: " + objLista.esVacia());
        
        // 3. add(indice, elemento)
        System.out.println("\n--> 3. add(indice, elemento)");
        System.out.println("Vamos a insertar un cliente en la posicion 1 (en medio).");
        System.out.print("Escriba el nombre: ");
        String nombre3 = objTeclado.next();
        System.out.print("Escriba la cedula: ");
        String cedula3 = objTeclado.next();
        ClienteModelo c3 = new ClienteModelo(nombre3, cedula3);
        
        objLista.agregarClientePosicion(1, c3); 
        System.out.println("\nLista actual despues de insertar:");
        objLista.verInfo();
        
        // 4. get(indice)
        System.out.println("\n--> 4. get(indice)");
        System.out.print("Cliente que quedo en la posicion 1: ");
        objLista.obtenerClientePorIndice(1).ver_datos();
        
        // 5. contains(elemento) y indexOf(elemento)
        System.out.println("\n--> 5. contains(elemento) y indexOf(elemento)");
        System.out.println("Vamos a buscar un cliente por su cedula.");
        System.out.print("Escriba la cedula a buscar: ");
        String cedulaBusqueda = objTeclado.next();
        
        // Creamos un cliente "temporal" solo con la cedula para buscarlo (funciona gracias al equals!)
        ClienteModelo clienteABuscar = new ClienteModelo("", cedulaBusqueda);
        
        System.out.println("Existe el cliente en la lista?: " + objLista.existeCliente(clienteABuscar));
        System.out.println("Posicion del cliente: " + objLista.posicionDeCliente(clienteABuscar));
        
        // 6. set(indice, elemento)
        System.out.println("\n--> 6. set(indice, elemento)");
        System.out.println("Vamos a modificar un cliente.");
        System.out.print("Escriba la posicion numerica a modificar: ");
        int posModificar = objTeclado.nextInt();
        System.out.print("Escriba el NUEVO nombre: ");
        String nombreNuevo = objTeclado.next();
        System.out.print("Escriba la NUEVA cedula: ");
        String cedulaNueva = objTeclado.next();
        ClienteModelo cNuevo = new ClienteModelo(nombreNuevo, cedulaNueva);
        
        objLista.modificarCliente(posModificar, cNuevo);
        System.out.println("\nLista actual despues de modificar:");
        objLista.verInfo();
        
        // 7. remove(indice)
        System.out.println("\n--> 7. remove(indice)");
        System.out.print("Escriba la posicion numerica del cliente que desea eliminar: ");
        int posEliminar = objTeclado.nextInt();
        objLista.eliminarPorPosicion(posEliminar); 
        System.out.println("\nLista actual despues de eliminar por posicion:");
        objLista.verInfo();
        
        // 8. remove(elemento)
        System.out.println("\n--> 8. remove(elemento)");
        System.out.println("Vamos a eliminar un cliente buscandolo directamente por su cedula.");
        System.out.print("Escriba la cedula del cliente a eliminar: ");
        String cedulaEliminar = objTeclado.next();
        
        // Creamos un cliente temporal solo para la eliminacion
        ClienteModelo clienteAEliminar = new ClienteModelo("", cedulaEliminar);
        objLista.eliminarPorObjeto(clienteAEliminar);
        
        System.out.println("\nLista actual despues de eliminar por objeto:");
        objLista.verInfo();
        
        // 9. toArray()
        System.out.println("\n--> 9. toArray()");
        ClienteModelo[] arreglo = objLista.convertirAArreglo();
        System.out.println("Longitud del array normal devuelto: " + arreglo.length);
        System.out.println("Imprimiendo los datos del array normal:");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print("  Array[" + i + "] -> ");
            arreglo[i].ver_datos();
        }
        
        // 10. clear()
        System.out.println("\n--> 10. clear()");
        System.out.println("Vaciando toda la lista...");
        objLista.vaciarLista();
        System.out.println("Total de clientes despues del clear: " + objLista.obtenerNumeroElementos());
        
        // Ejecutamos lo estatico al final
        System.out.println("\n------ ARREGLOS ESTATICOS ------\n");
        Estatico.crearArreglo_estatico();
        Estatico.imprimir_datos();
        
        objTeclado.close();
    }
}
