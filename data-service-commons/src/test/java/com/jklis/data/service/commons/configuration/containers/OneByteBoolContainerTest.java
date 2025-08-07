package com.jklis.data.service.commons.configuration.containers;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.FieldSource;

public class OneByteBoolContainerTest {
    
    private static final boolean[][] testData =  
    {
        {false, true, true, false, true, false, true, false},
        {true, true, true, false, true, false, false, true},
        {false, true, true, false, true, false, true, false},
        {false, true, true, false, true},
        {false, true, true, false, true},
        {false, false, false, false, false},
        {true, true, true, true, true},
        {true},
        {false},
        {}
    };
    
    @ParameterizedTest
    @FieldSource("testData")
    public void OneByteBoolContainerStoresAndReturnsArraysOfBooleans(boolean [] testData) {
        OneByteBoolContainer bv = new OneByteBoolContainer(testData);
        
        for (int i=0; i<bv.size(); i++) {
            if (i<testData.length) {
                assertThat(bv.get(i), is(testData[i]));
            } else {
                assertThat(bv.get(i), is(false));
            }
        }
    }
    
    @Test
    public void OneByteBoolContainerThrowsExceptionIfConstructedWithTooBigAnArray() {
        boolean[] testData = {false, true, true, false, true, false, true, false, true};
        assertThrows(IllegalArgumentException.class, () -> new OneByteBoolContainer(testData));
    }

    @Test
    public void OneByteBoolContainerThrowsExceptionAtAttemptToGetOutOfBountValue() {
        OneByteBoolContainer bv = new OneByteBoolContainer();
        assertThrows(IndexOutOfBoundsException.class, () -> bv.get(bv.size()));
    }

    @Test
    public void OneByteBoolContainerSetsBooleanValue() {
        boolean[] testData = {false, true, true, false, true, false, true, false};
        OneByteBoolContainer container = new OneByteBoolContainer(testData);
        for (int i = 0; i < container.size(); i++) {
            container.set(i, !testData[i]);
            for (int y = 0; y < container.size(); y++) {
                if (y <= i) {
                    assertThat(container.get(y), is(!testData[y]));
                } else {
                    assertThat(container.get(y), is(testData[y]));
                }

            }
        }

    }

}
