package com.hospital.model;

public class Request {
    private Requester requester;
    private Medication medication;
    private long timestamp;

    public Request(Requester requester, Medication medication, long timestamp) {
        this.requester = requester;
        this.medication = medication;
        this.timestamp = timestamp;
    }

    public Requester getRequester() {
        return requester;
    }

    public Medication getMedication() {
        return medication;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
