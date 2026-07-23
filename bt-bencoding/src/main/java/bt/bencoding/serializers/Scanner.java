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
package bt.bencoding.serializers;

import bt.bencoding.model.BEObject;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

class Scanner {

    private final MemoizingPushbackInputStream source;

    Scanner(byte[] bs) {
        this(new ByteArrayInputStream(bs));
    }

    Scanner(InputStream in) {
        source = new MemoizingPushbackInputStream(in);
    }

    <T extends BEObject> T readObject(BEObjectDecoder<T> builder) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    byte[] getScannedContents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class MemoizingPushbackInputStream extends InputStream {

        private PushbackInputStream delegate;

        private ByteArrayOutputStream buf;

        MemoizingPushbackInputStream(InputStream delegate) {
            this.delegate = new PushbackInputStream(delegate);
            buf = new ByteArrayOutputStream();
        }

        @Override
        public int read() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int peek() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void resetContents() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public byte[] getContents() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
