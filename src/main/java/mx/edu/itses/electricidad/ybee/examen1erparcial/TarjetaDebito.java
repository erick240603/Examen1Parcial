/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.ybee.examen1erparcial;

/**
 *
 * @author erick
 */
public class TarjetaDebito extends CuentaBancaria{
    public TarjetaDebito(double apertura) {
        super(apertura);
    }

    @Override
    public void retirar(double cantidad) {
        if (this.montoActual >= cantidad) {
            this.montoActual -= cantidad; 
            System.out.println("Retiro de débito exitoso. Monto actual: " + this.montoActual);
        } else {
            System.out.println("Error: Saldo insuficiente para el retiro.");
        }
    }
    
    
    @Override
    public void realizarOperacionUnica(double cantidad) {
        System.out.println("La tarjeta de débito no tiene una operación de inversión/interés específica.");
    } 
}
