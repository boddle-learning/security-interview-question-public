package com.maplewood.classroom.data;

public enum SortField {
    NAME("name"),
    READING_LEVEL("reading_level DESC");

    final String orderBy;

    SortField(String orderBy) {
        this.orderBy = orderBy;
    }
}
