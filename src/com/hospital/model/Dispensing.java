package com.hospital.model;

import com.hospital.model.Request;
import java.util.List;

public interface Dispensing {
    Request dispense(List<Request> requests);
}
