package org.amksde.jsonparser;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Stack;
import java.util.logging.Level;
import java.util.logging.Logger;

public class JsonFileProcessor {

    private static final Logger LOGGER = Logger.getLogger("JsonFileProcessor");

    /**
     * 1. Validate whether the file exists or not
     * 2. Read the contents of the file
     * 3. Parse JSON
     * 4. Return 0 if parsing was successful
     * @param fileName : name of the file containing Json
     */
    public static int processJsonFile(String fileName) {
        Path path;
        try {
            path = Paths.get(fileName);
        } catch (InvalidPathException ipe) {
            LOGGER.log(Level.SEVERE, "File path " + fileName + " is invalid!", ipe);
            return 0;
        }

        return doProcessJsonFile(path);
    }

    private static int doProcessJsonFile(Path jsonFilePath) {
        try (BufferedReader bufferedReader = Files.newBufferedReader(jsonFilePath, StandardCharsets.UTF_8)) {
            Stack<Character> processingStack = new Stack<>();
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                processJsonLine(line, processingStack);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {

        }

        return -1;
    }

    private static void processJsonLine(String line, Stack<Character> processingStack) {
        for (Character c : processingStack) {

        }
    }
}
