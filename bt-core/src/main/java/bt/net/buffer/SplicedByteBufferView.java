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

import bt.protocol.Protocols;
import com.google.common.base.MoreObjects;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;

public class SplicedByteBufferView implements ByteBufferView {

    private final ByteBuffer left;

    private final ByteBuffer right;

    private final int leftOffset;

    private final int leftLimit;

    private final int leftCapacity;

    private final int rightOffset;

    private final int rightLimit;

    private int position;

    private int limit;

    private int capacity;

    private final byte[] shortBytes;

    private final byte[] intBytes;

    public SplicedByteBufferView(ByteBuffer left, ByteBuffer right) {
        this(left, right, 0, left.remaining() + right.remaining(), left.remaining() + right.remaining(), left.position(), left.limit(), right.position(), right.limit());
        // mandate that the order is BE, otherwise it will be impossible to read multi-byte numbers,
        // that sit on the boundary of two buffers
        if (left.order() != ByteOrder.BIG_ENDIAN || right.order() != ByteOrder.BIG_ENDIAN) {
            throw new IllegalArgumentException("Byte order must be big-endian for both buffers");
        }
    }

    private SplicedByteBufferView(ByteBuffer left, ByteBuffer right, int position, int limit, int capacity, int leftOffset, int leftLimit, int rightOffset, int rightLimit) {
        this.left = left;
        this.right = right;
        this.position = position;
        this.leftOffset = leftOffset;
        this.leftLimit = leftLimit;
        this.leftCapacity = leftLimit - leftOffset;
        this.rightOffset = rightOffset;
        this.rightLimit = rightLimit;
        this.limit = limit;
        this.capacity = capacity;
        this.shortBytes = new byte[Short.BYTES];
        this.intBytes = new byte[Integer.BYTES];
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

    private void readBytes(byte[] dst) {
        if (limit - position < dst.length) {
            throw new IllegalArgumentException("Insufficient space: " + (limit - position) + " < " + dst.length);
        }
        if (left.remaining() >= dst.length) {
            left.get(dst);
        } else if (!left.hasRemaining()) {
            right.get(dst);
        } else {
            // combine from two buffers
            int bytesFromLeft = left.remaining();
            int bytesFromRight = dst.length - left.remaining();
            left.get(dst, 0, left.remaining());
            right.get(dst, bytesFromLeft, bytesFromRight);
        }
        position += dst.length;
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
