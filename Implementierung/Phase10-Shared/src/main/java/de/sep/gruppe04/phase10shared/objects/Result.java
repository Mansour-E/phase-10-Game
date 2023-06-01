package de.sep.gruppe04.phase10shared.objects;

import java.io.Serializable;

public class Result implements Serializable {
    private boolean success;
    private String value;
    private String error;

    public Result success(String value) {
        success = true;
        this.value = value;

        return this;
    }

    public Result failure(String error) {
        success = false;
        this.error = error;

        return this;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getValue() {
        return value;
    }

    public String getError() {
        return error;
    }
}