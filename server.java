import java.io.*;
import java.net.*;

public class server {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(8080);
            System.out.println("Server is waiting.....");

            Socket socket = server.accept();
            System.out.println("Client connected!");

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            String message = input.readLine();
            System.out.println("Client says: "+ message);

            socket.close();
            server.close();
        } catch (Exception e) {
            e.printStackTrace();    
        }
    }
}
