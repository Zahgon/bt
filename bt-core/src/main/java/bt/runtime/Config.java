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
package bt.runtime;

import bt.data.digest.SHA1Digester;
import bt.net.crypto.MSEHandshakeProcessor;
import bt.protocol.crypto.EncryptionPolicy;
import bt.service.NetworkUtil;
import java.net.InetAddress;
import java.time.Duration;
import java.util.Optional;

/**
 * Provides runtime configuration parameters.
 *
 * @since 1.0
 */
public class Config {

    private InetAddress acceptorAddress;

    private Optional<InetAddress> peerAddress;

    private int acceptorPort;

    private Duration peerDiscoveryInterval;

    private Duration peerHandshakeTimeout;

    private Duration peerConnectionRetryInterval;

    private int peerConnectionRetryCount;

    private Duration peerConnectionTimeout;

    private Duration peerConnectionInactivityThreshold;

    private Duration trackerQueryInterval;

    private Duration trackerTimeout;

    private int maxPeerConnections;

    private int maxPeerConnectionsPerTorrent;

    private int transferBlockSize;

    private int maxTransferBlockSize;

    private int maxIOQueueSize;

    private Duration shutdownHookTimeout;

    private int numOfHashingThreads;

    private int maxConcurrentlyActivePeerConnectionsPerTorrent;

    private int maxSimultaneouslyAssignedPieces;

    private Duration maxPieceReceivingTime;

    private Duration maxMessageProcessingInterval;

    private Duration unreachablePeerBanDuration;

    private int maxPendingConnectionRequests;

    private Duration timeoutedAssignmentPeerBanDuration;

    private EncryptionPolicy encryptionPolicy;

    private int metadataExchangeBlockSize;

    private int metadataExchangeMaxSize;

    private int msePrivateKeySize;

    private boolean mseDisabled;

    private Duration mseWaitBetweenReads;

    private int numberOfPeersToRequestFromTracker;

    private int maxOutstandingRequests;

    private int networkBufferSize;

    private int hashingBufferSize;

    /**
     * Create a config with default parameters.
     *
     * @since 1.0
     */
    public Config() {
        this.acceptorAddress = NetworkUtil.getInetAddressFromNetworkInterfaces();
        this.peerAddress = Optional.empty();
        this.acceptorPort = 6891;
        this.peerDiscoveryInterval = Duration.ofSeconds(5);
        this.peerConnectionRetryInterval = Duration.ofMinutes(5);
        this.peerConnectionRetryCount = 3;
        this.peerConnectionTimeout = Duration.ofSeconds(30);
        this.peerHandshakeTimeout = Duration.ofSeconds(30);
        this.peerConnectionInactivityThreshold = Duration.ofMinutes(3);
        // use interval returned in tracker response by default
        this.trackerQueryInterval = null;
        this.trackerTimeout = null;
        this.maxPeerConnections = 500;
        // assume single torrent per runtime by default; change this to (maxActive * 2) maybe?
        this.maxPeerConnectionsPerTorrent = maxPeerConnections;
        // 16 KB
        this.transferBlockSize = 16 * 1024;
        // 128 KB
        this.maxTransferBlockSize = 128 * 1024;
        this.maxIOQueueSize = Integer.MAX_VALUE;
        this.shutdownHookTimeout = Duration.ofSeconds(30);
        // do not parallelize by default
        this.numOfHashingThreads = 1;
        this.maxConcurrentlyActivePeerConnectionsPerTorrent = 10;
        this.maxSimultaneouslyAssignedPieces = 3;
        this.maxPieceReceivingTime = Duration.ofSeconds(5);
        this.maxMessageProcessingInterval = Duration.ofMillis(100);
        this.unreachablePeerBanDuration = Duration.ofMinutes(30);
        this.maxPendingConnectionRequests = 50;
        this.timeoutedAssignmentPeerBanDuration = Duration.ofMinutes(1);
        this.encryptionPolicy = EncryptionPolicy.PREFER_PLAINTEXT;
        // 16 KB
        this.metadataExchangeBlockSize = 16 * 1024;
        // 2 MB
        this.metadataExchangeMaxSize = 2 * 1024 * 1024;
        // 20 bytes
        this.msePrivateKeySize = 20;
        this.mseDisabled = false;
        this.mseWaitBetweenReads = Duration.ofSeconds(1);
        this.numberOfPeersToRequestFromTracker = 50;
        this.maxOutstandingRequests = 250;
        // 1 MB
        this.networkBufferSize = 1 * 1024 * 1024;
        this.hashingBufferSize = SHA1Digester.DEFAULT_BUFFER_SIZE;
    }

