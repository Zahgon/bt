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
package bt.torrent.maker;

import bt.data.digest.SHA1Digester;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ForkJoinPool;
import java.util.stream.Stream;

/**
 * A builder pattern to make torrent files conforming to <a href="https://www.bittorrent.org/beps/bep_0003.html">BEP-003</a>
 */
public class TorrentBuilder {

    private int numHashingThreads = 0;

    private int maxNumOpenFiles = 128;

    private int hashingBufferSize = SHA1Digester.DEFAULT_BUFFER_SIZE;

    private Path rootPath;

    private Set<Path> files;

    private String announce;

    private List<List<String>> announceGroups;

    private String createdBy;

    private Date creationDate;

    // 256kB by default
    private int pieceSize = 1 << 18;

    private boolean isPrivate = false;

    public List<Path> getFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAnnounce() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path getRootPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPieceSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TorrentBuilder addFiles(Path... files) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TorrentBuilder addFile(Path file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void ensureFilesInitialized() {
        if (this.files == null) {
            // preserve order of added files
            this.files = Sets.newLinkedHashSet();
        }
    }

    public TorrentBuilder announce(String announce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TorrentBuilder rootPath(Path rootPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TorrentBuilder pieceSize(int pieceSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCreatedBy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TorrentBuilder createdBy(String createdBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getCreationDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TorrentBuilder creationDate(Date creationDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPrivate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TorrentBuilder privateFlag(boolean isPrivate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxNumOpenFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TorrentBuilder maxNumOpenFiles(int maxNumOpenFiles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumHashingThreads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TorrentBuilder numHashingThreads(int numHashingThreads) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TorrentBuilder addAnnounceGroup(Collection<String> announceGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<List<String>> getAnnounceGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getHashingBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TorrentBuilder hashingBufferSize(int hashingBufferSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
