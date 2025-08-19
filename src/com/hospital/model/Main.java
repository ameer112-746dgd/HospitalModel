package com.hospital.model;

import com.hospital.model.*;
import com.hospital.model.Pharmacy;


public class Main {
    public static void main(String[] args) {

        Pharmacy pharmacy = new Pharmacy(new PriorityDispensing());

        Medication paracetamol = new Medication("Paracetamol", 2);
        Medication amoxicillin = new Medication("paracetamol", 1);
        pharmacy.addMedication(paracetamol);
        pharmacy.addMedication(amoxicillin);

        Requester doctor = new Requester("Dr. Smith", Requester.Role.DOCTOR, 45);
        Requester senior = new Requester("Grandpa Joe", Requester.Role.SENIOR_PATIENT, 75);
        Requester junior = new Requester("John", Requester.Role.JUNIOR_PATIENT, 25);

        // Add requests
        pharmacy.addRequest(new Request(junior, paracetamol, System.currentTimeMillis()));
        pharmacy.addRequest(new Request(senior, paracetamol, System.currentTimeMillis() + 1));
        pharmacy.addRequest(new Request(doctor, paracetamol, System.currentTimeMillis() + 2));
        pharmacy.addRequest(new Request(junior, amoxicillin, System.currentTimeMillis() + 3));

        // Process requests
        System.out.println(pharmacy.processNextRequest());
        System.out.println(pharmacy.processNextRequest());
        System.out.println(pharmacy.processNextRequest());
        System.out.println(pharmacy.processNextRequest());
        System.out.println(pharmacy.processNextRequest()); // No requests left
    }
}