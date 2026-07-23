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

import bt.torrent.PieceStatistics;
import com.google.common.primitives.Ints;
import java.util.Arrays;
import java.util.BitSet;
import java.util.stream.IntStream;

public class RarestFirstSelector implements PieceSelector {

    public static RarestFirstSelector rarest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RarestFirstSelector randomizedRarest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RarestFirstSelector() {
    }

    @Override
    public IntStream getNextPieces(BitSet relevantChunks, PieceStatistics pieceStatistics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int[] getChunksOrderedByRarity(BitSet relevantChunks, PieceStatistics pieceStatistics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int[] createOrderedReturnPieces(int[] piecePeerCounts, int totalRelevantPieces, int[] sortedOffsetByPieceCount) {
        int[] orderedReturnPieces = new int[totalRelevantPieces];
        for (int i = 0; i < piecePeerCounts.length; i++) {
            final int idx = getIterationIdx(i);
            int pieceCount = piecePeerCounts[idx];
            if (pieceCount > 0) {
                final int bucketOffset = sortedOffsetByPieceCount[pieceCount - 1]++;
                orderedReturnPieces[bucketOffset] = idx;
            }
        }
        return orderedReturnPieces;
    }

    protected int getIterationIdx(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns start and end boundaries for pieces ordered by peer piece count in a flat array
     *
     * @param piecePeerCounts   The array that contains the count of
     * @param maxPeerPieceCount the max number of peers that have the same piece
     * @return the boundary array
     */
    private int[] getPieceBucketOffset(int[] piecePeerCounts, int maxPeerPieceCount) {
        int[] pieceBucketOffset = new int[maxPeerPieceCount + 1];
        for (int pieceCount : piecePeerCounts) pieceBucketOffset[pieceCount]++;
        pieceBucketOffset[0] = 0;
        for (int i = 1; i < pieceBucketOffset.length; i++) {
            pieceBucketOffset[i] += pieceBucketOffset[i - 1];
        }
        return pieceBucketOffset;
    }

    private int[] getPiecePeerCounts(BitSet relevantChunks, PieceStatistics pieceStatistics) {
        int[] piecePeerCounts = new int[pieceStatistics.getPiecesTotal()];
        relevantChunks.stream().forEach(i -> piecePeerCounts[i] = pieceStatistics.getCount(i));
        return piecePeerCounts;
    }
}
