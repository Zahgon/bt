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

import bt.data.LocalBitfield;
import bt.data.PeerBitfield;
import bt.net.ConnectionKey;
import bt.torrent.BitfieldBasedStatistics;
import bt.torrent.selector.ShuffleUtils;
import bt.torrent.selector.ValidatingSelector;
import com.google.common.base.MoreObjects;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.BitSet;
import java.util.Queue;

class Assignment {

    private final int maxSimultaneouslyAssignedPieces;

    enum Status {

        ACTIVE, TIMEOUT
    }

    private final LocalBitfield localBitfield;

    private final ConnectionKey connectionKey;

    private final ValidatingSelector selector;

    private final BitfieldBasedStatistics pieceStatistics;

    private final Assignments assignments;

    private final Queue<Integer> pieces;

    private ConnectionState connectionState;

    private final Duration limit;

    private long started;

    private long checked;

    private boolean aborted;

    Assignment(ConnectionKey connectionKey, int maxSimultaneouslyAssignedPieces, Duration limit, ValidatingSelector selector, LocalBitfield localBitfield, BitfieldBasedStatistics pieceStatistics, Assignments assignments) {
        this.localBitfield = localBitfield;
        this.connectionKey = connectionKey;
        this.selector = selector;
        this.pieceStatistics = pieceStatistics;
        this.assignments = assignments;
        this.maxSimultaneouslyAssignedPieces = maxSimultaneouslyAssignedPieces;
        this.limit = limit;
        this.pieces = new ArrayDeque<>();
        claimPiecesIfNeeded();
    }

    ConnectionKey getConnectionKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Queue<Integer> getPieces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void claimPiecesIfNeeded() {
        if (pieces.size() < maxSimultaneouslyAssignedPieces) {
            final int numPiecesToAdd = maxSimultaneouslyAssignedPieces - pieces.size();
            PeerBitfield peerBitfield = pieceStatistics.getPeerBitfield(connectionKey).get();
            if (!assignments.isEndgame()) {
                //returns a copy
                BitSet relevantPieces = peerBitfield.getBitmask();
                localBitfield.removeVerifiedPiecesFromBitset(relevantPieces);
                selector.getNextPieces(peerBitfield, pieceStatistics).filter(pieceIndex -> assignments.claim(pieceIndex)).limit(numPiecesToAdd).forEach(pieceIndex -> pieces.add(pieceIndex));
            } else {
                // randomize order of pieces to keep the number of pieces
                // requested from different peers at the same time to a minimum
                int[] requiredPieces = selector.getNextPieces(peerBitfield, pieceStatistics).toArray();
                ShuffleUtils.shuffle(requiredPieces);
                for (int i = 0; i < Math.min(numPiecesToAdd, requiredPieces.length); i++) {
                    int pieceIndex = requiredPieces[i];
                    if (peerBitfield.isVerified(pieceIndex) && assignments.claim(pieceIndex)) {
                        pieces.add(pieceIndex);
                    }
                }
            }
        }
    }

    boolean isAssigned(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Status getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void start(ConnectionState connectionState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void check() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void finish(Integer pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void abort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
