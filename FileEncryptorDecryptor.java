import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileEncryptorDecryptor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose operation: ");
        System.out.println("1. Encrypt");
        System.out.println("2. Decrypt");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        System.out.println("Enter file name or path: ");
        String fileName = scanner.nextLine();
        
        switch (choice) {
            case 1:
                encryptFile(fileName);
                break;
            case 2:
                decryptFile(fileName);
                break;
            default:
                System.out.println("Invalid choice!");
        }
        
        scanner.close();
    }

    private static void encryptFile(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName));
             BufferedWriter bw = new BufferedWriter(new FileWriter("encrypted_" + fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Implement your encryption logic here
                // For example, let's just reverse the string
                String encryptedLine = new StringBuilder(line).reverse().toString();
                bw.write(encryptedLine);
                bw.newLine();
            }
            System.out.println("File encrypted successfully.");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void decryptFile(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName));
             BufferedWriter bw = new BufferedWriter(new FileWriter("decrypted_" + fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Implement your decryption logic here
                // For example, let's just reverse the string again to decrypt
                String decryptedLine = new StringBuilder(line).reverse().toString();
                bw.write(decryptedLine);
                bw.newLine();
            }
            System.out.println("File decrypted successfully.");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}