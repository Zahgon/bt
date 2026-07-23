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
package bt.bencoding.types;

import bt.bencoding.BEType;
import bt.bencoding.model.BEObject;
import bt.bencoding.serializers.BEEncoder;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.Objects;

/**
 * BEncoded integer.
 *
 * <p>«BEP-3: The BitTorrent Protocol Specification» defines integers
 * as unsigned numeric values with an arbitrary number of digits.
 *
 * @since 1.0
 */
public class BEInteger implements BEObject<Number> {

    private static final BEEncoder ENCODER = BEEncoder.encoder();

    private final byte[] content;

    private final Number value;

    public BEInteger(Number value) {
        this(null, value);
    }

    /**
     * @param content Binary representation of this integer, as read from source.
     * @param value   Parsed value
     * @since 1.0
     */
    public BEInteger(byte[] content, Number value) {
        this.content = content;
        this.value = Objects.requireNonNull(value);
    }

    @Override
    public BEType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] getContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Number getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long longValueExact() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeTo(OutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isLongOrInteger() {
        return value instanceof Long || value instanceof Integer;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
