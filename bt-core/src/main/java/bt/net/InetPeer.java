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

import bt.peer.PeerOptions;
import com.google.common.base.MoreObjects;
import java.net.InetAddress;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * @since 1.0
 */
public class InetPeer implements Peer {

    public static final int UNKNOWN_PORT = -1;

    private final Supplier<InetAddress> addressSupplier;

    private volatile int port;

    private final Optional<PeerId> peerId;

    private final PeerOptions options;

    private InetPeer(Supplier<InetAddress> addressSupplier, int port, PeerId peerId, PeerOptions options) {
        this.addressSupplier = addressSupplier;
        this.port = port;
        this.peerId = Optional.ofNullable(peerId);
        this.options = options;
    }

    @Override
    public InetAddress getInetAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isPortUnknown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<PeerId> getPeerId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PeerOptions getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPort(int newPort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void checkPort(int port) {
        if (port < 0 || port > 65535) {
            throw new IllegalArgumentException("Invalid port: " + port);
        }
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(InetPeerAddress holder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(InetAddress address, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(InetAddress address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InetPeer build(InetPeerAddress peerAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InetPeer build(InetAddress address, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InetPeer build(InetAddress address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private final Supplier<InetAddress> addressSupplier;

        private final int port;

        private PeerId peerId;

        private PeerOptions options;

        private Builder(Supplier<InetAddress> addressSupplier, int port) {
            this.addressSupplier = addressSupplier;
            this.port = port;
        }

        public Builder peerId(PeerId peerId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder options(PeerOptions options) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public InetPeer build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
