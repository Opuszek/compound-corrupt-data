package com.jklis.binary.data.library.utils;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Logger;

public final class Utilities {

    private static final Logger LOGGER = Logger.getLogger(Utilities.class.getName());
    private static final Random random = new Random();
   

    private Utilities() {
    }

    public static List<OneByteBoolContainer> readDataFile(String fullPath) throws IOException {
        byte[] data = Files.readAllBytes(Paths.get(fullPath));
        List<OneByteBoolContainer> result = new ArrayList(data.length);
        for (int i = 0; i < data.length; i++) {
            result.add(new OneByteBoolContainer(data[i]));
        }
        return result;
    }
    
    public static String generateRandomFileName(int filenameLength) {
            int lowerLimit = 65;
            int upperLimit = 123;
            int punctuationLowerLimit = 90;
            int punctuationUpperLimit = 97;
            String generatedFilename = random.ints(lowerLimit, upperLimit)
                    .filter(n -> !(n > punctuationLowerLimit && n<punctuationUpperLimit))
                    .limit(filenameLength)
                    .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                    .toString();
            return generatedFilename;
    }

}
