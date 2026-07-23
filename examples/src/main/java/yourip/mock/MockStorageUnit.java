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
package yourip.mock;

import bt.data.StorageUnit;
import bt.net.buffer.ByteBufferView;
import java.io.IOException;
import java.nio.ByteBuffer;

public class MockStorageUnit implements StorageUnit {

    @Override
    public int readBlock(ByteBuffer buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readBlockFully(ByteBuffer buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int readBlock(byte[] buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int writeBlock(ByteBuffer buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeBlockFully(ByteBuffer buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int writeBlock(ByteBufferView buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeBlockFully(ByteBufferView buffer, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int writeBlock(byte[] block, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long capacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
