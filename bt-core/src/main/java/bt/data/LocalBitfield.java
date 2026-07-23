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

import bt.metainfo.TorrentFile;
import bt.protocol.Protocols;
import java.util.BitSet;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/**
 * This class represents a bitfield for a local torrent
 */
public abstract class LocalBitfield extends Bitfield {

    /**
     * Bitmask indicating pieces that should be skipped.
     * If the n-th bit is set, then the n-th piece should be skipped.
     */
    private final AtomicReference<BitSet> skipped = new AtomicReference<>();

    private final CountDownLatch latch;

    private final Optional<List<List<CompletableTorrentFile>>> countdownFiles;

    public LocalBitfield(int piecesTotal, List<List<CompletableTorrentFile>> countdownFiles) {
        super(piecesTotal);
        this.latch = new CountDownLatch(piecesTotal);
        this.countdownFiles = Optional.ofNullable(countdownFiles);
    }

    public void markLocalPieceVerified(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void waitForAllPieces() throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void fileFinishedCallback(TorrentFile tf);

    public BitSet getSkippedBitmask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSkippedPieces(BitSet piecesToSkip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPiecesSkipped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPiecesNotSkipped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPiecesRemaining() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void unskip(int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeVerifiedPiecesFromBitset(BitSet bitSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
