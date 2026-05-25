package com.sahilbondre.firefly.log;

import com.sahilbondre.firefly.filetable.FilePointer;
import com.sahilbondre.firefly.model.Segment;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.Paths;

public class FileChannelRandomAccessLog implements RandomAccessLog {

    private final String filePath;

    private final RandomAccessFile randomAccessFile;

    private final FileChannel fileChannel;

    private final FileLock fileLock;

    public FileChannelRandomAccessLog(String filePath) throws IOException {
        this.filePath = filePath;
        this.randomAccessFile = new RandomAccessFile(filePath, "rw");
        this.fileChannel = randomAccessFile.getChannel();
        this.fileLock = fileChannel.lock();
    }

    @Override
    public long size() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFilePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FilePointer append(byte[] message) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] read(long offset, long length) throws IOException, InvalidRangeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Segment readSegment(long offset) throws IOException, InvalidRangeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getLogId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int byteArrayToInt(byte[] bytes) {
        return (bytes[0] << 8) | (bytes[1] & 0xFF);
    }

    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
