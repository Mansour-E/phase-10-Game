package de.sep.gruppe04.phase10shared.objects;

public class Result {
    public final boolean success;
    public final Object value;
    public final Error error;

    public Result(Object value) {
        success = true;
        this.value = value;
        error = null;
    }

    public Result(Error error) {
        success = false;
        value = null;
        this.error = error;
    }
}