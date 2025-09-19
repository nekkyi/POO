/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.contadebanco;
import java.util.Scanner;
/**
 *
 * @author Alunolab10
 */
public class ContadeBanco {

    public static void main(String[] args) {
        Cliente casio = new Cliente("Cásio", "Capucho", "1232165");
        Conta contaCasio = new Conta(100, casio);
        contaCasio.Depositar(10_000);

        Cliente maria = new Cliente("Maria", "Silva", "54654");
        Conta contaMaria = new Conta(100, maria);
        contaMaria.Depositar(500);

        // Vincular cônjuges (bidirecional)
        casio.setConjuge(maria);

        // Ajustar limite pelo conjuge acessando com segurança
        if (casio.getConjuge() != null && casio.getConjuge().getConta() != null) {
            casio.getConjuge().getConta().setLimite(1000);
        }

        // Mostrar resumos
        System.out.println(contaCasio.ConsultarSaldo());
        System.out.println(contaMaria.ConsultarSaldo());

        // Teste de transferência
        boolean ok = contaCasio.transferirPara(contaMaria, 200);
        System.out.println("Transferência realizada: " + ok);
        System.out.println(contaCasio.ConsultarSaldo());
        System.out.println(contaMaria.ConsultarSaldo());
        
        
        
        
    }
}
