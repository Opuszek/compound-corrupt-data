package com.jklis.data.service.commons.containers;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

// A cheap and cheerful container holding 8 boolean values within a single byte
public class OneByteBoolContainer {

    private byte bitData = 0b00000000;
    public static final int SIZE = 8;
    
    public OneByteBoolContainer() {
    }

    public OneByteBoolContainer(byte bitData) {
        this.bitData = bitData;
    }

    public OneByteBoolContainer(boolean[] bitData) {
        if (bitData.length > SIZE) {
            throw new IllegalArgumentException("OneByteBoolContainer can store only 8 booleans");
        }

        for (int i = 0; i < SIZE; i++) {
            this.bitData <<= 1;
            if (bitData.length > i) {
                this.bitData += bitData[i] ? 1 : 0;
            }
        }
    }
    
     public byte bitData() {
        return bitData;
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
            throw new IndexOutOfBoundsException("OneByteBoolContainer can store only 8 booleans");
        }
        byte mask = (byte) (0b10000000 >> i);
        return (byte) (mask & bitData) != 0b00000000;
    }

    public void set(int i, boolean value) {
        if (i < 0 || i > 7) {
            throw new IndexOutOfBoundsException("OneByteBoolContainer can store only 8 booleans");
        }
        byte mask = (byte) (0b10000000 >> i);
        if (value)
            bitData = (byte) (bitData | mask);
        else
            bitData = (byte) (bitData & ~mask);
    }

    public int size() {
        return SIZE;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 17 * hash + this.bitData;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final OneByteBoolContainer other = (OneByteBoolContainer) obj;
        return this.bitData == other.bitData;
    }

    @Override
    public String toString() {
        return IntStream.range(0, SIZE)
                .mapToObj(i -> get(i) ? "T" : "F")
                .collect(Collectors.joining(" "));
    }

}
