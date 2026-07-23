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
import bt.data.range.BlockRange;
import bt.data.range.Ranges;
import bt.data.range.SynchronizedBlockSet;
import bt.data.range.SynchronizedDataRange;
import bt.data.range.SynchronizedRange;
import bt.metainfo.Torrent;
import bt.metainfo.TorrentFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * A utility class for functionality related to pieces
 */
public class PieceUtils {

    public static int calculateNumberOfChunks(long totalSize, long chunkSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<ChunkDescriptor> buildChunkDescriptors(Torrent torrent, long transferBlockSize, long totalSize, long chunkSize, int chunksTotal, List<List<TorrentFile>> pieceNumToFile, Map<StorageUnit, TorrentFile> storageUnitsToFilesMap, List<StorageUnit> nonEmptyStorageUnits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DataRange buildReadWriteDataRange(List<StorageUnit> nonEmptyStorageUnits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ChunkDescriptor buildChunkDescriptor(DataRange data, long transferBlockSize, byte[] checksum) {
        BlockRange<DataRange> blockData = Ranges.blockRange(data, transferBlockSize);
        SynchronizedRange<BlockRange<DataRange>> synchronizedRange = new SynchronizedRange<>(blockData);
        SynchronizedDataRange<BlockRange<DataRange>> synchronizedData = new SynchronizedDataRange<>(synchronizedRange, BlockRange::getDelegate);
        SynchronizedBlockSet synchronizedBlockSet = new SynchronizedBlockSet(blockData.getBlockSet(), synchronizedRange);
        return new DefaultChunkDescriptor(synchronizedData, synchronizedBlockSet, checksum);
    }
}
