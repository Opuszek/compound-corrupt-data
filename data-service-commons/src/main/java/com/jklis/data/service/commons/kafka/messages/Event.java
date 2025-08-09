package com.jklis.data.service.commons.kafka.messages;

public class Event {
    
    public Event() {
    }

    public Event(Type type, String value) {
        this.type = type;
        this.value = value;
    }

    private Type type;
    private String value;

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "Event{" + "type=" + type + ", value=" + value + '}';
    }

    public enum Type {
        NEW_FILE,
        EXCEPTION
    }
}
