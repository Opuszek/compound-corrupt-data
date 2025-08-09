package com.jklis.data.service.commons.kafka.messages;

public class FaultyData extends Data<byte[]> {
    
    public FaultyData() {
        super();
    }

    public FaultyData(String name, byte[] value) {
        super(name, value);
    }

}
