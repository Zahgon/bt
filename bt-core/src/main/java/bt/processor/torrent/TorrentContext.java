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
package bt.processor.torrent;

import bt.data.LocalBitfield;
import bt.data.Storage;
import bt.metainfo.Torrent;
import bt.metainfo.TorrentFile;
import bt.metainfo.TorrentId;
import bt.processor.ProcessingContext;
import bt.torrent.BitfieldBasedStatistics;
import bt.torrent.TorrentSessionState;
import bt.torrent.TrackerAnnouncer;
import bt.torrent.callbacks.FileDownloadCompleteCallback;
import bt.torrent.fileselector.FilePrioritySkipSelector;
import bt.torrent.messaging.Assignments;
import bt.torrent.messaging.MessageRouter;
import bt.torrent.selector.PieceSelector;
import bt.torrent.selector.PrioritizedPieceSelector;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Accumulates data, that is specific to standard torrent download/upload.
 *
 * @since 1.3
 */
public class TorrentContext implements ProcessingContext {

    private final PrioritizedPieceSelector pieceSelector;

    // nullable
    private final FilePrioritySkipSelector fileSelector;

    // nullable
    private final FileDownloadCompleteCallback fileCompletionCallback;

    private final Storage storage;

    private final Supplier<Torrent> torrentSupplier;

    /* all of these can be missing, depending on which stage is currently being executed */
    private volatile TorrentId torrentId;

    private volatile Torrent torrent;

    private volatile TorrentSessionState state;

    private volatile MessageRouter router;

    private volatile LocalBitfield bitfield;

    private volatile Assignments assignments;

    private volatile List<TorrentFile> allNonSkippedFiles;

    private volatile BitfieldBasedStatistics pieceStatistics;

    private volatile TrackerAnnouncer announcer;

    public TorrentContext(PieceSelector pieceSelector, FilePrioritySkipSelector fileSelector, FileDownloadCompleteCallback fileCompletionCallback, Storage storage, Supplier<Torrent> torrentSupplier) {
        this.pieceSelector = new PrioritizedPieceSelector(pieceSelector);
        this.fileSelector = fileSelector;
        this.fileCompletionCallback = fileCompletionCallback;
        this.storage = storage;
        this.torrentSupplier = torrentSupplier;
    }

    public TorrentContext(PieceSelector pieceSelector, FilePrioritySkipSelector fileSelector, Storage storage, Supplier<Torrent> torrentSupplier) {
        this(pieceSelector, fileSelector, null, storage, torrentSupplier);
    }

    public TorrentContext(PieceSelector pieceSelector, Storage storage, Supplier<Torrent> torrentSupplier) {
        this(pieceSelector, null, null, storage, torrentSupplier);
    }

    public PrioritizedPieceSelector getPieceSelector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<FilePrioritySkipSelector> getFileSelector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Storage getStorage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Supplier<Torrent> getTorrentSupplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<FileDownloadCompleteCallback> getFileCompletionCallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///////////////////////////////////////////////
    @Override
    public Optional<TorrentId> getTorrentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTorrentId(TorrentId torrentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Torrent> getTorrent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TorrentSessionState> getState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setState(TorrentSessionState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTorrent(Torrent torrent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageRouter getRouter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRouter(MessageRouter router) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalBitfield getBitfield() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBitfield(LocalBitfield bitfield) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Assignments getAssignments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAssignments(Assignments assignments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<List<TorrentFile>> getAllNonSkippedFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllNonSkippedFiles(List<TorrentFile> allNonSkippedFiles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitfieldBasedStatistics getPieceStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPieceStatistics(BitfieldBasedStatistics pieceStatistics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<TrackerAnnouncer> getAnnouncer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAnnouncer(TrackerAnnouncer announcer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
