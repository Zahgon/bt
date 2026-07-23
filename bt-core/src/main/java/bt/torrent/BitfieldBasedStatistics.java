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
package bt.torrent;

import bt.data.Bitfield;
import bt.data.PeerBitfield;
import bt.net.ConnectionKey;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicIntegerArray;

/**
 * Acts as a storage for peers' bitfields and provides aggregate piece statistics.
 * This class is thread-safe.
 *
 * @since 1.0
 */
public class BitfieldBasedStatistics implements PieceStatistics {

    private final Bitfield localBitfield;

    private final ConcurrentMap<ConnectionKey, PeerBitfield> peerBitfields;

    private final AtomicIntegerArray pieceTotals;

    /**
     * Create statistics, based on the local peer's bitfield.
     *
     * @since 1.0
     */
    public BitfieldBasedStatistics(Bitfield localBitfield) {
        this.localBitfield = localBitfield;
        this.peerBitfields = new ConcurrentHashMap<>();
        this.pieceTotals = new AtomicIntegerArray(localBitfield.getPiecesTotal());
    }

    public void addBitfield(ConnectionKey connectionKey, PeerBitfield bitfield) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeBitfield(ConnectionKey connectionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateBitfieldLength(Bitfield bitfield) {
        if (bitfield.getPiecesTotal() != pieceTotals.length()) {
            throw new IllegalArgumentException("Bitfield has invalid length (" + bitfield.getPiecesTotal() + "). Expected number of pieces: " + pieceTotals.length());
        }
    }

    public void addPiece(ConnectionKey connectionKey, Integer pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void markPieceVerified(PeerBitfield bitfield, Integer pieceIndex) {
        if (bitfield.markPeerPieceVerified(pieceIndex)) {
            pieceTotals.getAndIncrement(pieceIndex);
        }
    }

    public Optional<PeerBitfield> getPeerBitfield(ConnectionKey connectionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getCount(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPiecesTotal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
