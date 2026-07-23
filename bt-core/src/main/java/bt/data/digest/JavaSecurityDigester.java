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
package bt.data.digest;

import bt.BtException;
import bt.data.DataRange;
import bt.data.range.Range;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * A class to produce arbitrary digests for {@link DataRange} or {@link Range}. Uses java security libraries to produce the digests
 */
public class JavaSecurityDigester implements Digester {

    private final String algorithm;

    private final int step;

    private final ThreadLocal<byte[]> bufferTL;

    private final ThreadLocal<MessageDigest> digestTL = ThreadLocal.withInitial(this::createDigest);

    public JavaSecurityDigester(String algorithm, int step) {
        try {
            // verify that implementation for the algorithm exists
            MessageDigest.getInstance(algorithm);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalArgumentException("No such algorithm: " + algorithm, e);
        }
        this.algorithm = algorithm;
        this.step = step;
        bufferTL = ThreadLocal.withInitial(() -> new byte[step]);
    }

    public String getAlgorithm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] digest(DataRange data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] digestForced(DataRange data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] digest(Range<?> data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private MessageDigest getThreadLocalDigest() {
        MessageDigest digest = digestTL.get();
        digest.reset();
        return digest;
    }

    private MessageDigest createDigest() {
        try {
            return MessageDigest.getInstance(algorithm);
        } catch (NoSuchAlgorithmException e) {
            // not going to happen
            throw new BtException("Unexpected error", e);
        }
    }

    @Override
    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Digester createCopy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
