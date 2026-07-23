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
package bt.data.range;

import bt.net.buffer.ByteBufferView;
import java.nio.ByteBuffer;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Data range synchronized with a shared lock.
 *
 * @since 1.2
 */
public class SynchronizedRange<T extends Range<T>> implements Range<T>, DelegatingRange<T> {

    private final Range<T> delegate;

    /**
     * Shared lock for this range and all its' child subranges
     */
    private final ReadWriteLock lock;

    /**
     * Create a data range synchronized with a private lock.
     *
     * @since 1.2
     */
    public SynchronizedRange(Range<T> delegate) {
        this.delegate = delegate;
        this.lock = new ReentrantReadWriteLock();
    }

    /**
     * Create a data range synchronized with a shared lock.
     *
     * @since 1.2
     */
    private SynchronizedRange(Range<T> delegate, ReadWriteLock lock) {
        this.delegate = delegate;
        this.lock = lock;
    }

    @Override
    public long length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SynchronizedRange<T> getSubrange(long offset, long length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SynchronizedRange<T> getSubrange(long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getBytes(ByteBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putBytes(byte[] block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putBytes(ByteBufferView buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ReadWriteLock getLock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public T getDelegate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
