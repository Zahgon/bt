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

import bt.metainfo.TorrentId;
import bt.protocol.Protocols;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.StringTokenizer;
import static bt.net.InternetProtocolUtils.getLiteralIP;

class AnnounceMessage {

    private static final Charset ascii = StandardCharsets.US_ASCII;

    private static final String DELIMITER = "\r\n";

    private static final String HEADER = "BT-SEARCH * HTTP/1.1" + DELIMITER;

    private static final String TERMINATOR = DELIMITER + DELIMITER;

    public static int calculateMessageSize(int numberOfTorrentIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Cookie cookie;

    private final int port;

    private final Set<TorrentId> ids;

    private AnnounceMessage(Cookie cookie, int port, Set<TorrentId> ids) {
        this.port = port;
        this.ids = ids;
        this.cookie = cookie;
    }

    public Cookie getCookie() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<TorrentId> getTorrentIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTo(ByteBuffer buffer, InetSocketAddress recipient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
        BT-SEARCH * HTTP/1.1\r\n
        Host: <host>\r\n
        Port: <port>\r\n
        Infohash: <ihash>\r\n
        ...
        cookie: <cookie (optional)>\r\n
        \r\n
        \r\n
     */
    private byte[] getMessageBytes(InetSocketAddress recipient) {
        StringBuilder buf = new StringBuilder();
        buf.append(HEADER);
        buf.append("Host: ");
        buf.append(getLiteralIP(recipient.getAddress()));
        buf.append(":");
        buf.append(recipient.getPort());
        buf.append("\r\n");
        buf.append("Port: ");
        buf.append(port);
        buf.append("\r\n");
        ids.forEach(id -> {
            buf.append("Infohash: ");
            buf.append(Protocols.toHex(id.getBytes()));
            buf.append("\r\n");
        });
        buf.append("cookie: ");
        buf.append(cookie.toString());
        buf.append("\r\n");
        buf.append("\r\n");
        buf.append("\r\n");
        return buf.toString().getBytes(ascii);
    }

    public static AnnounceMessage readFrom(ByteBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static AnnounceMessage parse(byte[] bytes) {
        Builder builder = new Builder();
        String s = new String(bytes, ascii);
        if (!s.startsWith(HEADER) && !s.endsWith(TERMINATOR)) {
            throw new IllegalStateException("Message has been truncated");
        }
        s = s.substring(HEADER.length(), s.length() - TERMINATOR.length());
        StringTokenizer tokenizer = new StringTokenizer(s, DELIMITER);
        // colon-space
        String keyValueSeparator = ": ";
        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            int k = token.indexOf(keyValueSeparator);
            if (k <= 0 || k >= token.length() - keyValueSeparator.length() - 1) {
                throw new IllegalStateException("Invalid token: " + token);
            }
            String key = token.substring(0, k);
            String value = token.substring(k + keyValueSeparator.length(), token.length());
            switch(key) {
                case "Host":
                    {
                        // ignore
                        break;
                    }
                case "Port":
                    {
                        builder.port(Integer.parseInt(value));
                        break;
                    }
                case "cookie":
                    {
                        try {
                            builder.cookie(Cookie.fromString(value));
                        } catch (Exception e) {
                            // unsupported cookie format -- not ours
                            builder.cookie(Cookie.unknownCookie());
                        }
                        break;
                    }
                case "Infohash":
                    {
                        builder.torrentId(TorrentId.fromBytes(Protocols.fromHex(value)));
                        break;
                    }
                default:
                    {
                        // ignore
                    }
            }
        }
        return builder.build();
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class Builder {

        private Cookie cookie;

        private int port;

        private Set<TorrentId> ids;

        private Builder() {
        }

        public Builder cookie(Cookie cookie) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder port(int port) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder torrentId(TorrentId id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        AnnounceMessage build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
