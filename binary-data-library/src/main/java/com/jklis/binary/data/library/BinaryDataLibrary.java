package com.jklis.binary.data.library;

import com.jklis.binary.data.library.models.OneByteBoolContainer;
import com.jklis.binary.data.library.utils.Utilities;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.IntStream;

public class BinaryDataLibrary {

    private static Logger LOGGER = Logger.getLogger(Utilities.class.getName());

    private final static String PATH = "/home/opuszek/Desktop/Code/data-service/data/";

    public static void main(String[] args) throws IOException {
        printFile(PATH + 12);
    }

    public static void printFile(String fullPath) throws IOException {
        if (Files.size(Paths.get(fullPath)) != 64) {
            LOGGER.log(Level.WARNING, "It is not a properly formed file");
        }
        List<OneByteBoolContainer> data = Utilities.readDataFile(fullPath);
        data.stream().forEach(System.out::println);
    }
}
