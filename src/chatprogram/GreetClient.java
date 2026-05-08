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
    
    private Socket s;
    private PrintWriter out;
    private BufferedReader in;
    
    public void start(String addr, int port) throws IOException{
        s = new Socket(addr, port);
        System.out.println("Connected");
        
    }
    
    
    
    
    
     public static void main(String[] args) {
        Client c = new Client("127.0.0.1", 5000);
        //Client l = new Client();
        TreeMap <String, Integer> tm = new TreeMap <>();
        tm.put("a", 100);
            
    }
}
