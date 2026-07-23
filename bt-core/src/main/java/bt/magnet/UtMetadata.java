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
package bt.magnet;

import bt.protocol.extended.ExtendedMessage;
import java.util.Objects;
import java.util.Optional;

/**
 * BEP-9 extension message.
 *
 * @since 1.3
 */
public class UtMetadata extends ExtendedMessage {

    /**
     * @since 1.3
     */
    public enum Type {

        /**
         * @since 1.3
         */
        REQUEST(0),
        /**
         * @since 1.3
         */
        DATA(1),
        /**
         * @since 1.3
         */
        REJECT(2);

        private final int id;

        Type(int id) {
            this.id = id;
        }

        int id() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static Type forId(int id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final String id = "ut_metadata";

    private static final String messageTypeField = "msg_type";

    private static final String pieceIndexField = "piece";

    private static final String totalSizeField = "total_size";

    static String id() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String messageTypeField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String pieceIndexField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String totalSizeField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UtMetadata request(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UtMetadata data(int pieceIndex, int totalSize, byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UtMetadata reject(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Type type;

    private final int pieceIndex;

    private final Optional<Integer> totalSize;

    private final Optional<byte[]> data;

    UtMetadata(Type type, int pieceIndex) {
        this(type, pieceIndex, null, null);
    }

    UtMetadata(Type type, int pieceIndex, Integer totalSize, byte[] data) {
        if (pieceIndex < 0) {
            throw new IllegalArgumentException("Invalid piece index: " + pieceIndex);
        }
        if (totalSize != null && totalSize <= 0) {
            throw new IllegalArgumentException("Invalid total size: " + totalSize);
        }
        this.type = type;
        this.pieceIndex = pieceIndex;
        this.totalSize = Optional.ofNullable(totalSize);
        this.data = Optional.ofNullable(data);
    }

    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPieceIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<byte[]> getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Integer> getTotalSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
