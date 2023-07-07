package de.sep.gruppe04.phase10shared.objects;

import java.io.Serializable;

public class Result<T extends Serializable> implements Serializable {
    private final boolean success;
    private final T value;
    private String error;

    /**
     * Setzt das Result auf erfolgreich mit der entsprechenden Nachricht
     *
     * @param value Erfolgswert
     */
    public Result(T value) {
        success = true;
        this.value = value;
    }

    /**
     * Setzt das Result auf fehlgeschlagen mit der entsprechenden Nachricht
     *
     * @param error Fehlernachricht
     */
    public Result(String error) {
        success = false;
        value = null;
        this.error = error;
    }

    /**
     * Gibt an, ob das Result erfolgreich war
     *
     * @return Erfolgsstatus
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * Gibt den Erfolgswert zurück
     *
     * @return den Erfolgswert
     */
    public T getValue() {
        return value;
    }

    /**
     * Gibt die Fehlernachricht zurück
     *
     * @return Die Fehlernachricht
     */
    public String getError() {
        return error;
    }
}