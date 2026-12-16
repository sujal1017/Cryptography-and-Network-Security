import java.util.Scanner;
public class transpositionCipher {
    static String encrypt(String text, int[] key) {
        String result = "";
        int n = key.length;
        for (int k = 1; k <= n; k++) {
            int i = 0;
            while (key[i] != k)
                i++;
            for (int j = i; j < text.length(); j += n)
                result += text.charAt(j);
        }
        return result;
    }
    static String decrypt(String text, int[] key) {
        char[] result = new char[text.length()];
        int n = key.length;
        int index = 0;
        for (int k = 1; k <= n; k++) {
            int i = 0;
            while (key[i] != k)
                i++;
            for (int j = i; j < text.length(); j += n)
                result[j] = text.charAt(index++);
        }
        return new String(result);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter plaintext: ");
        String text = sc.nextLine().toUpperCase();
        System.out.print("Enter number of columns: ");
        int n = sc.nextInt();
        int[] key = new int[n];
        System.out.print("Enter key: ");
        for (int i = 0; i < n; i++)
            key[i] = sc.nextInt();
        String enc = encrypt(text, key);
        System.out.println("Encrypted: " + enc);
        System.out.println("Decrypted: " + decrypt(enc, key));
    }
}