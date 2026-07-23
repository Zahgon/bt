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
package bt.tracker;

import bt.net.Peer;
import java.util.Collections;
import java.util.Objects;
import java.util.Optional;

/**
 * Tracker response.
 *
 * @since 1.0
 */
public class TrackerResponse {

    public static TrackerResponse ok() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TrackerResponse failure(String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TrackerResponse exceptional(Throwable error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final boolean success;

    private final Optional<Throwable> error;

    private String errorMessage;

    private String warningMessage;

    private int interval;

    private int minInterval;

    private Optional<byte[]> trackerId;

    private int seederCount;

    private int leecherCount;

    private Iterable<Peer> peers;

    /**
     * Create an empty success response.
     *
     * @since 1.0
     */
    protected TrackerResponse() {
        this(true, null);
    }

    /**
     * Create a failure response with the provided message.
     *
     * @since 1.0
     */
    protected TrackerResponse(String errorMessage) {
        this(false, null);
        this.errorMessage = errorMessage;
    }

    /**
     * Create an exceptional response with the provided exception.
     * Usually means that interaction with the tracker failed due to a I/O error,
     * or a malformed response was received from the tracker.
     *
     * @since 1.0
     */
    protected TrackerResponse(Throwable error) {
        this(false, Objects.requireNonNull(error));
    }

    private TrackerResponse(boolean success, Throwable error) {
        this.success = success;
        this.error = Optional.ofNullable(error);
        this.trackerId = Optional.empty();
        this.peers = Collections.emptyList();
    }

    public boolean isSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getErrorMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getWarningMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWarningMessage(String warningMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Throwable> getError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInterval(int interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMinInterval(int minInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<byte[]> getTrackerId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTrackerId(byte[] trackerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSeederCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSeederCount(int seederCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLeecherCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLeecherCount(int leecherCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterable<Peer> getPeers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPeers(Iterable<Peer> peers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
