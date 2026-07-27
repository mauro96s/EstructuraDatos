package estructurasdatos;

import java.util.ArrayList;
import java.util.List;

public class Dinamico {

    private List<ClienteModelo> obj_listaClientes;

    public Dinamico() {
        this.obj_listaClientes = new ArrayList<>();
    }

    public int tamañoLista() {
        return obj_listaClientes.size();
    }
    
    public boolean esVacia(){
        return obj_listaClientes.isEmpty();
    }
    
    public void agregarCliente(ClienteModelo obj_cliente_nuevo) {
        this.obj_listaClientes.add(obj_cliente_nuevo);
    }
    
    public void agregarClientePosicion(int index, ClienteModelo obj_cliente_nuevo) {
        this.obj_listaClientes.add(index, obj_cliente_nuevo);
    }

    public void verInfo() {
        for (ClienteModelo obj_cliente : obj_listaClientes) {
            obj_cliente.ver_datos();
        }
    }

    
}
