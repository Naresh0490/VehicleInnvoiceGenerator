package com.bridge2;

import java.util.HashMap;

public class RideRepository
{
    private HashMap<String, Ride[]> rideMap = new HashMap<>();

    public void addRides(String userId, Ride[] rides)
    {
        rideMap.put(userId, rides);
    }

    public Ride[] getRides(String userId)
    {
        return rideMap.get(userId);
    }
}