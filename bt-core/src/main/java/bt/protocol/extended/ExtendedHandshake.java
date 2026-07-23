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
package bt.protocol.extended;

import bt.BtException;
import bt.bencoding.model.BEObject;
import bt.bencoding.types.BEInteger;
import bt.bencoding.types.BEMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Extended handshake is sent during connection initialization procedure
 * by peers that support BEP-10: Extension Protocol.
 * It contains a dictionary of supported extended message types with
 * their corresponding numeric IDs, as well as any additional information,
 * that is specific to concrete BitTorrent clients and BEPs,
 * that utilize extended messaging.
 *
 * @since 1.0
 */
public final class ExtendedHandshake extends ExtendedMessage {

    /**
     * Message type mapping key in the extended handshake.
     *
     * @since 1.0
     */
    public static final String MESSAGE_TYPE_MAPPING_KEY = "m";

    public static final String ENCRYPTION_PROPERTY = "e";

    public static final String TCPPORT_PROPERTY = "p";

    public static final String VERSION_PROPERTY = "v";

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, BEObject<?>> data;

    private Set<String> supportedMessageTypes;

    ExtendedHandshake(Map<String, BEObject<?>> data) {
        this.data = Collections.unmodifiableMap(data);
        BEMap supportedMessageTypes = (BEMap) data.get(MESSAGE_TYPE_MAPPING_KEY);
        if (supportedMessageTypes != null) {
            this.supportedMessageTypes = Collections.unmodifiableSet(supportedMessageTypes.getValue().keySet());
        } else {
            this.supportedMessageTypes = Collections.emptySet();
        }
    }

    public Map<String, BEObject<?>> getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BEInteger getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getSupportedMessageTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convenient builder that provides the means
     * to build an extended handshake by specifying
     * one message type mapping at a time.
     *
     * @since 1.0
     */
    public static class Builder {

        private Map<String, BEObject<?>> messageTypeMap;

        private Map<String, BEObject<?>> data;

        private Builder() {
            data = new HashMap<>();
        }

        public Builder property(String name, BEObject<?> value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder addMessageType(String typeName, Integer typeId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ExtendedHandshake build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
