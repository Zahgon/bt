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
package bt.torrent.selector;

import bt.protocol.Protocols;
import bt.torrent.PieceStatistics;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * A piece selector that allows chunks to be prioritized. Prioritized pieces can be changed after download is started.
 * Setting new piece priority is thread safe.
 */
public class PrioritizedPieceSelector implements PieceSelector {

    private final PieceSelector delegate;

    private final AtomicReference<BitSet> highPriorityPieces;

    public PrioritizedPieceSelector(PieceSelector delegate) {
        this.delegate = delegate;
        this.highPriorityPieces = new AtomicReference<>(new BitSet(0));
    }

    public void setHighPriorityPieces(BitSet highPriorityPieces) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHighPriorityPiecesIfNull(BitSet highPriorityPieces) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initSelector(int numPieces) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream getNextPieces(BitSet relevantChunks, PieceStatistics pieceStatistics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
