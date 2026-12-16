import java.math.BigInteger;
import java.util.Scanner;
public class RSA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter prime number p: ");
        BigInteger p = sc.nextBigInteger();
        System.out.print("Enter prime number q: ");
        BigInteger q = sc.nextBigInteger();
        BigInteger n = p.multiply(q);
        BigInteger phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
        System.out.print("Enter public key e: ");
        BigInteger e = sc.nextBigInteger();
        BigInteger d = e.modInverse(phi);
        System.out.print("Enter message: ");
        BigInteger m = sc.nextBigInteger();

        BigInteger enc = m.modPow(e, n);

        BigInteger dec = enc.modPow(d, n);
        System.out.println("Public key: " + e + ", " + n);
        System.out.println("Private key: " + d + ", " + n);
        System.out.println("Encrypted: " + enc);
        System.out.println("Decrypted: " + dec);
    }
}