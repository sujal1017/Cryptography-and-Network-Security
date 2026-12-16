import java.math.BigInteger;
import java.util.Scanner;
public class elgamal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter prime number p: ");
        BigInteger p = sc.nextBigInteger();
        System.out.print("Enter primitive root g: ");
        BigInteger g = sc.nextBigInteger();
        System.out.print("Enter private key x: ");
        BigInteger x = sc.nextBigInteger();
       
        BigInteger y = g.modPow(x, p);
        System.out.print("Enter message: ");
        BigInteger m = sc.nextBigInteger();
        System.out.print("Enter random key k: ");
        BigInteger k = sc.nextBigInteger();

        BigInteger c1 = g.modPow(k, p);
        BigInteger c2 = m.multiply(y.modPow(k, p)).mod(p);

        BigInteger s = c1.modPow(x, p);
        BigInteger inv = s.modInverse(p);
        BigInteger dec = c2.multiply(inv).mod(p);
        System.out.println("Public key: " + y);
        System.out.println("Private key: " + x);
        System.out.println("Encrypted: " + c1 + ", " + c2);
        System.out.println("Decrypted: " + dec);
    }
}