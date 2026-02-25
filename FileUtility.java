import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileUtility {
    public static void main(String[] args) {
        String fileName = "codtech_task.txt";

        // 1. WRITE to a file
        writeToFile(fileName, "Hello! This is my first CODTECH Java task.\n");

        // 2. MODIFY (Append) the file
        modifyFile(fileName, "Appending new information to the file.\n");

        // 3. READ the file
        readFile(fileName);
    }

    public static void writeToFile(String fileName, String content) {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(content);
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred during writing.");
            e.printStackTrace();
        }
    }

    public static void modifyFile(String fileName, String content) {
        try (FileWriter writer = new FileWriter(fileName, true)) { // 'true' enables appending
            writer.write(content);
            System.out.println("Successfully modified the file.");
        } catch (IOException e) {
            System.out.println("An error occurred during modification.");
        }
    }

    public static void readFile(String fileName) {
        try (Scanner reader = new Scanner(new File(fileName))) {
            System.out.println("\n--- File Content ---");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (IOException e) {
            System.out.println("An error occurred during reading.");
        }
    }
}