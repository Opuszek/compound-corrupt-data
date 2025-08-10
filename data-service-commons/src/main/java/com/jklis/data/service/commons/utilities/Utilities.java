package com.jklis.data.service.commons.utilities;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Utilities {

    private Utilities() {
    }

    public static List<OneByteBoolContainer> readDataFile(String fullPath) throws IOException {
        byte[] data = Files.readAllBytes(Paths.get(fullPath));
        List<OneByteBoolContainer> result = new ArrayList<>(data.length);
        for (int i = 0; i < data.length; i++) {
            result.add(new OneByteBoolContainer(data[i]));
        }
        return result;
    }

}
