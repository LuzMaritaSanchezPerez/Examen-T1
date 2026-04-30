/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresa;
import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class ControladorTrabajador {
    private ArrayList<Trabajador> lista = new ArrayList<>();

    public void agregar(Trabajador t){
        lista.add(t);
    }

    public void mostrar(){
        if(lista.size() == 0){
            System.out.println("No hay trabajadores registrados");
        } else {
            for(int i = 0; i < lista.size(); i++){
                System.out.println(lista.get(i).verDatos());
                System.out.println("************************");
            }
        }
    }
}
