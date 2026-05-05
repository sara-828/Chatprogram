/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chatprogram;

import java.net.*;
import java.io.*;
import java.util.Scanner;

/**
 *
 * @author sarmo01
 */
public class Chatprogram {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner (System.in);
        

        int val = input.nextInt();
        
        do{
            System.out.println("Kommandon");
        System.out.println("1: Lista alla uppkopplade");
        System.out.println("2: Skicka ett meddelande till någon");  
        System.out.println("3: Skicka ett meddelande till alla");  
        System.out.println("4: Avsluta");  
        
        
        
        System.out.println("");  
        }while(val!=4);
        
    }
    
}
