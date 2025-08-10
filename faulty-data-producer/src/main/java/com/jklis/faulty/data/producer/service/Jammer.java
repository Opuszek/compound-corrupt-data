package com.jklis.faulty.data.producer.service;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import java.util.Random;
import java.util.stream.IntStream;

public class Jammer {

    private final static Random random = new Random();

    private Jammer() {
    }

    public static void corruptData(OneByteBoolContainer container) {
        if (container == null) {
            return;
        }
        
        IntStream.range(0, container.size() - 1)
                .filter(i -> !getRandomBoolean(20))
                .forEach(i -> container.set(i, !container.get(i)));
    }

    private static boolean getRandomBoolean(int percentChance) {
        return percentChance < random.nextInt(100);
    }

}
