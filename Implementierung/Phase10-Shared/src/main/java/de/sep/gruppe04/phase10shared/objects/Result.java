package de.sep.gruppe04.phase10shared.objects;

import java.io.Serializable;

public class Result implements Serializable {
    private boolean success;
    private String value;
    private String error;

    /**
     * Setzt das Result auf erfolgreich mit der entsprechenden Nachricht
     * @param value Erfolgsnachricht
     * @return Dieses Result
     */
    public Result success(String value) {
        success = true;
        this.value = value;

        return this;
    }

    /**
     * Setzt das Result auf fehlgeschlagen mit der entsprechenden Nachricht
     * @param error Fehlernachricht
     * @return Dieses Result
     */
    public Result failure(String error) {
        success = false;
        this.error = error;

        return this;
    }

    /**
     * Gibt an, ob das Result erfolgreich war
     * @return Erfolgsstatus
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * Gibt die Erfolgsnachricht zurück
     * @return Die Erfolgsnachricht
     */
    public String getValue() {
        return value;
    }

    /**
     * Gibt die Fehlernachricht zurück
     * @return Die Fehlernachricht
     */
    public String getError() {
        return error;
    }
}