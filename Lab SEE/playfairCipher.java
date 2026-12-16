import java.util.Scanner;
public class playfairCipher {
    static String cipher(String text, String key, int shift) {
        String result = "";
        for (int i = 0; i < text.length(); i += 2) {
            int a = key.indexOf(text.charAt(i));
            int b = key.indexOf(text.charAt(i + 1));
            int r1 = a / 5, c1 = a % 5;
            int r2 = b / 5, c2 = b % 5;
            if (r1 == r2) {
                c1 = (c1 + shift) % 5;
                c2 = (c2 + shift) % 5;
            }
            else if (c1 == c2) {
                r1 = (r1 + shift) % 5;
                r2 = (r2 + shift) % 5;
            }
            else {
                int temp = c1;
                c1 = c2;
                c2 = temp;
            }
            result += key.charAt(r1 * 5 + c1);
            result += key.charAt(r2 * 5 + c2);
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter plaintext: ");
        String text = sc.nextLine().toUpperCase().replace('J', 'I');
        text = text.replaceAll("[^A-Z]", "");

        System.out.print("Enter key: ");
        String key = sc.nextLine().toUpperCase().replace('J', 'I');
        key = key.replaceAll("[^A-Z]", "");

        String matrix = "";
        key += "ABCDEFGHIKLMNOPQRSTUVWXYZ";
        for (char ch : key.toCharArray()) {
            if (matrix.indexOf(ch) == -1)
                matrix += ch;
        }
        for (int i = 0; i < text.length(); i += 2) {
            if (i + 1 == text.length() || text.charAt(i) == text.charAt(i + 1)) {
                char filler = text.charAt(i) == 'X' ? 'Q' : 'X';
                text = text.substring(0, i + 1) + filler + text.substring(i + 1);
            }
        }
        String enc = cipher(text, matrix, 1);
        String dec = cipher(enc, matrix, 4);
        System.out.println("Encrypted: " + enc);
        System.out.println("Decrypted: " + dec);
    }
}