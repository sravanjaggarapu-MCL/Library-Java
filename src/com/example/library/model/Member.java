package com.example.library.model;

public class Member {
    private final String id;
    private final String name;
    private final boolean membershipExpired;
    private final double unpaidFines;

    public Member(String id, String name, boolean membershipExpired, double unpaidFines) {
        this.id = id;
        this.name = name;
        this.membershipExpired = membershipExpired;
        this.unpaidFines = unpaidFines;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isMembershipExpired() {
        return membershipExpired;
    }

    public double getUnpaidFines() {
        return unpaidFines;
    }
}
