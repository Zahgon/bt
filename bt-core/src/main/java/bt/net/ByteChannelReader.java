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
package bt.net;

import bt.net.buffer.Buffers;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.time.Duration;
import java.util.Objects;
import java.util.Optional;

public class ByteChannelReader {

    private final ReadableByteChannel channel;

    private final Optional<Duration> timeout;

    private final Optional<Duration> waitBetweenReads;

    private final int min;

    private final int limit;

    public static ByteChannelReader forChannel(ReadableByteChannel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteChannelReader withTimeout(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteChannelReader waitBetweenReads(Duration waitBetweenReads) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteChannelReader readExactly(int bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteChannelReader readAtLeast(int minBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteChannelReader readNoMoreThan(int maxBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteChannelReader readBetween(int minBytes, int maxBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ByteChannelReader(ReadableByteChannel channel, Optional<Duration> timeout, Optional<Duration> waitBetweenReads, int min, int limit) {
        if (min < 0 || limit < 0 || limit < min) {
            throw new IllegalArgumentException("Illegal arguments: min (" + min + "), limit (" + limit + ")");
        }
        this.channel = Objects.requireNonNull(channel);
        this.timeout = timeout;
        this.waitBetweenReads = waitBetweenReads;
        this.min = min;
        this.limit = limit;
    }

    public int sync(ByteBuffer buf, byte[] syncToken) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int read(ByteBuffer buf) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long getTimeoutMillis() {
        return timeout.map(Duration::toMillis).orElse(0L);
    }

    private long getWaitBetweenReadsMillis() {
        return waitBetweenReads.map(Duration::toMillis).orElse(0L);
    }

    private void ensureSufficientSpace(ByteBuffer buf) {
        if (buf.remaining() < min) {
            throw new IllegalArgumentException("Insufficient space in buffer: " + buf.remaining() + ", required at least: " + min);
        }
    }
}
