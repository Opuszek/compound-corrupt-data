package com.jklis.data.service.commons.utilities;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import com.jklis.data.service.commons.containers.TwoByteValueContainer;
import com.jklis.data.service.commons.containers.TwoByteValueContainer.Value;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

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

    public static long countValues(TwoByteValueContainer container, Value value) {
        return container.values().stream()
                .filter(v -> v.equals(value))
                .count();
    }

    public static long countFalsePositives(OneByteBoolContainer data,
            TwoByteValueContainer retrievedData) {
        return IntStream.range(0, data.size())
                .filter(i -> isFalsePositive(retrievedData.get(i), data.get(i)))
                .count();
    }

    private static boolean isFalsePositive(Value value, boolean bool) {
        return value.equals(Value.FALSE) && bool
                || value.equals(Value.TRUE) && !bool;
    }

}
