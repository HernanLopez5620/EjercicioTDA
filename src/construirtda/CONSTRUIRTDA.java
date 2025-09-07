
package construirtda;
import java.util.Scanner;
import construirtda.Empaquetadora;
import construirtda.paquete;


public class CONSTRUIRTDA {
    
    public static void main(String[] args) {
          Scanner leer = new Scanner(System.in);
        String tipoProducto;
        int capacidad;
        
        while (true) {
            System.out.println("\n--- Maquina Empaquetadora Automatica ---");
            System.out.println("Qué va a empaquetar?");
            System.out.println("1) Cervezas (six-pack )");
            System.out.println("2) Dulces (paquete de 10)");
            System.out.print("Ingrese el número de su opción ");
            System.out.println("Ingrese "+"0"+" si desea salir");

            if (!leer.hasNextInt()) {
                System.out.println("Entrada no válida. Saliendo del programa.");
                leer.close();
                return;
            }
            int opcion = leer.nextInt();
            leer.nextLine(); 

            if (opcion == 0) {
                System.out.println("Proceso finalizado. ¡Hasta la próxima!");
                break; 
            } else if (opcion == 1) {
                tipoProducto = "cerveza";
                capacidad = 6;
            } else if (opcion == 2) {
                tipoProducto = "dulce";
                capacidad = 10;
            } else {
                System.out.println("Opción no válida. Por favor, intente de nuevo.");
                continue; 
            }

            Empaquetadora empaq = new Empaquetadora(capacidad);
            int contadorPaquetes = 0;

            System.out.println(" Simulación de empaquetado de " + tipoProducto + "s.");
            System.out.println("Ingrese el sabor o tipo (escriba 'salir' para finalizar este proceso):");

            while (true) {
                System.out.print("Ingrese " + tipoProducto + " #" + (empaq.getCantidad() + 1) + ": ");
                String elemento = leer.nextLine();

                if (elemento.equalsIgnoreCase("salir")) {
                    System.out.println("Finalizando proceso de empaquetado de " + tipoProducto + "s.");
                    break; 
                }

                empaq.agregarElemento(elemento);

                if (empaq.estaLleno()) {
                    contadorPaquetes++;
                    paquete p = empaq.empaquetar();
                    System.out.println(" Paquete #" + contadorPaquetes + " de " + tipoProducto + "s listo: " + p + " <<<\n");
                }
            }
            
            // Resumen final de la simulación.
            System.out.println("     RESUMEN DE LA SIMULACIÓN   ");
            System.out.println("Paquetes completos: " + contadorPaquetes);
            if (empaq.tieneRestantes()) {
                System.out.println("Quedaron " + tipoProducto + "s sueltos: " + empaq.getRestantes());
            } else {
                System.out.println("No quedaron " + tipoProducto + "s sueltos.");
            }
        }
        
        leer.close();
    }
    }
    
               
        
        
       
    

