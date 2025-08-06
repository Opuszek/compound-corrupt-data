package com.jklis.binary.data.provider.services;

import java.io.File;
import java.io.IOException;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class DataService {

    private static Logger LOGGER
            = Logger.getLogger(DataService.class.getName());

    @Value("${data.bytes_per_file}")
    private int BYTES_PER_FILE;
    @Value("${data.directory}")
    private String DIRECTORY;

    public boolean createFileWithRandomData(String name) {
        File file = new File(DIRECTORY + name);
        try {
            if (!file.createNewFile()) {
                LOGGER.log(Level.WARNING,
                        String.format("A new file %s could not be created", name)
                );
                return false;
            }
            Random random = new Random();
            byte[] data = new byte[BYTES_PER_FILE];
            for (int i = 0; i < BYTES_PER_FILE; i++) {
                data[i] = (byte) random.nextInt();
            }
            FileUtils.writeByteArrayToFile(file, data);
            return true;
        } catch (IOException ex) {
            LOGGER.log(Level.SEVERE, "Attempt to write to created file throws exception", ex);
            return false;
        }
    }

}
