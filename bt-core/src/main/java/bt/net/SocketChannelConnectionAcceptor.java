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

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;

/**
 * @since 1.6
 */
public class SocketChannelConnectionAcceptor implements PeerConnectionAcceptor {

    private static final Logger LOGGER = LoggerFactory.getLogger(SocketChannelConnectionAcceptor.class);

    private final Selector selector;

    private final IPeerConnectionFactory connectionFactory;

    private final InetSocketAddress localAddress;

    private ServerSocketChannel serverChannel;

    public SocketChannelConnectionAcceptor(Selector selector, IPeerConnectionFactory connectionFactory, InetSocketAddress localAddress) {
        this.selector = selector;
        this.connectionFactory = connectionFactory;
        this.localAddress = localAddress;
    }

    public InetSocketAddress getLocalAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NetworkInterface getNetworkInterface() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConnectionRoutine accept() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return Local socket channel, used for accepting the incoming connections
     */
    private ServerSocketChannel getServerChannel() throws IOException {
        if (serverChannel == null) {
            ServerSocketChannel _serverChannel = selector.provider().openServerSocketChannel();
            _serverChannel.bind(localAddress);
            _serverChannel.configureBlocking(true);
            serverChannel = _serverChannel;
            LOGGER.info("Opening server channel for incoming connections @ {}", localAddress);
        }
        return serverChannel;
    }

    private ConnectionRoutine getConnectionRoutine(SocketChannel incomingChannel, SocketAddress remoteAddress) {
        return new ConnectionRoutine() {

            @Override
            public SocketAddress getRemoteAddress() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public ConnectionResult establish() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void cancel() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    private ConnectionResult createConnection(SocketChannel incomingChannel, SocketAddress remoteAddress) {
        try {
            InetAddress address = ((InetSocketAddress) remoteAddress).getAddress();
            Peer peer = InetPeer.builder(address).build();
            return connectionFactory.createIncomingConnection(peer, incomingChannel);
        } catch (Exception e) {
            LOGGER.error("Failed to establish incoming connection from peer: " + remoteAddress, e);
            try {
                incomingChannel.close();
            } catch (IOException e1) {
                LOGGER.error("Failed to");
            }
            return ConnectionResult.failure("Unexpected error", e);
        }
    }
}
