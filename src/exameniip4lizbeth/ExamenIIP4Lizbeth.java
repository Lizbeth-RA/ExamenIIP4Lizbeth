package exameniip4lizbeth;

import java.util.Scanner;

/**
 * Problema No. 4 - Calculadora de límite de crédito 
 * Lizbeth Rodriguez Avelar
 */
public class ExamenIIP4Lizbeth {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Declaración de un objeto de tipo scanner.
        Scanner scanner = new Scanner(System.in);
            
        //centinela para controlar el bucle.
        int bandera = 1;  
        int numeroDeCuenta; 
        double saldoInicial; 
        double cargos; 
        double credito; 
        double limiteCredito;
        
        //Ciclo de registro e información.
        do{
            System.out.println("\n###### CALCULADORA DE LIMITE DE CREDITO ######");
            System.out.print("No. de cuenta: ");
            numeroDeCuenta = scanner.nextInt();
            System.out.print("Saldo Inicial: ");
            saldoInicial = scanner.nextDouble();
            System.out.print("Cargos del mes: ");
            cargos = scanner.nextDouble();
            System.out.print("Credito del mes: ");
            credito = scanner.nextDouble();
            System.out.print("Limite de credito: ");
            limiteCredito = scanner.nextDouble();
            
            //Se crea el objeto con los datos pedidos anteriormente.
            ControlCredito control = new ControlCredito(numeroDeCuenta,saldoInicial,cargos,credito,limiteCredito);
            
            //Registra los datos para enviarlos al evaluador de credito.
            System.out.println(control.evaluarCredito());
            
            //Cambia el valor de la bandera.
            System.out.print("\n(1) para continuar, (2) para salir: ");
            bandera = scanner.nextInt();
        }while (bandera == 1);
        
        System.out.println("\nFIN DEL PROGRAMA...");
        
        //Finaliza el programa.
        System.exit(0);
    }
    
}
