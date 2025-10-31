/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unidadll4.emilio;

/**
 *
 * @author emilioromo147
 */
public class ControlCredito {
    
   //Declaramos los campos
   private int NoCuenta;
   private double SaldoIni;
   private double ArtCarg;
   private double CredAp;
   private double LimiCred;
   
   //Declaramos el constructor
   public ControlCredito(int NoCuenta, double SaldoIni, double ArtCarg, double CredAp, double LimiCred){
   this.NoCuenta = NoCuenta;
   this.SaldoIni = SaldoIni;
   this.ArtCarg = ArtCarg;
   this.CredAp = CredAp;
   this.LimiCred = LimiCred;
   }
   
   public String evaularCredito(){
       
     double nuevoSaldo = SaldoIni+ArtCarg - CredAp;
     return (nuevoSaldo > LimiCred ? "El cliente no excedio el limito de credito" : "El cliente excedio el limite de credito");
     
   }
}
