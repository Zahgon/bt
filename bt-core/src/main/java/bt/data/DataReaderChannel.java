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
package bt.data;

import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.util.BitSet;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * <p><b>Note that this class is not a part of the public API and is a subject to change.</b></p>
 */
public class DataReaderChannel implements ReadableByteChannel {

    private final DataDescriptor dataDescriptor;

    private final LocalBitfield bitfield;

    private final BitSet skipped;

    private final long chunkSize;

    private int position;

    private long remaining;

    private volatile AtomicInteger limit;

    private volatile boolean closed;

    public DataReaderChannel(DataDescriptor dataDescriptor, long chunkSize) {
        this.dataDescriptor = Objects.requireNonNull(dataDescriptor);
        this.bitfield = dataDescriptor.getBitfield();
        this.skipped = bitfield.getSkippedBitmask();
        this.chunkSize = chunkSize;
        this.remaining = chunkSize;
    }

    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void onPieceVerified(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read(ByteBuffer dst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
