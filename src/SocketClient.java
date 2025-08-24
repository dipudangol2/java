import java.net.*;
import java.util.*;
import java.io.*;



public class SocketClient {
    public static void main(String[] args) throws IOException{
//        //open socket connection
//        Socket socket = new Socket("localhost",6969);
//
//        Scanner ins = new Scanner(socket.getInputStream());
//        PrintWriter outs = new PrintWriter(socket.getOutputStream(),true);
//
//        outs.println(5);
//        int fact = ins.nextInt();
//
//        System.out.println("factorial of 5: "+fact);
//
//        //Close connection
//        ins.close();
//        outs.close();
//        socket.close();

        try
        {
            System.out.println("CLIENT:......\n");
            Socket con=new Socket("localHost",95);
            BufferedReader in=new BufferedReader(new
                    InputStreamReader(con.getInputStream()));
            PrintWriter out=new PrintWriter(con.getOutputStream(),true);
            while(true)
            {
                String s1=in.readLine();
                System.out.println("From Server:"+s1);
                System.out.print("Enter the messages to the server:");
                BufferedReader din=new BufferedReader(new
                        InputStreamReader(System.in));
                String st=din.readLine();
                out.println(st);
                if(st.equalsIgnoreCase("Bye"))break;
            }
            in.close();
            out.close();
            con.close();
        }
        catch(UnknownHostException e){ }
    }


}

