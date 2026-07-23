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
package bt.peerexchange;

import bt.net.Peer;

class PeerEvent implements Comparable<PeerEvent> {

    enum Type {

        ADDED, DROPPED
    }

    static PeerEvent added(Peer peer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static PeerEvent dropped(Peer peer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Type type;

    private Peer peer;

    private long instant;

    private PeerEvent(Type type, Peer peer) {
        this.type = type;
        this.peer = peer;
        instant = System.currentTimeMillis();
    }

    Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Peer getPeer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long getInstant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(PeerEvent o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
