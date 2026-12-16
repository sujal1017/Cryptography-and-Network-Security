import java.util.Scanner;
public class hillCipher3 {
    static String cipher(String text, int[][] key) {
        String result = "";
        for (int i = 0; i < text.length(); i += 3) {
            int x = text.charAt(i) - 'A';
            int y = text.charAt(i + 1) - 'A';
            int z = text.charAt(i + 2) - 'A';
            for (int j = 0; j < 3; j++) {
                int p = (key[j][0]*x + key[j][1]*y + key[j][2]*z) % 26;
                if (p < 0)
                    p += 26;
                result += (char)(p + 'A');
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter plaintext: ");
        String text = sc.nextLine().toUpperCase();
        while (text.length() % 3 != 0)
            text += "X";
        int[][] key = new int[3][3];
        System.out.println("Enter 3x3 key matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                key[i][j] = sc.nextInt();
            }
        }
        int a = key[0][0], b = key[0][1], c = key[0][2];
        int d = key[1][0], e = key[1][1], f = key[1][2];
        int g = key[2][0], h = key[2][1], k = key[2][2];
        
        int det = a*(e*k - f*h) - b*(d*k - f*g) + c*(d*h - e*g);
        det = det % 26;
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
        
        int[][] inverse = {
            {(e*k-f*h)*inv, (c*h-b*k)*inv, (b*f-c*e)*inv},
            {(f*g-d*k)*inv, (a*k-c*g)*inv, (c*d-a*f)*inv},
            {(d*h-e*g)*inv, (b*g-a*h)*inv, (a*e-b*d)*inv}
        };
        String enc = cipher(text, key);
        String dec = cipher(enc, inverse);
        System.out.println("Encrypted: " + enc);
        System.out.println("Decrypted: " + dec);
    }
}