package client;
import java.io.*;
import java.net.*;
import java.util.Scanner;

        
public class Client {
    
    public static void main(String[] args) {
     Scanner scan = new Scanner(System.in);
        try{
        Socket socket = new Socket("localhost", 12345);
        System.out.println("conectado ao servidor");
        
        PrintWriter saida = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
       
        
        System.out.println("mensagem a ser enviada ao servidor"); 
        
        new Thread(()->{
            String svMsg;
            try{
                while((svMsg = entrada.readLine()) != null){
                    System.out.println("Servidor: "+ svMsg);
                }
            }catch(IOException ex){
            }
        }).start();
        
        while(true){
        String msg = scan.nextLine();
        saida.println(msg);
       }
     }catch (IOException ex){
     System.out.println(ex);
     }
    }
    
}