    /**
     * Clone the provided config.
     *
     * @param config Config to take parameters from.
     * @since 1.0
     */
    public Config(Config config) {
        this.acceptorAddress = config.getAcceptorAddress();
        this.peerAddress = config.getPeerAddress();
        this.acceptorPort = config.getAcceptorPort();
        this.peerDiscoveryInterval = config.getPeerDiscoveryInterval();
        this.peerConnectionRetryInterval = config.getPeerConnectionRetryInterval();
        this.peerConnectionRetryCount = config.getPeerConnectionRetryCount();
        this.peerConnectionTimeout = config.getPeerConnectionTimeout();
        this.peerHandshakeTimeout = config.getPeerHandshakeTimeout();
        this.peerConnectionInactivityThreshold = config.getPeerConnectionInactivityThreshold();
        this.trackerQueryInterval = config.getTrackerQueryInterval();
        this.trackerTimeout = config.getTrackerTimeout();
        this.maxPeerConnections = config.getMaxPeerConnections();
        this.maxPeerConnectionsPerTorrent = config.getMaxPeerConnectionsPerTorrent();
        this.transferBlockSize = config.getTransferBlockSize();
        this.maxTransferBlockSize = config.getMaxTransferBlockSize();
        this.maxIOQueueSize = config.getMaxIOQueueSize();
        this.shutdownHookTimeout = config.getShutdownHookTimeout();
        this.numOfHashingThreads = config.getNumOfHashingThreads();
        this.maxConcurrentlyActivePeerConnectionsPerTorrent = config.getMaxConcurrentlyActivePeerConnectionsPerTorrent();
        this.maxSimultaneouslyAssignedPieces = config.getMaxSimultaneouslyAssignedPieces();
        this.maxPieceReceivingTime = config.getMaxPieceReceivingTime();
        this.maxMessageProcessingInterval = config.getMaxMessageProcessingInterval();
        this.unreachablePeerBanDuration = config.getUnreachablePeerBanDuration();
        this.maxPendingConnectionRequests = config.getMaxPendingConnectionRequests();
        this.timeoutedAssignmentPeerBanDuration = config.getTimeoutedAssignmentPeerBanDuration();
        this.encryptionPolicy = config.getEncryptionPolicy();
        this.metadataExchangeBlockSize = config.getMetadataExchangeBlockSize();
        this.metadataExchangeMaxSize = config.getMetadataExchangeMaxSize();
        this.msePrivateKeySize = config.getMsePrivateKeySize();
        this.mseDisabled = config.isMseDisabled();
        this.mseWaitBetweenReads = config.getMseWaitBetweenReads();
        this.numberOfPeersToRequestFromTracker = config.getNumberOfPeersToRequestFromTracker();
        this.maxOutstandingRequests = config.getMaxOutstandingRequests();
        this.networkBufferSize = config.getNetworkBufferSize();
        this.hashingBufferSize = config.getHashingBufferSize();
    }

    public void setAcceptorAddress(InetAddress acceptorAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InetAddress getAcceptorAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<InetAddress> getPeerAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPeerAddress(InetAddress peerAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAcceptorPort(int acceptorPort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAcceptorPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPeerDiscoveryInterval(Duration peerDiscoveryInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getPeerDiscoveryInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPeerHandshakeTimeout(Duration peerHandshakeTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getPeerHandshakeTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPeerConnectionRetryInterval(Duration peerConnectionRetryInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getPeerConnectionRetryInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPeerConnectionRetryCount(int peerConnectionRetryCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPeerConnectionRetryCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPeerConnectionTimeout(Duration peerConnectionTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getPeerConnectionTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPeerConnectionInactivityThreshold(Duration peerConnectionInactivityThreshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getPeerConnectionInactivityThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTrackerQueryInterval(Duration trackerQueryInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getTrackerQueryInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTrackerTimeout(Duration trackerTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getTrackerTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxPeerConnections(int maxPeerConnections) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxPeerConnections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxPeerConnectionsPerTorrent(int maxPeerConnectionsPerTorrent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxPeerConnectionsPerTorrent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTransferBlockSize(int transferBlockSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTransferBlockSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxTransferBlockSize(int maxTransferBlockSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxTransferBlockSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxIOQueueSize(int maxIOQueueSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxIOQueueSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShutdownHookTimeout(Duration shutdownHookTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getShutdownHookTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNumOfHashingThreads(int numOfHashingThreads) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumOfHashingThreads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxConcurrentlyActivePeerConnectionsPerTorrent(int maxConcurrentlyActivePeerConnectionsPerTorrent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxConcurrentlyActivePeerConnectionsPerTorrent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxSimultaneouslyAssignedPieces(int maxSimultaneouslyAssignedPieces) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxSimultaneouslyAssignedPieces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxPieceReceivingTime(Duration maxPieceReceivingTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getMaxPieceReceivingTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxMessageProcessingInterval(Duration maxMessageProcessingInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getMaxMessageProcessingInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUnreachablePeerBanDuration(Duration unreachablePeerBanDuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getUnreachablePeerBanDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxPendingConnectionRequests(int maxPendingConnectionRequests) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxPendingConnectionRequests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimeoutedAssignmentPeerBanDuration(Duration timeoutedAssignmentPeerBanDuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getTimeoutedAssignmentPeerBanDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEncryptionPolicy(EncryptionPolicy encryptionPolicy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EncryptionPolicy getEncryptionPolicy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMetadataExchangeBlockSize(int metadataExchangeBlockSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMetadataExchangeBlockSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMetadataExchangeMaxSize(int metadataExchangeMaxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMetadataExchangeMaxSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMsePrivateKeySize(int msePrivateKeySize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMsePrivateKeySize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMseDisabled(boolean mseDisabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMseDisabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMseWaitBetweenReads(Duration mseWaitBetweenReads) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getMseWaitBetweenReads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNumberOfPeersToRequestFromTracker(int numberOfPeersToRequestFromTracker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumberOfPeersToRequestFromTracker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxOutstandingRequests(int maxOutstandingRequests) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxOutstandingRequests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNetworkBufferSize(int networkBufferSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNetworkBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getHashingBufferSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHashingBufferSize(int hashingBufferSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
