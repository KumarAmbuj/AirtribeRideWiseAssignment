package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RiderService {
    private final List<Rider> riders = new ArrayList<>();

    public void registerRider(Rider rider) {
        riders.add(rider);
    }

    public Optional<Rider> getRiderById(String id) {
        return riders.stream()
                .filter(r -> r.getId().equals(id))
                .findFirst();
    }
    
    public List<Rider> getAllRiders() {
        return riders;
    }
}
