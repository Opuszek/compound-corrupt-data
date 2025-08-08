package com.jklis.binary.data.library.utils;

import java.util.Random;
import java.util.logging.Logger;

public final class Utilities {

    private static final Logger LOGGER = Logger.getLogger(Utilities.class.getName());
    private static final Random random = new Random();
   

    private Utilities() {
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
