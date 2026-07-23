/*
 * Copyright (c) 2016—2021 Andrei Tomashpolskiy and individual contributors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package bt.data.file;

import bt.net.buffer.ByteBufferView;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * This is an LRU cache for open files. It prevents having too many opened files by limiting the total possible opened
 * while minimizing file open/close operation by keeping recently read/written files open.
 */
public class OpenFileCache {

    private static final float LOAD_FACTOR = .75f;

    // maps normalized file name to a storage unit for the file
    private final LinkedHashMap<FileCacheKey, CachedOpenFile> cache;

    /**
     * Construct an LRU cache for managing open files
     *
     * @param maxOpenFiles the max number of permitted open files
     */
    public OpenFileCache(int maxOpenFiles) {
        cache = new SizeLimitedFileCache(maxOpenFiles);
    }

    public int readBlock(FileCacheKey key, ByteBuffer buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readBlockFully(FileCacheKey key, ByteBuffer buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int writeBlock(FileCacheKey key, ByteBuffer buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBlockFully(FileCacheKey key, ByteBuffer buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int writeBlock(FileCacheKey key, ByteBufferView buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBlockFully(FileCacheKey key, ByteBufferView buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long size(FileCacheKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean existsOnFileSystem(FileCacheKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Run a consumer operation on a file. This function is for convenience
     *
     * @param key       the key of the file to run the operation on
     * @param operation the consumer operation to run
     */
    private void runOperationOnOpenFileConsumer(FileCacheKey key, Consumer<CachedOpenFile> operation) {
        runOperationOnOpenFile(key, cof -> {
            operation.accept(cof);
            return null;
        });
    }

    /**
     * Run an consumer operation on a file. This function handles locking to ensure that the operation is safely run
     *
     * @param key       the key of the file to run the operation on
     * @param operation the operation to run
     * @return the result of the operation
     */
    private <T> T runOperationOnOpenFile(FileCacheKey key, Function<CachedOpenFile, T> operation) {
        CachedOpenFile operationFile = null;
        boolean gotLock = false;
        try {
            synchronized (this) {
                operationFile = cache.computeIfAbsent(key, k -> new CachedOpenFile(k.getFile(), k.getCapacity()));
                // get lock in synchronized block to ensure closed cannot be called by another thread before we get the read lock
                operationFile.lockForIoOperation();
                gotLock = true;
            }
            return operation.apply(operationFile);
        } finally {
            if (gotLock)
                operationFile.unlockForIoOperation();
        }
    }

    public void close(FileCacheKey key) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A size limited cache for open files to avoid excessive open/close calls.
     */
    static class SizeLimitedFileCache extends LinkedHashMap<FileCacheKey, CachedOpenFile> {

        private final int maxOpenFiles;

        public SizeLimitedFileCache(int maxOpenFiles) {
            super((int) Math.ceil(maxOpenFiles / LOAD_FACTOR), LOAD_FACTOR, true);
            this.maxOpenFiles = maxOpenFiles;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<FileCacheKey, CachedOpenFile> eldest) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
