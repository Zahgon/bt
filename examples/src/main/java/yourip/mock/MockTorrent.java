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
package yourip.mock;

import bt.metainfo.Torrent;
import bt.metainfo.TorrentFile;
import bt.metainfo.TorrentId;
import bt.metainfo.TorrentSource;
import bt.tracker.AnnounceKey;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class MockTorrent implements Torrent {

    private static final byte[] id = new byte[20];

    private static final TorrentFile file = new TorrentFile() {

        @Override
        public long getSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<String> getPathElements() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    @Override
    public TorrentSource getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<AnnounceKey> getAnnounceKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TorrentId getTorrentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getChunkSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<byte[]> getChunkHashes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TorrentFile> getFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isPrivate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Instant> getCreationDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getCreatedBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
