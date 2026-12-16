import java.util.Base64;
import java.util.Scanner;
import javax.crypto.*;
public class AES {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter plaintext: ");
        String text = sc.nextLine();
        KeyGenerator kg = KeyGenerator.getInstance("AES");
        kg.init(128);
        SecretKey key = kg.generateKey();
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");

        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] enc = cipher.doFinal(text.getBytes());
        System.out.println("Encrypted: " + Base64.getEncoder().encodeToString(enc));

        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] dec = cipher.doFinal(enc);
        System.out.println("Decrypted: " + new String(dec));
    }
}