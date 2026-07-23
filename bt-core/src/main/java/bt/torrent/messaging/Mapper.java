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
package bt.torrent.messaging;

import java.util.Arrays;
import java.util.Optional;

/**
 * Creates unique keys, that can be tested for equality with each other.
 *
 * @since 1.0
 */
public class Mapper {

    private static final Mapper instance = new Mapper();

    public static Mapper mapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Mapper() {
    }

    public Object buildKey(int pieceIndex, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Optional<Key> decodeKey(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class Key {

        private final int[] key;

        Key(int pieceIndex, int offset, int length) {
            this.key = new int[] { pieceIndex, offset, length };
        }

        int[] getKey() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        int getPieceIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        int getOffset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        int getLength() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
