package com.maplewood.classroom.data;

public record User(long id, String email, String passwordHash, String role) {}
