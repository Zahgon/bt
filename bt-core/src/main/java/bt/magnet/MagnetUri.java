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
package bt.magnet;

import bt.metainfo.TorrentId;
import bt.net.InetPeerAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;

/**
 * Programmatic API for working with BEP-9 v1 magnet links.
 *
 * @since 1.3
 */
public class MagnetUri {

    public static Builder torrentId(TorrentId torrentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TorrentId torrentId;

    private Optional<String> displayName;

    private Collection<String> trackerUrls;

    private Collection<InetPeerAddress> peerAddresses;

    private MagnetUri(TorrentId torrentId, String displayName, Collection<String> trackerUrls, Collection<InetPeerAddress> peerAddresses) {
        this.torrentId = torrentId;
        this.displayName = Optional.ofNullable(displayName);
        this.trackerUrls = (trackerUrls == null) ? Collections.emptyList() : trackerUrls;
        this.peerAddresses = (peerAddresses == null) ? Collections.emptyList() : peerAddresses;
    }

    public TorrentId getTorrentId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getDisplayName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<String> getTrackerUrls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<InetPeerAddress> getPeerAddresses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.3
     */
    public static class Builder {

        private TorrentId torrentId;

        private String displayName;

        private Collection<String> trackerUrls;

        private Collection<InetPeerAddress> peerAddresses;

        /**
         * @since 1.3
         */
        public Builder(TorrentId torrentId) {
            this.torrentId = Objects.requireNonNull(torrentId);
        }

        public Builder name(String displayName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder tracker(String trackerUrl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder peer(InetPeerAddress peerAddress) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MagnetUri buildUri() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
