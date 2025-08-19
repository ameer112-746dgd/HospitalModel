package com.hospital.model;

import com.hospital.model.Medication;
import com.hospital.model.Request;
import com.hospital.model.Dispensing;
import java.util.*;

public class Pharmacy {
    private Map<String, Medication> inventory = new HashMap<>();
    private List<Request> requestQueue = new ArrayList<>();
    private Dispensing strategy;

    public Pharmacy(Dispensing strategy) {
        this.strategy = strategy;
    }

    public void addMedication(Medication medication) {
        inventory.put(medication.getName(), medication);
    }

    public void addRequest(Request request) {
        requestQueue.add(request);
    }

    public String processNextRequest() {
        Request next = strategy.dispense(requestQueue);
        if (next == null) return "No requests pending.";

        Medication med = inventory.get(next.getMedication().getName());
        if (med == null || med.getStock() <= 0) {
            requestQueue.remove(next);
            return "Medication out of stock";
        }

        med.reduceStock();
        requestQueue.remove(next);
        return "Dispensed " + med.getName() + " to " + next.getRequester().getName();
    }
}
