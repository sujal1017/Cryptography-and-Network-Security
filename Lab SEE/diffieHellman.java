import java.io.*;
import java.math.BigInteger;
import java.net.*;
import java.util.Scanner;
public class diffieHellman {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter prime number p: ");
        BigInteger p = sc.nextBigInteger();
        System.out.print("Enter primitive root g: ");
        BigInteger g = sc.nextBigInteger();
        System.out.print("Enter server private key: ");
        BigInteger a = sc.nextBigInteger();
        System.out.print("Enter client private key: ");
        BigInteger b = sc.nextBigInteger();
        ServerSocket ss = new ServerSocket(5000);
        // Server
        Thread server = new Thread(() -> {
            try {
                Socket s = ss.accept();
                DataInputStream in = new DataInputStream(s.getInputStream());
                DataOutputStream out = new DataOutputStream(s.getOutputStream());
                BigInteger A = g.modPow(a, p);
                out.writeUTF(A.toString());
                BigInteger B = new BigInteger(in.readUTF());
                BigInteger key = B.modPow(a, p);
                System.out.println("Server public key: " + A);
                System.out.println("Server shared key: " + key);
                s.close();
                ss.close();
            } catch (Exception e) {
                System.out.println(e);
            }
        });
        server.start();
        // Client
        Socket s = new Socket("localhost", 5000);
        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());
        BigInteger B = g.modPow(b, p);
        BigInteger A = new BigInteger(in.readUTF());
        out.writeUTF(B.toString());
        BigInteger key = A.modPow(b, p);
        System.out.println("Client public key: " + B);
        System.out.println("Client shared key: " + key);
        s.close();
        server.join();
    }
}