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
package bt.dht;

import bt.net.InetPeerAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

/**
 * Provides configuration for DHT facilities.
 *
 * @since 1.1
 */
public class DHTConfig {

    private int listeningPort;

    private boolean useRouterBootstrap;

    private boolean useIPv6;

    private Collection<InetPeerAddress> bootstrapNodes;

    private final Collection<InetPeerAddress> publicBootstrapNodes;

    /**
     * @since 1.1
     */
    public DHTConfig() {
        this.listeningPort = 49001;
        this.useRouterBootstrap = false;
        this.useIPv6 = false;
        this.bootstrapNodes = Collections.emptyList();
        this.publicBootstrapNodes = Arrays.asList(new InetPeerAddress("router.bittorrent.com", 6881), new InetPeerAddress("dht.transmissionbt.com", 6881), new InetPeerAddress("router.utorrent.com", 6881));
    }

    public int getListeningPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setListeningPort(int listeningPort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean shouldUseRouterBootstrap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShouldUseRouterBootstrap(boolean useRouterBootstrap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean shouldUseIPv6() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShouldUseIPv6(boolean useIPv6) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<InetPeerAddress> getBootstrapNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBootstrapNodes(Collection<InetPeerAddress> bootstrapNodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ************** NOT PUBLIC *****************
     */
    Collection<InetPeerAddress> getPublicBootstrapNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
