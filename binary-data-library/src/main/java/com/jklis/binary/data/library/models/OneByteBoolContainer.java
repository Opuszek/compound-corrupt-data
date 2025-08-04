package com.jklis.binary.data.library.models;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

// A cheap and cheerfull container holding 8 boolean values within a single byte
public class OneByteBoolContainer {

    private byte bitData = 0b00000000;
    private static final int SIZE = 8;
    
    public OneByteBoolContainer() {
    }

    public OneByteBoolContainer(byte bitData) {
        this.bitData = bitData;
    }

    public OneByteBoolContainer(boolean[] bitData) {
        if (bitData.length > 8) {
            throw new IllegalArgumentException("BoolVector can store only 8 booleans");
        }

        for (int i = 0; i < 8; i++) {
            this.bitData <<= 1;
            if (bitData.length > i) {
                this.bitData += bitData[i] ? 1 : 0;
            }
        }
    }
    
    public boolean[] toBoolArray() {
        boolean[] result = new boolean[8];
        for (int i=0; i<SIZE; i++) {
            result[i] = get(i);
        }
        return result;
    }

    public boolean get(int i) {
        if (i < 0 || i > 7) {
            throw new IndexOutOfBoundsException("BoolVector can store only 8 booleans");
        }
        char mask = (char) (0b10000000 >> i);
        return (char) (mask & bitData) != 0b00000000;
    }

    public int size() {
        return SIZE;
    }

    @Override
    public String toString() {
        return IntStream.range(0, SIZE)
                .mapToObj(i -> get(i) ? "T" : "F")
                .collect(Collectors.joining(" "));
    }

}
