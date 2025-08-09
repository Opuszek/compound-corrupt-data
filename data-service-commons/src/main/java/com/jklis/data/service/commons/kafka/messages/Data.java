package com.jklis.data.service.commons.kafka.messages;

public abstract class Data<T> {

    private String name;
    private T value;

    public Data() {
    }

    public Data(String name, T value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

}
