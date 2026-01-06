import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

// Custom Exception
class InvalidConfigVersionException extends Exception {
    public InvalidConfigVersionException(String message) {
        super(message);
    }
}

public class RobustConfigReader {

    public static void main(String[] args) {

        BufferedReader reader = null;

        try {
            // Try to read config.txt
            reader = new BufferedReader(new FileReader("config.txt"));

            // Read first line (config version)
            String line1 = reader.readLine();
            int version = Integer.parseInt(line1);

            // Check config version
            if (version < 2) {
                throw new InvalidConfigVersionException("Config version too old!");
            }

            // Read second line (file path)
            String path = reader.readLine();
            File file = new File(path);

            // Check if file exists
            if (!file.exists()) {
                throw new IOException("Configured file path does not exist!");
            }

            System.out.println("Config loaded successfully.");

        } catch (FileNotFoundException e) {
            System.out.println("Error: config.txt file not found.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Config version is not a valid number.");
        } catch (InvalidConfigVersionException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            System.out.println("Config read attempt finished.");
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException ignored) {
            }
        }
    }
}
