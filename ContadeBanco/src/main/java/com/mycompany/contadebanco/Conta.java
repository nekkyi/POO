/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.contadebanco;
import java.util.Scanner;
/**
 *
 * @author Alunolab10
 */
public class Conta {
    
    Scanner scanner = new Scanner(System.in); 
    
    int numero;
    private Cliente Dono;
    String sobrenome;
    double saldo;
    double limite;
    double saque1, saque2;
    double resultado;
    private static int SEQ = 1;
   
     public Conta(double limite, Cliente Dono) {
        this.numero = SEQ++;
        this.limite = Math.max(0, limite);
        this.saldo = 0.0;
        if (Dono != null) {
            setDono(Dono);
        }
    }

    public void setDono(Cliente Dono) {
        this.Dono = Dono;
        if (Dono != null && Dono.getConta() != this) {
            Dono.setConta(this);
        }
    }

    
    boolean Sacar(){
        System.out.println("o valor que vc tem é: " + saldo);
        System.out.println("quanto você quer sacar: ");
        saque1 = scanner.nextFloat();
        if(saque1 < saldo){
            resultado = saldo-saque1;
            System.out.printf("você tem  %.2f\n", resultado);
            return true;
        }else{
            System.out.println("Saque não permitido.");
            return false;
        }
              
    }
    
    void Depositar (double valor){
        System.out.println("o valor que vc tem é: " + saldo);
        System.out.println("quanto você quer depositar: ");
        saque1 = scanner.nextFloat();
        resultado = saldo+saque1;
        System.out.printf("você tem  %.2f\n", resultado);
    
    
    }
    
    public double ConsultarSaldo(){
        return saldo;
    }
    
    
     public boolean transferirPara(Conta destino, double valor) {
        if (destino == null || valor <= 0) return false;
        if (this.sacar(valor)) {
            destino.depositar(valor);
            return true;
        }
        return false;
    }

    private boolean sacar(double valor) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void depositar(double valor) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
