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
package bt.processor.magnet;

import bt.event.EventSink;
import bt.metainfo.IMetadataService;
import bt.metainfo.Torrent;
import bt.metainfo.TorrentFile;
import bt.metainfo.TorrentId;
import bt.metainfo.TorrentSource;
import bt.net.InetPeer;
import bt.peer.IPeerRegistry;
import bt.processor.ProcessingStage;
import bt.processor.TerminateOnErrorProcessingStage;
import bt.processor.listener.ProcessingEvent;
import bt.runtime.Config;
import bt.torrent.TorrentDescriptor;
import bt.torrent.TorrentRegistry;
import bt.torrent.messaging.BitfieldCollectingConsumer;
import bt.torrent.messaging.MetadataConsumer;
import bt.tracker.AnnounceKey;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

public class FetchMetadataStage extends TerminateOnErrorProcessingStage<MagnetContext> {

    private IMetadataService metadataService;

    private TorrentRegistry torrentRegistry;

    private IPeerRegistry peerRegistry;

    private EventSink eventSink;

    private Config config;

    public FetchMetadataStage(ProcessingStage<MagnetContext> next, IMetadataService metadataService, TorrentRegistry torrentRegistry, IPeerRegistry peerRegistry, EventSink eventSink, Config config) {
        super(next);
        this.metadataService = metadataService;
        this.torrentRegistry = torrentRegistry;
        this.peerRegistry = peerRegistry;
        this.eventSink = eventSink;
        this.config = config;
    }

    @Override
    protected void doExecute(MagnetContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TorrentDescriptor getDescriptor(TorrentId torrentId) {
        return torrentRegistry.getDescriptor(torrentId).orElseThrow(() -> new IllegalStateException("No descriptor present for torrent ID: " + torrentId));
    }

    private Torrent amendTorrent(Torrent delegate, Optional<String> displayName) {
        Torrent torrent;
        if (displayName.isPresent()) {
            torrent = new Torrent() {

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
            };
        } else {
            torrent = delegate;
        }
        return torrent;
    }

    @Override
    public ProcessingEvent after() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
