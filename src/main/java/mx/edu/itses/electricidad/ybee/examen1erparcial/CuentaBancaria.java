/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.ybee.examen1erparcial;

/**
 *
 * @author erick
 */
public abstract class CuentaBancaria {
    protected double montoActual; 

    public CuentaBancaria(double apertura) {
        this.montoActual = apertura; 
    }

    public void depositar(double cantidad) {
        this.montoActual += cantidad; 
        System.out.println("Depósito exitoso. Monto actual: " + this.montoActual);
    }
    
    public double getMontoActual() {
        return montoActual;
    }
    
    public abstract void retirar(double cantidad); 
    
    public abstract void realizarOperacionUnica(double cantidad);
}
