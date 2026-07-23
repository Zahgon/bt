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

import java.time.Duration;

public class PeerExchangeConfig {

    private Duration minMessageInterval;

    private Duration maxMessageInterval;

    private int minEventsPerMessage;

    private int maxEventsPerMessage;

    public PeerExchangeConfig() {
        this.minMessageInterval = Duration.ofMinutes(1);
        this.maxMessageInterval = Duration.ofMinutes(5);
        this.minEventsPerMessage = 10;
        this.maxEventsPerMessage = 50;
    }

    public void setMinMessageInterval(Duration minMessageInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getMinMessageInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMinEventsPerMessage(int minEventsPerMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinEventsPerMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxEventsPerMessage(int maxEventsPerMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxEventsPerMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxMessageInterval(Duration maxMessageInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getMaxMessageInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
