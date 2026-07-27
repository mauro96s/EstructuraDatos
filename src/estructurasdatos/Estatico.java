package estructurasdatos;

public class Estatico {
    
    public static String[] lista_nombres;

    public Estatico() {
        Estatico.lista_nombres = new String[3];
    }
    
    public static void imprimir_datos(){
        for (int i = 0; i < Estatico.lista_nombres.length; i++) {
            System.out.println("Dato cliente: " + Estatico.lista_nombres[i]);
        }
    }
    
    public static void crearArreglo_estatico(){
        Estatico.lista_nombres = new String[3];
        Estatico.lista_nombres[0] = "NELSON";
        Estatico.lista_nombres[1] = "PEDRO";
        Estatico.lista_nombres[2] = "MARIO";
        //EstructurasDatos.listaNombre_clientes[3] = "MARIO";
        System.out.println("Se creo el array exitosamente.");
    }
}
