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
package bt.peer.lan;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collection;

/**
 * @since 1.6
 */
public class LocalServiceDiscoveryConfig {

    private Duration localServiceDiscoveryAnnounceInterval;

    private int localServiceDiscoveryMaxTorrentsPerAnnounce;

    private Collection<AnnounceGroup> localServiceDiscoveryAnnounceGroups;

    /**
     * @since 1.6
     */
    public LocalServiceDiscoveryConfig() {
        this.localServiceDiscoveryAnnounceInterval = Duration.ofSeconds(60);
        this.localServiceDiscoveryMaxTorrentsPerAnnounce = 5;
        try {
            InetAddress ip4multicast = InetAddress.getByName("239.192.152.143");
            InetAddress ip6multicast = InetAddress.getByName("[ff15::efc0:988f]");
            this.localServiceDiscoveryAnnounceGroups = Arrays.asList(new AnnounceGroup(new InetSocketAddress(ip4multicast, 6771), 1), new AnnounceGroup(new InetSocketAddress(ip6multicast, 6771), 1));
        } catch (UnknownHostException e) {
            // can't happen
        }
    }

    public void setLocalServiceDiscoveryAnnounceInterval(Duration localServiceDiscoveryAnnounceInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getLocalServiceDiscoveryAnnounceInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalServiceDiscoveryMaxTorrentsPerAnnounce(int localServiceDiscoveryMaxTorrentsPerAnnounce) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLocalServiceDiscoveryMaxTorrentsPerAnnounce() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalServiceDiscoveryAnnounceGroups(Collection<AnnounceGroup> localServiceDiscoveryAnnounceGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<AnnounceGroup> getLocalServiceDiscoveryAnnounceGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
