/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatprogram;

import java.net.*;
import java.io.*;
import java.util.TreeMap;
/**
 *
 * @author sarmo01
 */
public class GreetClient {
    
    private Socket cSocket;
    private PrintWriter out;
    private BufferedReader in;
    
    // Starts connection
    public void startConnection(String addr, int port) throws IOException{
        cSocket = new Socket(addr, port);
        System.out.println("Connected");
        System.out.println("Kommandon");
        System.out.println("1: Lista alla uppkopplade");
        System.out.println("2: Skicka ett meddelande till någon");  
        System.out.println("3: Skicka ett meddelande till alla");  
        System.out.println("4: Avsluta");  
        System.out.println("");  
        out = new PrintWriter(cSocket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(cSocket.getInputStream()));
    }
    
    public String sendMessage(String msg) throws IOException {
  
        out.println(msg);
        String resp = in.readLine();
        return resp;
    
    }
    
    // avslutar connection
    public void stopConnection(){
        try{
        in.close();
        out.close();
        cSocket.close();
        }
         catch (IOException i) {
            System.out.println(i);
        }
}
    
    
     public static void main(String[] args) throws IOException {
        //Client c = new Client("127.0.0.1", 5000);
        //Client l = new Client();
        GreetClient client = new GreetClient();
        client.startConnection("127.0.0.1", 5000);
        String response = client.sendMessage("1");
        
        //TreeMap <String, Integer> tm = new TreeMap <>();
        //tm.put("a", 100);
            
    }
}
