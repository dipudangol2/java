package udp;

import java.net.*;
import java.io.*;

public class Server {

    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket(6969);

        byte[] bytes = new byte[256];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        socket.receive(packet);
        String response = new String(packet.getData(),0,packet.getLength());
        System.out.println("Client says:"+ response);

        //prepare message for client
        InetAddress address = packet.getAddress();
        System.out.println(address);
        int port = packet.getPort();
        String message = "Hello client";
        bytes = message.getBytes();

        //send message to client
        packet = new DatagramPacket(bytes, bytes.length, address, port);
        socket.send(packet);

        socket.close();




    }
}
