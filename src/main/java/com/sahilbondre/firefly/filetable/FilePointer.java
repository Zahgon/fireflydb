package com.sahilbondre.firefly.filetable;

import java.util.Objects;

public class FilePointer {

    private String fileName;

    private long offset;

    public FilePointer(String fileName, long offset) {
        this.fileName = fileName;
        this.offset = offset;
    }

    public FilePointer() {
    }

    public String getFileName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFileName(String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOffset(long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
