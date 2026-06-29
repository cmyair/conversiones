//Breve descripcion en comentarios al final del codigo, By: Yair Martinez

import java.util.*;
import javax.swing.JOptionPane;

public class menu_converciones {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int option;
        double valor, resultado;

        do {
            System.out.println("--------Menú de Conversiones-----");
            System.out.println("1. Metros a centímetros");
            System.out.println("2. Kilogramos a gramos");
            System.out.println("3. Dólares a córdobas");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            option = sc.nextInt();

            switch (option) {
                case 1 : {
                    System.out.print("Ingrese el valor en metros: ");
                    valor = sc.nextDouble();
                    resultado = valor * 100;
                    JOptionPane.showMessageDialog(null, valor + " metros son " + resultado + " centímetros.");
                    break;
                }
                case 2 : {
                    System.out.print("Ingrese el valor en kilogramos: ");
                    valor = sc.nextDouble();
                    resultado = valor * 1000;
                    JOptionPane.showMessageDialog(null, valor + " kilogramos son " + resultado + " gramos.");
                    break;
                }
                case 3 : {
                    System.out.print("Ingrese el valor en dólares: ");
                    valor = sc.nextDouble();
                    resultado = valor * 36.50; // Suponiendo una tasa de cambio de 1 dólar = 36.50 córdobas
                    JOptionPane.showMessageDialog(null, valor + " dólares son " + resultado + " córdobas.");
                    break;
                }
                case 4 : JOptionPane.showMessageDialog(null, "Saliendo del programa.");
                    break;

                default : JOptionPane.showMessageDialog(null, "Opción no válida. Intente de nuevo.");
            }
        } while (option != 4);
        sc.close();
    }
    

}


//Este programa es un menú de conversiones que permite al usuario convertir metros a centímetros
//kilogramos a gramos y dólares a córdobas
// El programa utiliza un bucle do-while para mostrar el menú repetidamente hasta que el usuario decida salir
// Cada opción del menú solicita al usuario que ingrese un valor, realiza la conversión correspondiente 
// Y muestra el resultado utilizando un cuadro de diálogo.