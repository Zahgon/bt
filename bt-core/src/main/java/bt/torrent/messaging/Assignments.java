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
import bt.runtime.Config;
import bt.torrent.BitfieldBasedStatistics;
import bt.torrent.selector.ValidatingSelector;
import java.time.Duration;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class Assignments {

    private final int maxSimultaneouslyAssignedPieces;

    private final Duration maxPieceReceivingTime;

    private final LocalBitfield bitfield;

    private final ValidatingSelector selector;

    private final BitfieldBasedStatistics pieceStatistics;

    private Set<Integer> assignedPieces;

    private Map<ConnectionKey, Assignment> assignments;

    public Assignments(LocalBitfield bitfield, ValidatingSelector selector, BitfieldBasedStatistics pieceStatistics, Config config) {
        this.bitfield = bitfield;
        this.selector = selector;
        this.pieceStatistics = pieceStatistics;
        this.maxPieceReceivingTime = config.getMaxPieceReceivingTime();
        this.maxSimultaneouslyAssignedPieces = config.getMaxSimultaneouslyAssignedPieces();
        this.assignedPieces = new HashSet<>();
        this.assignments = new HashMap<>();
    }

    public Assignment get(ConnectionKey connectionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(Assignment assignment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Assignment> assign(ConnectionKey connectionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean claim(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void finish(Integer pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEndgame() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<ConnectionKey> update(Set<ConnectionKey> ready, Set<ConnectionKey> choking) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean hasInterestingPieces(ConnectionKey connectionKey) {
        Optional<PeerBitfield> peerBitfieldOptional = pieceStatistics.getPeerBitfield(connectionKey);
        if (!peerBitfieldOptional.isPresent()) {
            return false;
        }
        BitSet peerBitfield = peerBitfieldOptional.get().getBitmask();
        BitSet localBitfield = bitfield.getBitmask();
        peerBitfield.andNot(localBitfield);
        return peerBitfield.cardinality() > 0;
    }
}
