import java.util.Scanner;
public class RSA {
    static int power(int base, int exp, int n) {
        int result = 1;
        for (int i = 0; i < exp; i++) {
            result = (result * base) % n;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter prime number p: ");
        int p = sc.nextInt();
        System.out.print("Enter prime number q: ");
        int q = sc.nextInt();
        int n = p * q;
        int phi = (p - 1) * (q - 1);
        System.out.print("Enter public key e: ");
        int e = sc.nextInt();
        int d = 0;
        for (int i = 1; i < phi; i++) {
            if ((e * i) % phi == 1) {
                d = i;
                break;
            }
        }
        if (d == 0) {
            System.out.println("Invalid key");
            return;
        }
        System.out.print("Enter message: ");
        int msg = sc.nextInt();
        int enc = power(msg, e, n);
        int dec = power(enc, d, n);
        System.out.println("Public key: " + e + ", " + n);
        System.out.println("Private key: " + d + ", " + n);
        System.out.println("Encrypted: " + enc);
        System.out.println("Decrypted: " + dec);
    }
}