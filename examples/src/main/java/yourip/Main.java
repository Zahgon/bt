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
package yourip;

import bt.Bt;
import bt.net.InetPeer;
import bt.net.Peer;
import bt.runtime.BtClient;
import bt.runtime.Config;
import yourip.mock.MockModule;
import yourip.mock.MockStorage;
import yourip.mock.MockTorrent;
import java.net.InetAddress;
import java.time.Duration;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Main {

    private static final int[] ports = new int[] { 6891, 6892 };

    private static final Set<Peer> peers = new HashSet<Peer>() {

        {
            for (int port : ports) {
                add(InetPeer.build(InetAddress.getLoopbackAddress(), port));
            }
        }
    };

    public static Set<Peer> peers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static BtClient buildClient(int port) {
        Config config = new Config() {

            @Override
            public InetAddress getAcceptorAddress() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public int getAcceptorPort() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Duration getPeerDiscoveryInterval() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Duration getTrackerQueryInterval() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        return Bt.client().config(config).module(YourIPModule.class).module(MockModule.class).storage(new MockStorage()).torrent(() -> new MockTorrent()).build();
    }
}
