package com.subei.bt.data.eventBus;


public class EventMessage {
    private int type;
    private Object message;

    public EventMessage(int type, Object message) {
        this.type = type;
        this.message = message;
    }

    @Override
    public String toString() {
        return "type="+type+"--message= "+message;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public Object getMessage() {
        return message;
    }

    public void setMessage(Object message) {
        this.message = message;
    }
}

