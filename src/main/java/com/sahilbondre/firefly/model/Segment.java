package com.sahilbondre.firefly.model;

public class Segment {

    public static final int CRC_LENGTH = 2;

    public static final int KEY_SIZE_LENGTH = 2;

    public static final int VALUE_SIZE_LENGTH = 4;

    /**
     * Class representing a segment of the log file.
     * <p>
     * Two big decisions here to save on performance:
     * 1. We're using byte[] instead of ByteBuffer.
     * 2. We're trusting that the byte[] is immutable and hence avoiding copying it.
     * <p>
     * <p>
     * 2 bytes: CRC
     * 2 bytes: Key Size
     * 4 bytes: Value Size
     * n bytes: Key
     * m bytes: Value
     * <p>
     * Note: Value size is four bytes because we're using a 32-bit integer to store the size.
     * Int is 32-bit signed, so we can only store 2^31 - 1 bytes in the value.
     * Hence, the maximum size of the value is 2,147,483,647 bytes or 2.14 GB.
     */
    private final byte[] bytes;

    private Segment(byte[] bytes) {
        this.bytes = bytes;
    }

    public static Segment fromByteArray(byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Segment fromKeyValuePair(byte[] key, byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getKeySize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getValueSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getCrc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isChecksumValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSegmentValid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private byte[] extractBytes(int offset, int length) {
        byte[] result = new byte[length];
        System.arraycopy(bytes, offset, result, 0, length);
        return result;
    }

    private byte[] crc16(byte[] segment) {
        // Initial CRC value
        int crc = 0xFFFF;
        // CRC-16 polynomial
        int polynomial = 0x1021;
        for (int index = CRC_LENGTH; index < segment.length; index++) {
            byte b = segment[index];
            crc ^= (b & 0xFF) << 8;
            for (int i = 0; i < 8; i++) {
                if ((crc & 0x8000) != 0) {
                    crc = (crc << 1) ^ polynomial;
                } else {
                    crc <<= 1;
                }
            }
        }
        return new byte[] { (byte) ((crc >> 8) & 0xFF), (byte) (crc & 0xFF) };
    }

    private byte[] crc16() {
        return crc16(bytes);
    }
}
