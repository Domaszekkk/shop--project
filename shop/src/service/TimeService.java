package service;


import java.time.Instant;

public class TimeService {
    public Instant getCurrentTime() {
        return Instant.now();
    }
}