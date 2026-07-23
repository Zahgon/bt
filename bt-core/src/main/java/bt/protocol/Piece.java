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
package bt.protocol;

import bt.torrent.data.BlockReader;
import com.google.common.base.MoreObjects;
import java.nio.ByteBuffer;
import java.util.Objects;

/**
 * @since 1.0
 */
public final class Piece implements Message {

    private final int pieceIndex;

    private final int offset;

    private final int length;

    private final BlockReader reader;

    // TODO: using BlockReader here is sloppy... just temporary
    public Piece(int pieceIndex, int offset, int length, BlockReader reader) throws InvalidMessageException {
        if (pieceIndex < 0 || offset < 0 || length <= 0) {
            throw new InvalidMessageException("Invalid arguments: piece index (" + pieceIndex + "), offset (" + offset + "), block length (" + length + ")");
        }
        this.pieceIndex = pieceIndex;
        this.offset = offset;
        this.length = length;
        this.reader = reader;
    }

    // TODO: Temporary (used only for incoming pieces)
    public Piece(int pieceIndex, int offset, int length) throws InvalidMessageException {
        if (pieceIndex < 0 || offset < 0 || length <= 0) {
            throw new InvalidMessageException("Invalid arguments: piece index (" + pieceIndex + "), offset (" + offset + "), block length (" + length + ")");
        }
        this.pieceIndex = pieceIndex;
        this.offset = offset;
        this.length = length;
        this.reader = null;
    }

    public int getPieceIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean writeBlockTo(ByteBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getMessageId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
