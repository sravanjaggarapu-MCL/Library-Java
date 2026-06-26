package com.example.library.exceptions;

public class UnpaidFinesException extends MemberException {
    public UnpaidFinesException(String memberId, double amount) {
        super("Member " + memberId + " has unpaid fines totaling $" + amount);
    }
}
