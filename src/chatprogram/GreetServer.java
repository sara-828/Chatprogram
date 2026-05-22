/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatprogram;



import java.net.*;
import java.io.*;
/**
 *
 * @author sarmo01
 */
public class GreetServer {
    
    private ServerSocket sSocket;
    private Socket cSocket;
    private PrintWriter out;
    private BufferedReader in;
    
    
    
    /*
    public void start(int port){
         try {
        sSocket = new ServerSocket(port);
        cSocket = sSocket.accept();
        
        out = new PrintWriter(cSocket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(cSocket.getInputStream()));
        String val = in.readLine();
            if ("1".equals(val)) {
                out.println("111111111");
            }
            else {
                out.println("222222");
            }
        }
         
         
        catch(IOException i){
                    System.out.println(i);
                }
            
    }
    
    public void stop(){
        try{
        in.close();
        out.close();
        cSocket.close();
        sSocket.close();
        }
         catch (IOException i) {
            System.out.println(i);
        }
    
}
     public static void main(String[] args) throws IOException {
        //Client c = new Client("127.0.0.1", 5000);
        //Client l = new Client();
        GreetServer server = new GreetServer();
        server.start(5000);
        //TreeMap <String, Integer> tm = new TreeMap <>();
        //tm.put("a", 100);
            
    }
    */
}
