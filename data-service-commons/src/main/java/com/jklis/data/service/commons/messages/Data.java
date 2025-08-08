package com.jklis.data.service.commons.messages;

public class Data {

    private String name;
    private byte[] value;

    public Data() {
    }

    public Data(String name, byte[] value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public byte[] getValue() {
        return value;
    }

    public void setValue(byte[] value) {
        this.value = value;
    }

}
