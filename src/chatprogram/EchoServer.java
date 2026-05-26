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
public class EchoServer {

    private ServerSocket sSocket;
    private Socket cSocket;
    private PrintWriter out;
    private BufferedReader in;

    public void start(int port) {
        try {
            sSocket = new ServerSocket(port);
            System.out.println("Server started");

            System.out.println("Waiting for a client ...");

            cSocket = sSocket.accept();
            System.out.println("Client accepted");

            out = new PrintWriter(cSocket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(cSocket.getInputStream()));

            String val;
            while ((val = in.readLine()) != "4") {
                if ("1".equals(val)) {
                    out.println("111111111");
                } else {
                    out.println("222222");
                }
            }

        } catch (IOException i) {
            System.out.println(i);
        }

    }
}
