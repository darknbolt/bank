package org.backend.enums;

public enum Status {
    ONLINE("Currently Online"),
    AWAY("Currently Away"),
    BUSY("Currently Busy"),
    OFFLINE("Currently Offline");

    private String description;

    Status(String description) {
        this.description = description;
    }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
