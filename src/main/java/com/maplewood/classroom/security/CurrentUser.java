package com.maplewood.classroom.security;

public record CurrentUser(long id, String role) {

    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }
}
