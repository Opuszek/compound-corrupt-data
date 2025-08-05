package com.jklis.binary.data.library.utils;

import com.jklis.binary.data.library.models.OneByteBoolContainer;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.io.FileUtils;

public final class Utilities {

    private static Logger LOGGER = Logger.getLogger(Utilities.class.getName());

    private Utilities() {
    }

    public static boolean createFileWithRandomData(String fullPath, int size) {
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

}
