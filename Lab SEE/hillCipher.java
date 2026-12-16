import java.util.Scanner;
public class hillCipher {
    static String cipher(String text, int a, int b, int c, int d) {
        String result = "";
        for (int i = 0; i < text.length(); i += 2) {
            int x = text.charAt(i) - 'A';
            int y = text.charAt(i + 1) - 'A';

            int p = (a*x + b*y) % 26;
            int q = (c*x + d*y) % 26;
            if (p < 0)
                p += 26;
            if (q < 0)
                q += 26;
            result += (char)(p + 'A');
            result += (char)(q + 'A');
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter plaintext: ");
        String text = sc.nextLine().toUpperCase();
        if (text.length() % 2 != 0)
            text += "X";
        System.out.println("Enter four key values:");

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        int det = (a*d - b*c) % 26;
        if (det < 0)
            det += 26;
        int inv = 0;
        for (int i = 1; i < 26; i++) {
            if ((det * i) % 26 == 1) {
                inv = i;
                break;
            }
        }
        if (inv == 0) {
            System.out.println("Invalid key");
            return;
        }
        String enc = cipher(text, a, b, c, d);
        String dec = cipher(enc, d*inv, -b*inv, -c*inv, a*inv);
        System.out.println("Encrypted: " + enc);
        System.out.println("Decrypted: " + dec);
    }
}