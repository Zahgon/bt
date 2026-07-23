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
package bt.net.crypto;

import bt.metainfo.TorrentId;
import bt.net.BigIntegers;
import bt.net.ByteChannelReader;
import bt.net.Peer;
import bt.net.buffer.DelegatingByteBufferView;
import bt.protocol.DecodingContext;
import bt.protocol.Handshake;
import bt.protocol.Message;
import bt.protocol.Protocols;
import bt.protocol.crypto.EncryptionPolicy;
import bt.protocol.crypto.MSECipher;
import bt.protocol.handler.MessageHandler;
import bt.runtime.Config;
import bt.torrent.TorrentDescriptor;
import bt.torrent.TorrentRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.Arrays;
import java.util.Optional;
import java.util.Random;

/**
 * Implements Message Stream Encryption protocol negotiation.
 * <p>
 * This class is not a part of the public API and is subject to change.
 */
public class MSEHandshakeProcessor {

    private static final Logger LOGGER = LoggerFactory.getLogger(MSEHandshakeProcessor.class);

    private static final Duration receiveTimeout = Duration.ofSeconds(10);

    private static final int paddingMaxLength = 512;

    private static final byte[] VC_RAW_BYTES = new byte[8];

    private final MSEKeyPairGenerator keyGenerator;

    private final TorrentRegistry torrentRegistry;

    private final MessageHandler<Message> protocol;

    private final EncryptionPolicy localEncryptionPolicy;

    private final Duration waitBetweenReads;

    // indicates, that MSE encryption negotiation procedure should not be used
    private final boolean mseDisabled;

    public MSEHandshakeProcessor(TorrentRegistry torrentRegistry, MessageHandler<Message> protocol, Config config) {
        this.localEncryptionPolicy = config.getEncryptionPolicy();
        this.waitBetweenReads = config.getMseWaitBetweenReads();
        int msePrivateKeySize = config.getMsePrivateKeySize();
        boolean mseDisabled = !MSECipher.isKeySizeSupported(msePrivateKeySize);
        if (mseDisabled) {
            String message = String.format("Current Bt runtime is configured to use private key size of %d bytes for Message Stream Encryption (MSE)," + " and the preferred encryption policy is %s." + " The aforementioned key size is not allowed in the current JDK configuration." + " Hence, MSE encryption negotiation procedure will NOT be used", msePrivateKeySize, localEncryptionPolicy.name());
            String postfix = " To fix this problem, please do one of the following:" + " (a) update your JDK or Java runtime environment settings for unlimited cryptography support;" + " (b) specify a different private key size (not recommended)";
            switch(localEncryptionPolicy) {
                case REQUIRE_PLAINTEXT:
                case PREFER_PLAINTEXT:
                case PREFER_ENCRYPTED:
                    {
                        message += ", and all peer connections will be established in plaintext by using the standard BitTorrent handshake." + " This may negatively affect the number of peers, which can be connected to." + postfix;
                        LOGGER.warn(message);
                        break;
                    }
                case REQUIRE_ENCRYPTED:
                    {
                        message += ", and considering the requirement for mandatory encryption, this effectively means," + " that no peer connections will ever be established." + postfix + "; (c) choose a more permissive encryption policy";
                        throw new IllegalStateException(message);
                    }
                default:
                    {
                        throw new IllegalStateException("Unknown encryption policy: " + localEncryptionPolicy.name());
                    }
            }
        }
        this.mseDisabled = mseDisabled || config.isMseDisabled();
        this.keyGenerator = new MSEKeyPairGenerator(msePrivateKeySize);
        this.torrentRegistry = torrentRegistry;
        this.protocol = protocol;
    }

