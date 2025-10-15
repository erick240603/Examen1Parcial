/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.ybee.examen1erparcial;

/**
 *
 * @author erick
 */
public class CuentaAhorro extends CuentaBancaria{
    public CuentaAhorro(double apertura) {
        super(apertura);
    }

    @Override
    public void retirar(double cantidad) {
        if (this.montoActual >= cantidad) {
            this.montoActual -= cantidad; 
            System.out.println("Retiro de ahorro exitoso. Monto actual: " + this.montoActual);
        } else {
            System.out.println("Error: Saldo insuficiente para el retiro de ahorro.");
        }
    }

    public void invertir(double porcentaje) {
        double ganancia = this.montoActual * porcentaje; // porcentaje debería ser 0.10
        this.montoActual += ganancia;
        System.out.println("Inversión exitosa (" + (porcentaje * 100) + "%). Nuevo monto: " + this.montoActual);
    }
    
    @Override
    public void realizarOperacionUnica(double porcentaje) {
        invertir(porcentaje);
    }
}
