package com.hospital.model;

import com.hospital.model.Request;
import java.util.List;

public class Dispensing2 implements Dispensing {
    @Override
    public Request dispense(List<Request> requests) {
        return requests.stream()
                .min((r1, r2) -> Long.compare(r1.getTimestamp(), r2.getTimestamp()))
                .orElse(null);
    }
}
