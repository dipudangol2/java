import java.net.*;
import java.util.*;
import java.io.*;

public class SocketServer {
//    static int fact(int a){
//        if(a==0 || a==1){
//            return 1;
//        }
//        return a*fact(a-1);
//    }
    public static void main(String[] args) throws IOException{
//        //create a server socket
//        ServerSocket s =new ServerSocket(6969);
//        //Accept client socket
//        Socket client = s.accept();
//
//        //Create input and output handlers
//        Scanner ins = new Scanner(client.getInputStream());
//        PrintWriter out = new PrintWriter(client.getOutputStream(),true);
//        //Recieve message from client
//        int num = ins.nextInt();
//        System.out.println(num);
//        //calculate fact and send to client
//        out.println(fact(num));
//
//        //Close connections
//        s.close();
//        ins.close();
//        out.close();
//        client.close();

        try
        {
            System.out.println("SERVER:......\n");
            ServerSocket s=new ServerSocket(95);
            System.out.println("Server Waiting For The Client");
            Socket cs=s.accept();
            InetAddress ia=cs.getInetAddress();
            String cli=ia.getHostAddress();
            System.out.println("Connected to the client with IP:"+cli);
            BufferedReader in=new BufferedReader(new
                    InputStreamReader(cs.getInputStream()));
            PrintWriter out=new PrintWriter(cs.getOutputStream(),true);
            do
            {
                BufferedReader din=new BufferedReader(new
                        InputStreamReader(System.in));
                System.out.print("To Client:");
                String tocl=din.readLine();
                out.println(tocl);
                String st=in.readLine();
                if(st.equalsIgnoreCase("Bye"))break;
                System.out.println("From Client:"+st);
            }while(true);
            in.close();
            out.close();
            cs.close();
        }
        catch(IOException e) { }


    }
}
