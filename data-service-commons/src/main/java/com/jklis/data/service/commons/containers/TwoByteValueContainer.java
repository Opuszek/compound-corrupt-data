package com.jklis.data.service.commons.containers;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

// A cheap and cheerful container holding 8 values within two bytes.
// Each value is either true, false, unknown or empty
public class TwoByteValueContainer {

    private char bitData = 0b0000000000000000;
    public static final int SIZE = 8;

    public TwoByteValueContainer() {
    }

    public TwoByteValueContainer(char bitData) {
        this.bitData = bitData;
    }
    
    public TwoByteValueContainer(Value... values) {
        if (values.length > SIZE) {
            throw new IllegalArgumentException(
                    String.format("TwoByteValueContainer can store only %d values", SIZE)
            );
        }

        for (int i = 0; i < SIZE; i++) {
            this.bitData <<= 2;
            if (values.length > i) {
                this.bitData += Value.encode(values[i]);
            } else {
                this.bitData += Value.encode(Value.EMPTY);
            }
        }
    }
    
    public char bitData() {
        return bitData;
    }
    
    public List<Value> values() {
        return IntStream.range(0, SIZE)
                .mapToObj(this::get)
                .collect(Collectors.toList());
    }

    public Value get(int i) {
        if (i < 0 || i > 7) {
            throw new IndexOutOfBoundsException(
                    String.format("TwoByteValueContainer can store only %d values", SIZE)
            );
        }
        int shiftsToEnd = SIZE - 1;
        char mask = (char) (0b1100000000000000 >> i * 2);
        return Value.decode((byte) ((mask & bitData) >> (shiftsToEnd - i) * 2));
    }

    public int size() {
        return SIZE;
    }

    @Override
    public String toString() {
        return IntStream.range(0, SIZE)
                .mapToObj(i -> get(i).toString())
                .collect(Collectors.joining(" "));
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 89 * hash + this.bitData;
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
        final TwoByteValueContainer other = (TwoByteValueContainer) obj;
        return this.bitData == other.bitData;
    }

    public enum Value {
        TRUE((byte) 0b11, 'T'),
        FALSE((byte) 0b10, 'F'),
        UNKNOWN((byte) 0b01, 'U'),
        EMPTY((byte) 0b00, 'X');

        private final byte code;
        private final char display;

        private Value(byte code, char display) {
            this.code = code;
            this.display = display;
        }

        private static byte encode(Value value) {
            return value.code;
        }

        private static Value decode(byte code) {
            for (Value value : Value.values()) {
                if (value.code == code) {
                    return value;
                }
            }
            throw new IllegalArgumentException("A value cannot be decoded.");
        }

        @Override
        public String toString() {
            return Character.toString(this.display);
        }
    }

}
