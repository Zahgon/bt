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
package bt.metainfo;

import bt.BtException;
import bt.tracker.AnnounceKey;
import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

class DefaultTorrent implements Torrent {

    private static final int CHUNK_HASH_LENGTH = 20;

    private TorrentSource source;

    private Optional<AnnounceKey> announceKey;

    private TorrentId torrentId;

    private String name;

    private long chunkSize;

    private byte[] chunkHashes;

    private long size;

    private List<TorrentFile> files;

    private boolean isPrivate;

    private Optional<Instant> creationDate;

    private Optional<String> createdBy;

    DefaultTorrent(TorrentSource source) {
        this.source = source;
        this.announceKey = Optional.empty();
        this.creationDate = Optional.empty();
        this.createdBy = Optional.empty();
    }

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

    void setAnnounceKey(AnnounceKey announceKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setTorrentId(TorrentId torrentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setChunkSize(long chunkSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setSize(long size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setFiles(List<TorrentFile> files) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setChunkHashes(byte[] chunkHashes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPrivate(boolean isPrivate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCreationDate(Instant creationDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCreatedBy(String createdBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
