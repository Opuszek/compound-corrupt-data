package com.jklis.data.service.commons.configuration.containers;

import com.jklis.data.service.commons.containers.TwoByteValueContainer;
import com.jklis.data.service.commons.containers.TwoByteValueContainer.Value;
import static com.jklis.data.service.commons.containers.TwoByteValueContainer.Value.FALSE;
import static com.jklis.data.service.commons.containers.TwoByteValueContainer.Value.TRUE;
import static com.jklis.data.service.commons.containers.TwoByteValueContainer.Value.UNKNOWN;
import static com.jklis.data.service.commons.containers.TwoByteValueContainer.Value.EMPTY;
import java.util.stream.Stream;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class TwoByteValueContainerTest {

    @ParameterizedTest
    @MethodSource("testData")
    public void TwoByteValueContainerStoresAndReturnsValues(Value... testData) {
        TwoByteValueContainer tbc = new TwoByteValueContainer(testData);
        for (int i = 0; i < tbc.size(); i++) {
            if (i < testData.length) {
                assertThat(tbc.get(i), is(testData[i]));
            } else {
                assertThat(tbc.get(i), is(EMPTY));
            }
        }
    }

    @Test
    public void TwoByteValueContainerThrowsExceptionIfConstructedWithTooBigAnArray() {
        Value[] tooLongData = {TRUE, FALSE, TRUE, UNKNOWN, UNKNOWN, TRUE, FALSE, FALSE, UNKNOWN};
        assertThrows(IllegalArgumentException.class, () -> new TwoByteValueContainer(tooLongData));
    }

    @Test
    public void TwoByteValueContainerThrowsExceptionAtAttemptToGetOutOfBountValue() {
        TwoByteValueContainer bv = new TwoByteValueContainer();
        assertThrows(IndexOutOfBoundsException.class, () -> bv.get(bv.size()));
    }

    private static Stream<Arguments> testData() {
        return Stream.of(Arguments.of((Object) new Value[]{
            TRUE, FALSE, TRUE, UNKNOWN, UNKNOWN, TRUE, FALSE, EMPTY
        }
        ),
                Arguments.of((Object) new Value[]{
            TRUE, FALSE, TRUE, TRUE, TRUE, TRUE, EMPTY, TRUE
        }
                ),
                Arguments.of((Object) new Value[]{
            EMPTY, EMPTY, EMPTY, EMPTY, EMPTY, EMPTY, EMPTY, EMPTY
        }
                ),
                Arguments.of((Object) new Value[]{
            TRUE, FALSE, TRUE, UNKNOWN, UNKNOWN
        }
                ),
                Arguments.of((Object) new Value[]{
            TRUE
        }
                ),
                Arguments.of((Object) new Value[]{
            EMPTY
        }
                ),
                Arguments.of(
                        (Object) new Value[]{}
                )
        );
    }

}
