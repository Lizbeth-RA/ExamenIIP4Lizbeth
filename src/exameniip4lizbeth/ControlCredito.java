package exameniip4lizbeth;

/**
 * Problema No. 4 - Calculadora de límite de crédito 
 * Lizbeth Rodriguez Avelar
 */
public class ControlCredito {
    //Declaración de los campos para la clase ControlCredito
    private int numeroDeCuenta;
    private double saldoInicial;
    private double cargos;
    private double credito;
    private double limiteCredito;
    
    //Declaracion de constructor
    public ControlCredito(int numeroDeCuenta, double saldoInicial, double cargos, double credito, double limiteCredito) {
        this.numeroDeCuenta = numeroDeCuenta;
        this.saldoInicial = saldoInicial;
        this.cargos = cargos;
        this.credito = credito;
        this.limiteCredito = limiteCredito;
    }
   
    //Metodo evaluarCredito, nos calcula el nuevo saldo para luego comprobar si excede el limite de credito del cliente o no
    //Despues envia el texto correspondiente al resultado dado.
    public String evaluarCredito(){
        double nuevoSaldo = saldoInicial + cargos - credito;
        
        //Retorna un String con el mensaje correspondiente a la condición
        return (nuevoSaldo > limiteCredito ? "\nEl cliente excedio el limite de credito." : "\nEl cliente no excedio el limite del credito.");
    }
    
}
