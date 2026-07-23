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
package bt.net;

import java.util.Objects;
import java.util.Optional;

/**
 * @since 1.6
 */
public class ConnectionResult {

    public static ConnectionResult success(PeerConnection connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConnectionResult failure(String message, Throwable error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConnectionResult failure(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final PeerConnection connection;

    private final Throwable error;

    private final String message;

    private ConnectionResult(PeerConnection connection, Throwable error, String message) {
        this.connection = connection;
        this.error = error;
        this.message = message;
    }

    public boolean isSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PeerConnection getConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Throwable> getError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
