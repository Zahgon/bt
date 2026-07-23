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
package bt.net;

import bt.event.EventSink;
import bt.metainfo.TorrentId;
import bt.runtime.Config;
import bt.service.IRuntimeLifecycleBinder;
import com.google.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * <p><b>Note that this class implements a service.
 *  Hence, is not a part of the public API and is a subject to change.</b></p>
 */
public class PeerConnectionPool implements IPeerConnectionPool {

    private static final Logger LOGGER = LoggerFactory.getLogger(PeerConnectionPool.class);

    private Config config;

    private EventSink eventSink;

    private ScheduledExecutorService cleaner;

    private Connections connections;

    private ReentrantLock connectionLock;

    private Duration peerConnectionInactivityThreshold;

    @Inject
    public PeerConnectionPool(EventSink eventSink, IRuntimeLifecycleBinder lifecycleBinder, Config config) {
        this.config = config;
        this.eventSink = eventSink;
        this.peerConnectionInactivityThreshold = config.getPeerConnectionInactivityThreshold();
        this.connections = new Connections();
        this.connectionLock = new ReentrantLock();
        String cleanerThreadName = String.format("%d.bt.net.pool.cleaner", config.getAcceptorPort());
        this.cleaner = Executors.newScheduledThreadPool(1, r -> new Thread(r, cleanerThreadName));
        lifecycleBinder.onStartup("Schedule periodic cleanup of stale peer connections", () -> cleaner.scheduleAtFixedRate(new Cleaner(), 1, 1, TimeUnit.SECONDS));
        lifecycleBinder.onShutdown("Shutdown connection pool", this::shutdown);
    }

    @Override
    public PeerConnection getConnection(Peer peer, TorrentId torrentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PeerConnection getConnection(ConnectionKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visitConnections(TorrentId torrentId, Consumer<PeerConnection> visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PeerConnection addConnectionIfAbsent(PeerConnection newConnection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void checkDuplicateConnections(TorrentId torrentId, Peer peer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<PeerConnection> getConnectionsForAddress(TorrentId torrentId, Peer peer) {
        List<PeerConnection> connectionsWithSameAddress = new ArrayList<>();
        connections.visitConnections(torrentId, connection -> {
            if (connection.isClosed()) {
                return;
            }
            Peer connectionPeer = connection.getRemotePeer();
            if (connectionPeer.getInetAddress().equals(peer.getInetAddress())) {
                connectionsWithSameAddress.add(connection);
            }
        });
        return connectionsWithSameAddress;
    }

    private class Cleaner implements Runnable {

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private void purgeConnection(PeerConnection connection) {
        ConnectionKey connectionKey = new ConnectionKey(connection.getRemotePeer(), connection.getRemotePort(), connection.getTorrentId());
        connections.remove(connectionKey, connection);
        connection.closeQuietly();
        eventSink.firePeerDisconnected(connectionKey);
    }

    private void shutdown() {
        shutdownCleaner();
        connections.visitConnections(PeerConnection::closeQuietly);
    }

    private void shutdownCleaner() {
        cleaner.shutdown();
        try {
            cleaner.awaitTermination(1, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            LOGGER.warn("Interrupted while waiting for the cleaner's shutdown");
        }
        if (!cleaner.isShutdown()) {
            cleaner.shutdownNow();
        }
    }
}

class Connections {

    private ConcurrentMap<ConnectionKey, PeerConnection> connections;

    private ConcurrentMap<TorrentId, Collection<PeerConnection>> connectionsByTorrent;

    Connections() {
        this.connections = new ConcurrentHashMap<>();
        this.connectionsByTorrent = new ConcurrentHashMap<>();
    }

    int count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized boolean remove(ConnectionKey key, PeerConnection connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized PeerConnection putIfAbsent(ConnectionKey key, PeerConnection connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    PeerConnection get(Peer peer, int remotePort, TorrentId torrentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    PeerConnection get(ConnectionKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void visitConnections(Consumer<PeerConnection> visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void visitConnections(TorrentId torrentId, Consumer<PeerConnection> visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
