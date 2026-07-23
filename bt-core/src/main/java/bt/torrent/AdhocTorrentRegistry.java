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
package bt.torrent;

import bt.data.IDataDescriptorFactory;
import bt.data.Storage;
import bt.event.EventSource;
import bt.metainfo.Torrent;
import bt.metainfo.TorrentId;
import bt.torrent.callbacks.FileDownloadCompleteCallback;
import com.google.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * Simple in-memory torrent registry, that creates new descriptors upon request.
 *
 * <p><b>Note that this class implements a service.
 * Hence, is not a part of the public API and is a subject to change.</b></p>
 */
public class AdhocTorrentRegistry implements TorrentRegistry {

    private static final Logger LOGGER = LoggerFactory.getLogger(AdhocTorrentRegistry.class);

    private IDataDescriptorFactory dataDescriptorFactory;

    private Set<TorrentId> torrentIds;

    private ConcurrentMap<TorrentId, Torrent> torrents;

    private ConcurrentMap<TorrentId, DefaultTorrentDescriptor> descriptors;

    @Inject
    public AdhocTorrentRegistry(IDataDescriptorFactory dataDescriptorFactory, EventSource eventSource) {
        this.dataDescriptorFactory = dataDescriptorFactory;
        this.torrentIds = ConcurrentHashMap.newKeySet();
        this.torrents = new ConcurrentHashMap<>();
        this.descriptors = new ConcurrentHashMap<>();
        eventSource.onTorrentStopped(null, e -> unregister(e.getTorrentId()));
    }

    @Override
    public Collection<Torrent> getTorrents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<TorrentId> getTorrentIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Torrent> getTorrent(TorrentId torrentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TorrentDescriptor> getDescriptor(Torrent torrent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TorrentDescriptor> getDescriptor(TorrentId torrentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TorrentDescriptor getOrCreateDescriptor(Torrent torrent, Storage storage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TorrentDescriptor register(Torrent torrent, Storage storage, FileDownloadCompleteCallback completedFileCallbacks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TorrentDescriptor register(TorrentId torrentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSupportedAndActive(TorrentId torrentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void unregister(TorrentId torrentId) {
        torrentIds.remove(torrentId);
        torrents.remove(torrentId);
        DefaultTorrentDescriptor torrentDescriptor = descriptors.remove(torrentId);
        if (torrentDescriptor != null) {
            try {
                if (torrentDescriptor.getDataDescriptor() != null) {
                    torrentDescriptor.getDataDescriptor().close();
                }
            } catch (IOException e) {
                LOGGER.error("closing DataDescriptor error, torrentId: {}", torrentId, e);
            }
        }
    }

    @Override
    public void registerSessionState(TorrentId torrentId, TorrentSessionState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
