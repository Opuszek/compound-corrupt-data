package com.jklis.binary.data.library.utils;

import com.jklis.binary.data.provider.containers.OneByteBoolContainer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.io.FileUtils;

public final class Utilities {

    private static final Logger LOGGER = Logger.getLogger(Utilities.class.getName());
    private static final Properties PROPERTIES = new Properties();
    private static boolean initialized = false;

    private Utilities() {
    }

    public static void loadConfiguration(String path) throws IOException {
        PROPERTIES.load(new FileInputStream(path));
        initialized = true;
    }

    public static String getProperty(String property) {
        checkIfConfigured();
        String value = PROPERTIES.getProperty(property);
        if (value == null) {
            LOGGER.log(Level.WARNING, String.format("Property %s could not be found",
                    property));
            return "";
        }
        return value;

    }

    public static boolean createFileWithRandomData(String fullPath, int size) {
        System.out.println(fullPath);
        File file = new File(fullPath);
        try {
            if (!file.createNewFile()) {
                LOGGER.log(Level.WARNING, String.format("A new file with path %s could not be created", fullPath));
                return false;
            }
            Random random = new Random();
            byte[] data = new byte[size];
            for (int i = 0; i < size; i++) {
                data[i] = (byte) random.nextInt();
            }
            FileUtils.writeByteArrayToFile(file, data);
            return true;
        } catch (IOException ex) {
            LOGGER.log(Level.SEVERE, "Attempt to read created file throws exception", ex);
            return false;
        }
    }

    public static List<OneByteBoolContainer> readDataFile(String fullPath) throws IOException {
        byte[] data = Files.readAllBytes(Paths.get(fullPath));
        List<OneByteBoolContainer> result = new ArrayList(data.length);
        for (int i = 0; i < data.length; i++) {
            result.add(new OneByteBoolContainer(data[i]));
        }
        return result;
    }

    private static void checkIfConfigured() {
        if (!initialized) {
            throw new IllegalStateException(
                    "Configuration has not been initialized");
        }
    }

}
