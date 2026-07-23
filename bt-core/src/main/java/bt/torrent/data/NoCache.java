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

import bt.data.DataRange;
import bt.metainfo.TorrentId;
import bt.torrent.TorrentRegistry;
import com.google.inject.Inject;
import java.nio.ByteBuffer;

@SuppressWarnings("unused")
public class NoCache implements BlockCache {

    private final TorrentRegistry torrentRegistry;

    @Inject
    public NoCache(TorrentRegistry torrentRegistry) {
        this.torrentRegistry = torrentRegistry;
    }

    @Override
    public BlockReader get(TorrentId torrentId, int pieceIndex, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
