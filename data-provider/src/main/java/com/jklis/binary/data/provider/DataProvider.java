package com.jklis.binary.data.provider;

import com.jklis.binary.data.library.utils.Utilities;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DataProvider {

    private static Logger LOGGER = Logger.getLogger(Utilities.class.getName());

    private final static String FIL_NUM_PARAM = "data.number_of_files";
    private final static String BYTES_PER_FILE = "data.bytes_per_file";
    private final static String DATA_DIR_PARAM = "data.directory";

    public static void main(String[] args) throws IOException {
        System.out.println("anchor");
        System.out.println(args[0]);
        Utilities.loadConfiguration(args[0]);
        createData();
    }

    public static void createData() {
        Integer numberOfFiles = Integer.valueOf(Utilities.getProperty(FIL_NUM_PARAM));
        Integer bytesPerFile = Integer.valueOf(Utilities.getProperty(BYTES_PER_FILE));
        String directory = Utilities.getProperty(DATA_DIR_PARAM);
        List<Boolean> successes = IntStream.range(1, numberOfFiles + 1)
                .mapToObj(i -> Utilities.createFileWithRandomData(directory + i, bytesPerFile))
                .collect(Collectors.toList());
        long numberOfFailures = successes.stream().filter(b -> !b).count();
        LOGGER.log(numberOfFailures > 0 ? Level.WARNING : Level.INFO,
                String.format("Creation of %d files failed", numberOfFailures));
    }
}
