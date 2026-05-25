package com.sahilbondre.firefly.filetable;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class SerializedPersistableFileTable implements PersistableFileTable, Serializable {

    private static final Kryo kryo = new Kryo();

    private final Map<String, FilePointer> table;

    public SerializedPersistableFileTable() {
        kryo.register(SerializedPersistableFileTable.class);
        kryo.register(HashMap.class);
        kryo.register(FilePointer.class);
        this.table = new HashMap<>();
    }

    public static SerializedPersistableFileTable fromEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SerializedPersistableFileTable fromFile(String filePath) throws FileNotFoundException, KryoException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(byte[] key, FilePointer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FilePointer get(byte[] key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void saveToDisk(String filePath) throws FileNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
