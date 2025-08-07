package org.amksde.jsonparser;

public class Main {
    public static void main(String[] args) {
        String fileNameParam = args[0];
        JsonFileProcessor.processJsonFile(fileNameParam);

    }
}