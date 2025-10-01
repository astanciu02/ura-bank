package com.example.urabank.model;
import java.time.LocalDateTime;

public class Client extends Person {
    private final String clientID;
    private final LocalDateTime joinDate;

    public Client(String firstName, String lastName, String clientID) {
        super(firstName, lastName);
        this.clientID = clientID;
        this.joinDate = LocalDateTime.now();
    }

    //getteri (doar read-only)
    public String getClientID() {
        return clientID;
    }
    public LocalDateTime getJoinDate() {
        return joinDate;
    }
    @Override

    public String toString() {
        return super.toString() + " (ClientID: " + clientID + ")";
    }
}
