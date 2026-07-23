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
package bt.event;

import bt.data.Bitfield;
import bt.metainfo.Torrent;
import bt.metainfo.TorrentId;
import bt.net.ConnectionKey;
import bt.net.Peer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Consumer;

/**
 * Basic implementation of event bus, that connects event producers and listeners.
 * In this implementation all events are delivered synchronously.
 *
 * @since 1.5
 */
public class EventBus implements EventSink, EventSource {

    private static final Logger LOGGER = LoggerFactory.getLogger(EventBus.class);

    private final ConcurrentMap<Class<? extends BaseEvent>, Collection<Consumer<? extends BaseEvent>>> listeners;

    private final ConcurrentMap<TorrentId, ConcurrentMap<Class<? extends BaseEvent>, Collection<Consumer<? extends BaseEvent>>>> listenersOnTorrent;

    private final ReentrantReadWriteLock eventLock;

    private long idSequence;

    public EventBus() {
        this.listeners = new ConcurrentHashMap<>();
        this.listenersOnTorrent = new ConcurrentHashMap<>();
        this.eventLock = new ReentrantReadWriteLock();
    }

    @Override
    public synchronized void firePeerDiscovered(TorrentId torrentId, Peer peer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void firePeerConnected(ConnectionKey connectionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void firePeerDisconnected(ConnectionKey connectionKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void firePeerBitfieldUpdated(TorrentId torrentId, ConnectionKey connectionKey, Bitfield bitfield) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fireTorrentStarted(TorrentId torrentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fireMetadataAvailable(TorrentId torrentId, Torrent torrent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fireTorrentStopped(TorrentId torrentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void firePieceVerified(TorrentId torrentId, int pieceIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean hasListeners(Class<? extends BaseEvent> eventType, TorrentId torrentId) {
        Collection<Consumer<? extends BaseEvent>> listeners = this.listeners.get(eventType);
        if (listeners != null && !listeners.isEmpty()) {
            return true;
        }
        if (torrentId == null) {
            return false;
        }
        ConcurrentMap<Class<? extends BaseEvent>, Collection<Consumer<? extends BaseEvent>>> map = this.listenersOnTorrent.get(torrentId);
        if (map == null) {
            return false;
        }
        listeners = map.get(eventType);
        return listeners != null && !listeners.isEmpty();
    }

    private synchronized long nextId() {
        return ++idSequence;
    }

    private <E extends BaseEvent> void fireEvent(E event, TorrentId torrentId) {
        eventLock.readLock().lock();
        try {
            Collection<Consumer<? extends BaseEvent>> listeners = this.listeners.get(event.getClass());
            doFireEvent(event, listeners, "Firing event: {}. General Listeners count: {}");
            if (torrentId != null) {
                ConcurrentMap<Class<? extends BaseEvent>, Collection<Consumer<? extends BaseEvent>>> map = this.listenersOnTorrent.get(torrentId);
                if (map != null) {
                    listeners = map.get(event.getClass());
                    doFireEvent(event, listeners, "Firing event: {}. Torrent Listeners count: {}");
                }
            }
        } finally {
            eventLock.readLock().unlock();
        }
    }

    private <E extends BaseEvent> void doFireEvent(E event, Collection<Consumer<? extends BaseEvent>> listeners, String s) {
        if (LOGGER.isTraceEnabled()) {
            int count = (listeners == null) ? 0 : listeners.size();
            LOGGER.trace(s, event, count);
        }
        if (listeners != null && !listeners.isEmpty()) {
            for (Consumer<? extends BaseEvent> listener : listeners) {
                @SuppressWarnings("unchecked")
                Consumer<E> _listener = (Consumer<E>) listener;
                _listener.accept(event);
            }
        }
    }

    @Override
    public EventSource onPeerDiscovered(TorrentId torrentId, Consumer<PeerDiscoveredEvent> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EventSource onPeerConnected(TorrentId torrentId, Consumer<PeerConnectedEvent> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EventSource onPeerDisconnected(TorrentId torrentId, Consumer<PeerDisconnectedEvent> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EventSource onPeerBitfieldUpdated(TorrentId torrentId, Consumer<PeerBitfieldUpdatedEvent> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EventSource onTorrentStarted(TorrentId torrentId, Consumer<TorrentStartedEvent> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EventSource onMetadataAvailable(TorrentId torrentId, Consumer<MetadataAvailableEvent> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EventSource onTorrentStopped(TorrentId torrentId, Consumer<TorrentStoppedEvent> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EventSource onPieceVerified(TorrentId torrentId, Consumer<PieceVerifiedEvent> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <E extends BaseEvent> void addListener(Class<E> eventType, TorrentId torrentId, Consumer<E> listener) {
        Collection<Consumer<? extends BaseEvent>> listeners;
        if (torrentId == null) {
            listeners = this.listeners.computeIfAbsent(eventType, key -> ConcurrentHashMap.newKeySet());
        } else {
            listeners = this.listenersOnTorrent.computeIfAbsent(torrentId, key -> new ConcurrentHashMap<>()).computeIfAbsent(eventType, key -> ConcurrentHashMap.newKeySet());
        }
        eventLock.writeLock().lock();
        try {
            Consumer<E> safeListener = event -> {
                try {
                    listener.accept(event);
                } catch (Exception ex) {
                    LOGGER.error("Listener invocation failed", ex);
                }
            };
            listeners.add(safeListener);
        } finally {
            eventLock.writeLock().unlock();
        }
    }
}
