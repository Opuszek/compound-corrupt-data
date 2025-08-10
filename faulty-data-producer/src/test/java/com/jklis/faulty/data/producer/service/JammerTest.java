package com.jklis.faulty.data.producer.service;

import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = Jammer.class)
@TestPropertySource(locations = "/application.properties")
public class JammerTest {

    @Autowired
    private Jammer jammer;

    private final static int NUMBER_OF_REPETITIONS = 1024000;
    private final static int PERCENT_CHANCE = 20;
    private static final Logger LOGGER = Logger.getLogger(JammerTest.class.getName());

    @Test
    public void testRandomDistribution() {
        long result = IntStream.range(0, NUMBER_OF_REPETITIONS)
                .filter(n -> jammer.getRandomBoolean(PERCENT_CHANCE))
                .count();
        double onePercent = NUMBER_OF_REPETITIONS / 100;
        double ideal = (PERCENT_CHANCE * onePercent);
        double differenceFromIdeal = Math.abs(result - ideal);
        LOGGER.log(differenceFromIdeal / onePercent < 1 ? Level.FINE : Level.WARNING,
                String.format("Random distribution is %f percent off in %s:",
                        differenceFromIdeal / onePercent, result > ideal ? "positive" : "negative"));
    }

}
