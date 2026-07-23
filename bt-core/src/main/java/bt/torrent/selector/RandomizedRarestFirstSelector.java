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
import java.util.Arrays;
import java.util.BitSet;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;

public class RandomizedRarestFirstSelector extends RarestFirstSelector {

    private final Random random;

    private int[] iterationOrder = null;

    public RandomizedRarestFirstSelector() {
        this(null);
    }

    /**
     * Package local constructor for unit tests
     * @param random the random source
     */
    RandomizedRarestFirstSelector(Random random) {
        this.random = random;
    }

    @Override
    public void initSelector(int numPieces) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int[] generateIterationOrder(int numPieces) {
        int[] order = new int[numPieces];
        Arrays.setAll(order, i -> i);
        ShuffleUtils.shuffle(order, random == null ? ThreadLocalRandom.current() : this.random);
        return order;
    }

    @Override
    protected int getIterationIdx(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntStream getNextPieces(BitSet relevantChunks, PieceStatistics pieceStatistics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
