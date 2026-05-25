package com.sahilbondre.firefly;

import com.sahilbondre.firefly.filetable.FilePointer;
import com.sahilbondre.firefly.filetable.PersistableFileTable;
import com.sahilbondre.firefly.filetable.SerializedPersistableFileTable;
import com.sahilbondre.firefly.log.FileChannelRandomAccessLog;
import com.sahilbondre.firefly.log.RandomAccessLog;
import com.sahilbondre.firefly.model.Segment;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FireflyDB {

    private static final Map<String, FireflyDB> instances = new HashMap<>();

    private static final String NOT_STARTED_ERROR_MESSAGE = "FireflyDB is not started.";

    // 4 GB
    private static final long MAX_LOG_SIZE = 4 * 1024 * 1024 * 1024L;

    private final String folderPath;

    private final String fileTablePath;

    private final Map<Integer, RandomAccessLog> logMap = new HashMap<>();

    private RandomAccessLog activeLog;

    private boolean isStarted = false;

    private PersistableFileTable fileTable;

    private FireflyDB(String folderPath) {
        this.folderPath = folderPath;
        this.fileTablePath = folderPath + "/map.kryo";
    }

    public static synchronized FireflyDB getInstance(String folderPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isNumeric(String str) {
        return str.matches("\\d+");
    }

    public String getFolderPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void start() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void stop() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void set(byte[] key, byte[] value) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void moveToNewActiveLog() throws IOException {
        // Create a new log
        int nextActiveLogId = activeLog == null ? 1 : activeLog.getLogId() + 1;
        RandomAccessLog nextActiveLog = new FileChannelRandomAccessLog(folderPath + "/" + nextActiveLogId + ".log");
        // Update logMap
        logMap.put(nextActiveLogId, nextActiveLog);
        activeLog = nextActiveLog;
    }

    public byte[] get(byte[] key) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void compaction() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void closeAllLogMapsIfOpen() {
        for (RandomAccessLog log : logMap.values()) {
            try {
                log.close();
            } catch (IOException ignored) {
                // Ignore
            }
        }
    }

    private void orphanizeLog(RandomAccessLog log) throws IOException {
        log.close();
        // rename all stale logs and add underscore before file name
        Path oldPath = Paths.get(log.getFilePath());
        Path dir = oldPath.getParent();
        Path newPath = Paths.get(dir.toString(), "_" + oldPath.getFileName().toString());
        Files.move(oldPath, newPath, StandardCopyOption.REPLACE_EXISTING);
    }

    private List<RandomAccessLog> getRandomAccessLogsFromDir(String dir) throws IOException {
        List<RandomAccessLog> logs = new ArrayList<>();
        Files.walkFileTree(Paths.get(dir), new SimpleFileVisitor<>() {

            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        // Sort the logs in descending order
        logs.sort((o1, o2) -> {
            int o1Id = Integer.parseInt(o1.getFilePath().substring(o1.getFilePath().lastIndexOf("/") + 1, o1.getFilePath().length() - 4));
            int o2Id = Integer.parseInt(o2.getFilePath().substring(o2.getFilePath().lastIndexOf("/") + 1, o2.getFilePath().length() - 4));
            return Integer.compare(o2Id, o1Id);
        });
        return logs;
    }
}
