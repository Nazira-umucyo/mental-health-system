import java.io.*;

public class FileManager {

    public static void saveToFile(String filename, String content){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filename , true))){
            writer.write(content);
            writer.newLine();

            System.out.println("Data saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }

    }

    public static void readFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
