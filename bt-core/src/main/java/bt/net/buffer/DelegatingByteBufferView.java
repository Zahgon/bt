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
package bt.net.buffer;

import com.google.common.base.MoreObjects;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

public class DelegatingByteBufferView implements ByteBufferView {

    private final ByteBuffer delegate;

    public DelegatingByteBufferView(ByteBuffer delegate) {
        this.delegate = delegate;
    }

    @Override
    public int position() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBufferView position(int newPosition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int limit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBufferView limit(int newLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int capacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasRemaining() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int remaining() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public short getShort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBufferView get(byte[] dst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void transferTo(ByteBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int transferTo(FileChannel fc, long offset) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBufferView duplicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
