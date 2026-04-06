/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package codigo.ucompensar.edu.co;

import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

/**
 *
 * @author David
 */
public class Principal {

    //Timer
    static Timer timer = new Timer();
    static TimerTask tareaCierre;
    //Scanner
    static Scanner MiTeclado = new Scanner(System.in);
    //Variables
    static int clave = 2211, saldo = 1000, consignar, retirar, opcion, ID = 1141, verificacion = 0, i = 1;

    public static void main(String[] args) {
        try {
                
        //Inicio del timer
        reiniciarTimer();

        //Logica De Negocio
        System.out.println("Bienvenido a el banco");
        System.out.println("------------------------");
        
        //Verificacion de clave 
        if (contrasena(clave, i)) {
            System.out.println("Bienvenido al banco");
            
            //MENU PRINCIPAL 
            do {
                System.out.println("1.Consultar Saldo");
                System.out.println("2.Retirar Dinero");
                System.out.println("3.Consignar Dinero");
                System.out.println("4.Cambiar Clave");
                System.out.println("5.Salir");
                opcion = MiTeclado.nextInt();
                reiniciarTimer();
                
                //Aplicacion de switch case
                switch (opcion) {
                    case 1:
                        System.out.println("Su saldo es: " + saldo);
                        break;
                    case 2:
                        saldo = retirar(saldo, retirar);
                        break;
                    case 3:
                        saldo = consignar(saldo, consignar);
                        break;
                    case 4:
                        System.out.println("Ingrese su identificacion (ID): ");
                        if (identificacion(ID, i)) {
                            System.out.println("Ingrese una clave nueva: ");
                            clave = MiTeclado.nextInt();
                        }
                        break;
                    case 5:
                        System.out.println("Gracias por usar nuestro banco. Saliendo del programa....");
                        timer.cancel();
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Opicion invalida. Por favor ingrese de nuevo");
                }

            } while (opcion != 5);
            
        } 
        } catch (Exception e) {
            System.out.println("assdf");
        }
   
    }

    //Metodo Verificacion de la contraseña Valor Boolean 
    public static boolean contrasena(int clave, int i) {
        System.out.println("Digite La Clave");
        verificacion = MiTeclado.nextInt();
        reiniciarTimer();
        if (verificacion == clave) {
            return true;
        } else {
            while (i <= 3) {

                System.out.println("Clave Incorrecta, Vuelva A Digitar La Clave, Intento " + i + "/3");
                verificacion = MiTeclado.nextInt();
                if (verificacion == clave) {
                    return true;
                }
                i++;

            }
            System.out.println("Demasiados Intentos, Su Cuenta Ha Sido Bloqueada");
            return false;
        }
    }

    //Metodo de verificacion de la identificación 
    public static boolean identificacion(int ID, int i) {
        System.out.println("Digite su ID");
        verificacion = MiTeclado.nextInt();
        reiniciarTimer();
        if (verificacion == ID) {
            return true;
        } else {
            while (i <= 3) {

                System.out.println("ID Incorrecta, Vuelva a digitar la ID, Intento " + i + "/3");
                verificacion = MiTeclado.nextInt();
                reiniciarTimer();
                if (verificacion == ID) {
                    return true;
                }
                i++;

            }
            System.out.println("Demasiados Intentos, Su Cuenta Ha Sido Bloqueada");
            return false;
        }
    }

    public static int retirar(int saldo, int retirar) {
        System.out.println("Ingrese La Cantidad A Retirar: ");
        retirar = MiTeclado.nextInt();
        reiniciarTimer();
        if (retirar > saldo) {
            System.out.println("Saldo Insuficiente");
        } else {
            saldo -= retirar;
            System.out.println("Su saldo ahora es: " + saldo);

        }
        return (saldo);
    }

    public static int consignar(int saldo, int consignar) {
        System.out.println("Ingrese la cantidad a consignar: ");
        consignar = MiTeclado.nextInt();
        reiniciarTimer();
        if (consignar <= 0) {
            System.out.println("Consignacion Invalida, debe depositar un valor superior a 0");
        } else {
            saldo += consignar;
            System.out.println("Su saldo ahora es: " + saldo);

        }
        return (saldo);
    }

    public static void reiniciarTimer() {
        // Cancelamos la tarea anterior si existe
        if (tareaCierre != null) {
            tareaCierre.cancel();
        }

        // Creamos una nueva tarea
        tareaCierre = new TimerTask() {
            @Override
            public void run() {
                System.out.println("No hubo actividad en 1 minuto. Cerrando programa...");
                System.exit(0);
            }
        };

        // Programamos la tarea para dentro de 60 segundos
        timer.schedule(tareaCierre, 60_000);
    }
}
