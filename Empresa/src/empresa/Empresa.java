/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empresa;
import java.util.Scanner;
/**
 *
 * @author Usuario
 */
public class Empresa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ControladorTrabajador ctrl = new ControladorTrabajador();

        int op;

        do {
            System.out.println("\n1. Registrar");
            System.out.println("2. Mostrar lista");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            op = sc.nextInt();
            sc.nextLine();

            switch(op){
                case 1:
                    Trabajador t = new Trabajador();

                    while(true){
                        try{
                            System.out.print("Nombre: ");
                            t.setNombre(sc.nextLine());
                            break;
                        }catch(Exception e){
                            System.out.println(e.getMessage());
                        }
                    }

                    while(true){
                        try{
                            System.out.print("Tipo documento (DNI o RT): ");
                            t.setTipoDocumento(sc.nextLine());
                            break;
                        }catch(Exception e){
                            System.out.println(e.getMessage());
                        }
                    }

                    while(true){
                        try{
                            System.out.print("Numero documento: ");
                            t.setNumeroDocumento(sc.nextLine());
                            break;
                        }catch(Exception e){
                            System.out.println(e.getMessage());
                        }
                    }

                    while(true){
                        try{
                            System.out.print("Regimen (728 o LOCACION): ");
                            t.setRegimen(sc.nextLine());
                            break;
                        }catch(Exception e){
                            System.out.println(e.getMessage());
                        }
                    }

                    while(true){
                        try{
                            System.out.print("Tipo pension (ONP, INTEGRA, PRIMA, HABITAT): ");
                            t.setTipoPension(sc.nextLine());
                            break;
                        }catch(Exception e){
                            System.out.println(e.getMessage());
                        }
                    }

                    System.out.print("¿Tiene hijos? (1.Si 2.No): ");
                    int h = sc.nextInt();
                    sc.nextLine();
                    t.setTieneHijos(h == 1);

                    System.out.print("¿Bono nocturno? (1.Si 2.No): ");
                    int b = sc.nextInt();
                    sc.nextLine();
                    t.setBonoNocturno(b == 1);

                    ctrl.agregar(t);
                    System.out.println("Registrado correctamente");
                    break;

                case 2:
                    ctrl.mostrar();
                    break;

                case 0:
                    System.out.println("Fin del programa");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while(op != 0);
    }
    
}
