package udp;

import java.net.*;
import java.io.*;

public class Client {

    public static void main(String[] args) throws IOException{
        //Create Datagram socket
        DatagramSocket socket = new DatagramSocket();

        byte[] bytes = new byte[256];
        InetAddress address = InetAddress.getByName("localhost");
        String message = "Hello server";
        bytes= message.getBytes();
        //Send request to server
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length,address, 6969 );
        socket.send(packet);

        //Read response
        socket.receive(packet);

        //Display response
        String received = new String(packet.getData());
        System.out.println("Server sent:"+received);

        //close socket
        socket.close();


    }
}
