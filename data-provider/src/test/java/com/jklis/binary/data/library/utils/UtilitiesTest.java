package com.jklis.binary.data.library.utils;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.matchesPattern;
import org.junit.jupiter.api.Test;

public class UtilitiesTest {

    public static final String VALID_FILENAME_PATTERN = "^[A-Za-z0-9.]{1,255}$";

    @Test
    public void generateRandomFileNameGeneratesValidFilenames() {
        final int repetitionNumber = 1000;
        for (int i = 0; i < repetitionNumber; i++) {
            assertThat(Utilities.generateRandomFileName(12), matchesPattern(VALID_FILENAME_PATTERN));
        }
    }

}
