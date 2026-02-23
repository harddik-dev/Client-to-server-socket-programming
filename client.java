import java.io.*;
import java.net.*;


public class client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost",8080);

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true
            );

            output.println("Hello Server!");

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
