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
package bt.peer;

import bt.protocol.crypto.EncryptionPolicy;

/**
 * Provides information on various options, preferences and modes of operations of a particular peer.
 * Instances of this class are immutable; mutator methods return new instances
 * with corresponding changes applied to the original object.
 *
 * @since 1.2
 */
public class PeerOptions {

    public static PeerOptions defaultOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final EncryptionPolicy encryptionPolicy;

    private PeerOptions(EncryptionPolicy encryptionPolicy) {
        this.encryptionPolicy = encryptionPolicy;
    }

    public EncryptionPolicy getEncryptionPolicy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PeerOptions withEncryptionPolicy(EncryptionPolicy encryptionPolicy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.2
     */
    private static class Builder {

        private EncryptionPolicy encryptionPolicy;

        private Builder() {
        }

        public Builder encryptionPolicy(EncryptionPolicy encryptionPolicy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public PeerOptions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
