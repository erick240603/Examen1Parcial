/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.ybee.examen1erparcial;

/**
 *
 * @author erick
 */
public class TarjetaCredito extends CuentaBancaria{
    public TarjetaCredito(double apertura) {
        super(apertura);
    }

    @Override
    public void retirar(double cantidad) {
        this.montoActual -= cantidad; 
        System.out.println("Retiro/Uso de crédito exitoso. Monto actual (deuda): " + this.montoActual);
    }

    public void sumarInteres(double porcentaje) {
        if (this.montoActual < 0) {
            double interes = this.montoActual * porcentaje; 
            this.montoActual += interes;
            System.out.println("Interés sumado (" + (porcentaje * 100) + "%). Nuevo monto: " + this.montoActual);
        } else {
            System.out.println("No hay deuda, no se aplica interés.");
        }
    }
    
    @Override
    public void realizarOperacionUnica(double porcentaje) {
        sumarInteres(porcentaje);
    }
}
