package com.jklis.data.service.commons.kafka.messages;

public class AnalyzedData extends Data<char[]> {

    public AnalyzedData() {
        super();
    }
        
    public AnalyzedData(String name, char[] value) {
        super(name, value);
    }

}
