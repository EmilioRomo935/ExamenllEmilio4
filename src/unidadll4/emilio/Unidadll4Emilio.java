/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package unidadll4.emilio;

import java.util.Scanner;

/**
 *
 * @author emilioromo147
 */
public class Unidadll4Emilio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Declaramos un objeto de tipo scanner
        Scanner scanner = new Scanner(System.in);
        
        
       //Centinela para controlar el bucle
       int bandera = 1;
       int NoCuenta;
       int SaldoIni;
       int ArtCarg;
       int CredAp;
       int LimiCred;
               
       do{
           
           System.out.println("Numero de cuenta: ");
           NoCuenta = scanner.nextInt(); 
           
           System.out.println("Saldo al inicio del mes: ");
           SaldoIni = scanner.nextInt();
           
           System.out.println("Total de articulos cargados durante el mes: ");
           ArtCarg = scanner.nextInt();
           
           System.out.println("Total de creditos aplicados a la cuenta: ");
           CredAp = scanner.nextInt();
           
           System.out.println("El limite de credito permitido: ");
           LimiCred = scanner.nextInt();
           
          //Creamos un objeto de tipo controlCredito
          ControlCredito control = new ControlCredito( NoCuenta, SaldoIni,  ArtCarg,  CredAp,  LimiCred);
          
          System.out.println(control.evaularCredito());
         
          System.out.println("\nPara evaluar a otro cliente (1), para salir del programa (2): ");
          bandera = scanner.nextInt();
          
           
       }while(bandera == 1);
       
        System.exit(0);
    }   
}