    public Optional<MSECipher> negotiateOutgoing(Peer peer, ByteChannel channel, TorrentId torrentId, ByteBuffer in, ByteBuffer out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<MSECipher> negotiateIncoming(Peer peer, ByteChannel channel, ByteBuffer in, ByteBuffer out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ByteChannelReader reader(ReadableByteChannel channel) {
        return ByteChannelReader.forChannel(channel).withTimeout(receiveTimeout).waitBetweenReads(waitBetweenReads);
    }

    private void assertPolicyIsCompatible(EncryptionPolicy peerEncryptionPolicy) {
        if (!localEncryptionPolicy.isCompatible(peerEncryptionPolicy)) {
            throw new RuntimeException("Encryption policies are incompatible: peer's (" + peerEncryptionPolicy.name() + "), local (" + localEncryptionPolicy.name() + ")");
        }
    }

    private byte[] getPadding(int length) {
        // todo: use this constructor everywhere in the project
        Random r = new Random();
        byte[] padding = new byte[r.nextInt(length + 1)];
        for (int i = 0; i < padding.length; i++) {
            padding[i] = (byte) r.nextInt(256);
        }
        return padding;
    }

    private byte[] getZeroPadding(int length) {
        // todo: use this constructor everywhere in the project
        Random r = new Random();
        return new byte[r.nextInt(length + 1)];
    }

    private MessageDigest getDigest(String algorithm) {
        try {
            return MessageDigest.getInstance(algorithm);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    private byte[] xor(byte[] b1, byte[] b2) {
        if (b1.length != b2.length) {
            throw new IllegalStateException("Lengths do not match: " + b1.length + ", " + b2.length);
        }
        byte[] result = new byte[b1.length];
        for (int i = 0; i < b1.length; i++) {
            result[i] = (byte) (b1[i] ^ b2[i]);
        }
        return result;
    }

    private byte[] getCryptoProvideBitfield(EncryptionPolicy encryptionPolicy) {
        byte[] crypto_provide = new byte[4];
        switch(encryptionPolicy) {
            case REQUIRE_PLAINTEXT:
                {
                    // only 0x01
                    crypto_provide[3] = 1;
                    break;
                }
            case PREFER_PLAINTEXT:
            case PREFER_ENCRYPTED:
                {
                    // both 0x01 and 0x02
                    crypto_provide[3] = 3;
                    break;
                }
            case REQUIRE_ENCRYPTED:
                {
                    // only 0x02
                    crypto_provide[3] = 2;
                    break;
                }
            default:
                {
                    // do nothing, bitfield is all zeros
                }
        }
        return crypto_provide;
    }

    private EncryptionPolicy selectPolicy(byte[] crypto_provide, EncryptionPolicy localEncryptionPolicy) {
        boolean plaintextProvided = (crypto_provide[3] & 0x01) == 0x01;
        boolean encryptionProvided = (crypto_provide[3] & 0x02) == 0x02;
        EncryptionPolicy selected = null;
        if (plaintextProvided || encryptionProvided) {
            switch(localEncryptionPolicy) {
                case REQUIRE_PLAINTEXT:
                    {
                        if (plaintextProvided) {
                            selected = EncryptionPolicy.REQUIRE_PLAINTEXT;
                        }
                        break;
                    }
                case PREFER_PLAINTEXT:
                    {
                        selected = plaintextProvided ? EncryptionPolicy.REQUIRE_PLAINTEXT : EncryptionPolicy.REQUIRE_ENCRYPTED;
                        break;
                    }
                case PREFER_ENCRYPTED:
                    {
                        selected = encryptionProvided ? EncryptionPolicy.REQUIRE_ENCRYPTED : EncryptionPolicy.REQUIRE_PLAINTEXT;
                        break;
                    }
                case REQUIRE_ENCRYPTED:
                    {
                        if (encryptionProvided) {
                            selected = EncryptionPolicy.REQUIRE_ENCRYPTED;
                        }
                        break;
                    }
                default:
                    {
                        throw new IllegalStateException("Unknown encryption policy: " + localEncryptionPolicy.name());
                    }
            }
        }
        if (selected == null) {
            throw new IllegalStateException("Failed to negotiate the encryption policy: local policy (" + localEncryptionPolicy.name() + "), peer's policy (" + Arrays.toString(crypto_provide) + ")");
        }
        return selected;
    }
}
