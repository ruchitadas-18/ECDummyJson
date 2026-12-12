package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class propertyUtilsJson {

    public static String jsonLoader(String filePath) {

        try {
            return new String(
                Files.readAllBytes(Paths.get(filePath))
            );

        } catch (IOException e) {
            throw new RuntimeException(
                "Failed to load JSON file: " + filePath, e
            );
        }
    }
}
