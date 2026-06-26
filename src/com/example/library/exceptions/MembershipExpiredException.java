package com.example.library.exceptions;

public class MembershipExpiredException extends MemberException {
    public MembershipExpiredException(String memberId) {
        super("Membership expired for member: " + memberId);
    }
}
