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
package bt.data;

import bt.BtException;
import bt.protocol.BitOrder;
import bt.protocol.Protocols;
import java.util.BitSet;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Status of torrent's data.
 * <p>
 * Instances of this class are thread-safe.
 *
 * @since 1.0
 */
public abstract class Bitfield {

    /**
     * Bitmask indicating availability of pieces.
     * If the n-th bit is set, then the n-th piece is complete and verified.
     */
    protected final BitSet bitmask;

    /**
     * Total number of pieces in torrent.
     */
    protected final int piecesTotal;

    protected final ReadWriteLock lock;

    /**
     * Creates empty bitfield.
     * Useful when peer does not communicate its' bitfield (e.g. when he has no data).
     *
     * @param piecesTotal Total number of pieces in torrent.
     * @since 1.0
     */
    protected Bitfield(int piecesTotal) {
        this(piecesTotal, new BitSet(piecesTotal));
    }

    /**
     * Creates a bitfield for with the bitset initially set to the passed in BitSet
     *
     * @param piecesTotal Total number of pieces in torrent
     * @param bitSet      the initial values of the bitfield
     */
    protected Bitfield(int piecesTotal, BitSet bitSet) {
        this.piecesTotal = piecesTotal;
        this.bitmask = bitSet;
        this.lock = new ReentrantReadWriteLock();
    }

    static int getBitmaskLength(int piecesTotal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitSet getBitmask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] toByteArray(BitOrder bitOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPiecesTotal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPiecesComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPiecesIncomplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isPieceVerified(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean checkAndMarkVerified(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isComplete(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isVerified(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void markVerified(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void validatePieceIndex(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
