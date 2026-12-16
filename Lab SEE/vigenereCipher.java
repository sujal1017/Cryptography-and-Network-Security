import java.util.Scanner;
public class vigenereCipher {
    static String encrypt(String text, String key) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            int p = text.charAt(i) - 'A';
            int k = key.charAt(i % key.length()) - 'A';
            int c = (p + k) % 26;
            result += (char)(c + 'A');
        }
        return result;
    }
    static String decrypt(String text, String key) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            int c = text.charAt(i) - 'A';
            int k = key.charAt(i % key.length()) - 'A';
            int p = (c - k + 26) % 26;
            result += (char)(p + 'A');
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter plaintext: ");
        String text = sc.nextLine().toUpperCase();
        System.out.print("Enter key: ");
        String key = sc.nextLine().toUpperCase();
        String enc = encrypt(text, key);
        String dec = decrypt(enc, key);
        System.out.println("Encrypted: " + enc);
        System.out.println("Decrypted: " + dec);
    }
}