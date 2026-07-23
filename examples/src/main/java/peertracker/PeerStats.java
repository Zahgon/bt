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
package peertracker;

import bt.event.PeerBitfieldUpdatedEvent;
import bt.event.PeerConnectedEvent;
import bt.event.PeerDisconnectedEvent;
import bt.event.PeerDiscoveredEvent;
import bt.net.Peer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class PeerStats {

    public static class Counter {

        private final AtomicLong discoveredTimes = new AtomicLong();

        private final AtomicLong connectedTimes = new AtomicLong();

        private final AtomicLong disconnectedTimes = new AtomicLong();

        private final AtomicInteger piecesCompleted = new AtomicInteger();

        private final AtomicInteger piecesRemaining = new AtomicInteger();

        public void incrementDiscovered() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void incrementConnected() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void incrementDisconnected() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setPiecesCompleted(int piecesCompleted) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setPiecesRemaining(int piecesRemaining) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getDiscoveredTimes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getConnectedTimes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getDisconnectedTimes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getPiecesCompleted() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getPiecesRemaining() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private final Map<Peer, Counter> counters = new ConcurrentHashMap<>(5000);

    public void onPeerDiscovered(PeerDiscoveredEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onPeerConnected(PeerConnectedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onPeerDisconnected(PeerDisconnectedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onPeerBitfieldUpdated(PeerBitfieldUpdatedEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Counter getCounter(Peer peer) {
        Counter counter = counters.get(peer);
        if (counter == null) {
            counter = new Counter();
            Counter existing = counters.putIfAbsent(peer, counter);
            if (existing != null) {
                counter = existing;
            }
        }
        return counter;
    }

    public Map<Peer, Counter> getCounters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
