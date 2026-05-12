/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatprogram;



import java.net.*;
import java.io.*;
import java.util.Scanner;
import java.util.TreeMap;

/**
 *
 * @author sarmo01
 */
public class Client {
  
    // Initialize socket and input/output streams
    private Socket s = null;
    private DataInputStream in = null;
    private DataOutputStream out = null;

    public Client(String addr, int port)
    {
        // Establish a connection
        try {
            s = new Socket(addr, port);
            System.out.println("Connected");
        
        System.out.println("Kommandon");
        System.out.println("1: Lista alla uppkopplade");
        System.out.println("2: Skicka ett meddelande till någon");  
        System.out.println("3: Skicka ett meddelande till alla");  
        System.out.println("4: Avsluta");  
        System.out.println("");  
            
        System.out.println(addr);
        System.out.println(port);
      

            // Takes input from terminal
            in = new DataInputStream(System.in);

            // Sends output to the socket
            out = new DataOutputStream(s.getOutputStream());
        }
        catch (UnknownHostException u) {
            System.out.println(u);
            return;
        }
        catch (IOException i) {
            System.out.println(i);
            return;
        }

        // String to read message from input
        String m = "";

        // Keep reading until "Over" is input
        while (!m.equals("4")) {
            try {
                m = in.readLine();
                
                System.out.println("Kommandon");
        System.out.println("1: Lista alla uppkopplade");
        System.out.println("2: Skicka ett meddelande till någon");  
        System.out.println("3: Skicka ett meddelande till alla");  
        System.out.println("4: Avsluta");  
        System.out.println("");  
        
                
                switch(m){
                    case "1":
                        System.out.println("alla uppkopplade");
                        
                        break;
                    case "2":
                        System.out.println("33333");
                        
                        break;
                    default:
                }
                
                    
                
                out.writeUTF(m);
            }
            catch (IOException i) {
                System.out.println(i);
            }
        }

        // Close the connection
        try {
            in.close();
            out.close();
            s.close();
        }
        catch (IOException i) {
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        Client c = new Client("127.0.0.1", 5000);
        //Client c = new Client("127.0.0.1", 5000);
        //Client l = new Client();
        TreeMap <String, Integer> tm = new TreeMap <>();
        tm.put("a", 100);
            
        
    }
}