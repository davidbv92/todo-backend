package com.todoapp.backend.exception;

public class TagInUseException extends RuntimeException {
    private final long count;

    public TagInUseException(long count) {
        super("Tag en uso");
        this.count = count;
    }

    public long getCount() {
        return count;
    }
}
