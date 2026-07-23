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
package bt.torrent;

import bt.data.DataDescriptor;
import java.util.Optional;

class DefaultTorrentDescriptor implements TorrentDescriptor {

    // !! this can be null in case with magnets (and in the beginning of processing) !!
    private volatile DataDescriptor dataDescriptor;

    // !! this can be null at the beginning of processing !!
    private volatile TorrentSessionState sessionState;

    private volatile boolean active;

    DefaultTorrentDescriptor() {
    }

    @Override
    public boolean isActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void complete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DataDescriptor getDataDescriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setDataDescriptor(DataDescriptor dataDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TorrentSessionState> getSessionState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setSessionState(TorrentSessionState sessionState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
