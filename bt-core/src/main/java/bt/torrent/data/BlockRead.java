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
package bt.torrent.data;

import bt.net.Peer;
import java.util.Optional;

/**
 * Read block command.
 *
 * If {@link #isRejected()} returns true,
 * this means that the request was not accepted by the data worker.
 * If {@link #getError()} is not empty,
 * this means that an exception happened during the request processing.
 * Subsequently, {@link #getReader()} will return {@link Optional#empty()} in both cases.
 *
 * @since 1.0
 */
public class BlockRead {

    static BlockRead ready(Peer peer, int pieceIndex, int offset, int length, BlockReader reader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BlockRead rejected(Peer peer, int pieceIndex, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BlockRead exceptional(Peer peer, Throwable error, int pieceIndex, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Peer peer;

    private int pieceIndex;

    private int offset;

    private int length;

    private Optional<BlockReader> reader;

    private boolean rejected;

    private Optional<Throwable> error;

    private BlockRead(Peer peer, Throwable error, boolean rejected, int pieceIndex, int offset, int length, BlockReader reader) {
        this.peer = peer;
        this.error = Optional.ofNullable(error);
        this.rejected = rejected;
        this.pieceIndex = pieceIndex;
        this.offset = offset;
        this.length = length;
        this.reader = Optional.ofNullable(reader);
    }

    public Peer getPeer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRejected() {
        throw new UnsupportedOperationException("STUB: not implemented");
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

    public Optional<BlockReader> getReader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Throwable> getError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
