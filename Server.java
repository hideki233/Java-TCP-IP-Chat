import java.io.*;
import java.net.*;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Server {
    public static void main(String[] args) {
        int porta = 12345;
        String msg;
        Scanner scan = new Scanner(System.in);
        
        try(ServerSocket socketserver = new ServerSocket(porta)){
            System.out.println("Servidor ouvindon na porta "+porta );
            Socket socket = socketserver.accept();
            System.out.println("Cliente conectado!");
                    
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
            
            new Thread(()->{
               String cMsg;
                try {
                    while((cMsg = input.readLine()) != null){
                        System.out.println("Cliente: "+cMsg);
                    }
                } catch (IOException ex) {
                    System.out.println(ex);
                }
            }).start();
            
            
            while(true){
             msg = scan.nextLine();
             output.println(msg);
            }
        }catch(IOException ex){
        System.out.print(ex);
        }
    }
    
}
