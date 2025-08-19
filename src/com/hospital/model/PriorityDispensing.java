package com.hospital.model;

import com.hospital.model.Request;
import com.hospital.model.Requester;
import java.util.Comparator;
import java.util.List;

public class PriorityDispensing implements Dispensing {
    @Override
    public Request dispense(List<Request> requests) {
        return requests.stream()
                .min(Comparator
                        .comparing((Request r) -> r.getMedication().getName())
                        .thenComparing(r -> {
                            Requester.Role role = r.getRequester().getRole();
                            if (role == Requester.Role.DOCTOR) return 1;
                            if (role == Requester.Role.SENIOR_PATIENT) return 2;
                            return 3;
                        })
                        .thenComparing(Request::getTimestamp))
                .orElse(null);
    }
}
