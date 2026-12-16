import java.util.Scanner;
public class railCipher {
    static String encrypt(String text, int key) {
        String result = "";
        int cycle = 2 * key - 2;

        for (int r = 0; r < key; r++) {
            for (int i = 0; i < text.length(); i++) {
                int pos = i % cycle;

                if (pos == r || pos == cycle - r)
                    result += text.charAt(i);
            }
        }
        return result;
    }

    static String decrypt(String text, int key) {
        char[] result = new char[text.length()];
        int cycle = 2 * key - 2;
        int k = 0;

        for (int r = 0; r < key; r++) {
            for (int i = 0; i < text.length(); i++) {
                int pos = i % cycle;

                if (pos == r || pos == cycle - r)
                    result[i] = text.charAt(k++);
            }
        }
        return new String(result);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter plaintext: ");
        String text = sc.nextLine();

        System.out.print("Enter key: ");
        int key = sc.nextInt();

        if (key < 2) {
            System.out.println("Invalid key");
            return;
        }

        String enc = encrypt(text, key);

        System.out.println("Encrypted: " + enc);
        System.out.println("Decrypted: " + decrypt(enc, key));
    }
}