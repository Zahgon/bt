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
package bt.tracker.udp;

import bt.metainfo.TorrentId;
import bt.net.PeerId;
import bt.protocol.Protocols;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;

class AnnounceRequest extends UdpTrackerMessage {

    private static final int ANNOUNCE_TYPE_ID = 1;

    public enum EventType {

        QUERY(0), COMPLETE(1), START(2), STOP(3);

        private int code;

        EventType(int code) {
            this.code = code;
        }

        public int code() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private TorrentId torrentId;

    private PeerId peerId;

    private long downloaded;

    private long left;

    private long uploaded;

    private int numwant;

    private EventType eventType;

    private short listeningPort;

    private String requestString;

    public AnnounceRequest() {
        super(ANNOUNCE_TYPE_ID);
    }

    public void setTorrentId(TorrentId torrentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPeerId(PeerId peerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDownloaded(long downloaded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeft(long left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUploaded(long uploaded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNumwant(int numwant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventType(EventType eventType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setListeningPort(short listeningPort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestString(String requestString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void writeBodyTo(OutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
