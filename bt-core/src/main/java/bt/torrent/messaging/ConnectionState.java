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
package bt.torrent.messaging;

import bt.protocol.Cancel;
import bt.protocol.Request;
import bt.torrent.data.BlockWrite;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Contains basic information about a connection's state.
 *
 * @since 1.0
 */
public class ConnectionState {

    private volatile boolean interested;

    private volatile boolean peerInterested;

    private volatile boolean choking;

    private volatile boolean peerChoking;

    private final AtomicLong downloaded = new AtomicLong();

    private final AtomicLong uploaded = new AtomicLong();

    private Optional<Boolean> shouldChoke;

    private long lastChoked;

    private Set<Object> cancelledPeerRequests;

    private Set<Object> pendingRequests;

    private Map<Object, CompletableFuture<BlockWrite>> pendingWrites;

    private Set<Integer> enqueuedPieces;

    private Queue<Request> requestQueue;

    private Optional<Assignment> assignment;

    ConnectionState() {
        this.choking = true;
        this.peerChoking = true;
        this.shouldChoke = Optional.empty();
        this.cancelledPeerRequests = new HashSet<>();
        this.pendingRequests = new HashSet<>();
        this.pendingWrites = new HashMap<>();
        this.enqueuedPieces = new HashSet<>();
        this.requestQueue = new ArrayDeque<>();
        this.assignment = Optional.empty();
    }

    public boolean isInterested() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInterested(boolean interested) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPeerInterested() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPeerInterested(boolean peerInterested) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isChoking() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setChoking(boolean choking) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Boolean> getShouldChoke() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShouldChoke(boolean shouldChoke) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLastChoked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setLastChoked(long lastChoked) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPeerChoking() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPeerChoking(boolean peerChoking) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getDownloaded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void incrementDownloaded(long downloaded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getUploaded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void incrementUploaded(long uploaded) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<Object> getCancelledPeerRequests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onCancel(Cancel cancel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<Object> getPendingRequests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Object, CompletableFuture<BlockWrite>> getPendingWrites() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * **********************************************
     */
    // Methods below are not a part of the public API //
    /**
     * **********************************************
     */
    Set<Integer> getEnqueuedPieces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Queue<Request> getRequestQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<Assignment> getCurrentAssignment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setCurrentAssignment(Assignment assignment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void removeAssignment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
