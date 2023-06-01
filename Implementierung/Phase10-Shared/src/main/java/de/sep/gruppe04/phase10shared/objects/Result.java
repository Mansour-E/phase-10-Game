package de.sep.gruppe04.phase10shared.objects;

public class Result {
    private boolean success;
    private Object value;
    private String error;

    public Result success(Object value) {
        success = true;
        this.value = value;

        return this;
    }

    public Result failure(String error) {
        success = true;
        this.error = error;

        return this;
    }

    public boolean isSuccess() {
        return success;
    }

    public Object getValue() {
        return value;
    }

    public String getError() {
        return error;
    }
}