import java.util.Base64;
import java.util.Scanner;
import javax.crypto.*;
public class DES {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter plaintext: ");
        String text = sc.nextLine();
        KeyGenerator kg = KeyGenerator.getInstance("DES");
        kg.init(56);
        SecretKey key = kg.generateKey();
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");

        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] enc = cipher.doFinal(text.getBytes());
        System.out.println("Encrypted: " + Base64.getEncoder().encodeToString(enc));
        
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] dec = cipher.doFinal(enc);
        System.out.println("Decrypted: " + new String(dec));
    }
}