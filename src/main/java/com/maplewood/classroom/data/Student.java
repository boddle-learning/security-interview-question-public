package com.maplewood.classroom.data;

import java.time.LocalDate;

public record Student(
        long id,
        long classroomId,
        String name,
        LocalDate birthDate,
        String guardianEmail,
        int readingLevel,
        String notes) {}
