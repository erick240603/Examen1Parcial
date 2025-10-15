package mx.edu.itses.electricidad.ybee.examen1erparcial;

public class Examen1erParcial {

    public static void main(String[] args) {
        System.out.println("PRUEBA DE TARJETA DE CREDITO ");

        TarjetaCredito tc = new TarjetaCredito(-500.0); 
        
        tc.depositar(1000.0); 
        
        System.out.println("Se depositaron $1000.00");
        
        tc.retirar(500.0); 
        
        System.out.println("Se retiraron $500.00");
        
        tc.realizarOperacionUnica(0.15);
        
        System.out.println("Monto Final TC: " + tc.getMontoActual()); 

        System.out.println("\n---------------------------------------------------------------------\n");
        
        System.out.println("PRUEBA DE TARJETA DE DÉBITO ");
        TarjetaDebito td = new TarjetaDebito(3000.0); 
        
        td.depositar(500.0);
        
        System.out.println("Se depositaron $500.00");
        
        td.retirar(1000.0); 
        
        System.out.println("Se retiraron $1000.00");
        
        td.retirar(3000.0); 
        System.out.println("Se retiraron $1000.00");
        
        System.out.println("Monto Final TD: " + td.getMontoActual());
        
        System.out.println("\n---------------------------------------------------------------------\n");
        
        System.out.println("PRUEBA DE CUENTA DE AHORRO ");
        CuentaAhorro ca = new CuentaAhorro(10000.0);
        
        ca.depositar(2000.0); 
        
        System.out.println("Se depositaron $2000.00");
        
        ca.realizarOperacionUnica(0.10);
        
        ca.retirar(500.0); 
        
        System.out.println("Se retiraron $500.00");
        
        System.out.println("Monto Final CA: " + ca.getMontoActual() + "\n");
    }
}

