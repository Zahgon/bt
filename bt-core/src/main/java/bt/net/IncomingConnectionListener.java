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

import bt.CountingThreadFactory;
import bt.runtime.Config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class IncomingConnectionListener {

    private static final Logger LOGGER = LoggerFactory.getLogger(IncomingConnectionListener.class);

    private final Set<PeerConnectionAcceptor> connectionAcceptors;

    private final ExecutorService connectionExecutor;

    private final IPeerConnectionPool connectionPool;

    private final Config config;

    private final ExecutorService executor;

    private volatile boolean shutdown;

    public IncomingConnectionListener(Set<PeerConnectionAcceptor> connectionAcceptors, ExecutorService connectionExecutor, IPeerConnectionPool connectionPool, Config config) {
        this.connectionAcceptors = connectionAcceptors;
        this.connectionExecutor = connectionExecutor;
        this.connectionPool = connectionPool;
        this.config = config;
        String threadName = String.format("%d.bt.net.pool.incoming-acceptor", config.getAcceptorPort());
        this.executor = Executors.newFixedThreadPool(connectionAcceptors.size(), CountingThreadFactory.factory(threadName));
    }

    public void startup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void establishConnection(ConnectionRoutine connectionRoutine) {
        connectionExecutor.submit(() -> {
            boolean added = false;
            if (!shutdown) {
                ConnectionResult connectionResult = connectionRoutine.establish();
                if (connectionResult.isSuccess()) {
                    if (!shutdown && mightAddConnection()) {
                        PeerConnection established = connectionResult.getConnection();
                        PeerConnection existing = connectionPool.addConnectionIfAbsent(established);
                        added = (established == existing);
                    }
                }
            }
            if (!added) {
                connectionRoutine.cancel();
            }
        });
    }

    private boolean mightAddConnection() {
        return connectionPool.size() < config.getMaxPeerConnections();
    }

    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
