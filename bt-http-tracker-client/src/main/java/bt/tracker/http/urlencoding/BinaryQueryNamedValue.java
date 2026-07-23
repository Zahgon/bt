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
package bt.tracker.http.urlencoding;

import com.google.common.base.CharMatcher;
import com.google.common.primitives.Longs;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * A class that represents a parameter in the query string, along with it's decoded value. This class exists because
 * the tracker protocol requires encoding/decoding binary fields out of the query string, that are not part of any Charset
 */
public class BinaryQueryNamedValue {

    private static final CharMatcher SAFE_CHAR = CharMatcher.inRange('A', 'Z').or(CharMatcher.inRange('a', 'z')).or(CharMatcher.anyOf("-._~"));

    private final String name;

    private final byte[] value;

    /**
     * Create a new named value that is in a query string
     *
     * @param name  the name of the value
     * @param value the value
     */
    public BinaryQueryNamedValue(String name, byte[] value) {
        this.name = name;
        this.value = value;
        if (!SAFE_CHAR.matchesAllOf(name)) {
            throw new IllegalArgumentException("name must be safe: " + name);
        }
    }

    /**
     * Create a new named value that is in a query string. Will be sent as UTF-8.
     *
     * @param name  the name of the value
     * @param value the value
     */
    public BinaryQueryNamedValue(String name, String value) {
        this(name, value, StandardCharsets.UTF_8);
    }

    /**
     * Create a new named value that is in a query string
     *
     * @param name         the name of the value
     * @param value        the value
     * @param wireEncoding the charset to encode the value with when sent in a urlrequest
     */
    public BinaryQueryNamedValue(String name, String value, Charset wireEncoding) {
        this(name, value.getBytes(wireEncoding));
    }

    /**
     * Create a new named value that is in a query string. Will be sent as UTF-8.
     *
     * @param name  the name of the value
     * @param value the value
     */
    public BinaryQueryNamedValue(String name, long value) {
        this(name, Long.toString(value), StandardCharsets.US_ASCII);
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValueAsUtf8Str() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValue(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getValueAsLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUrlEncodedValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private char lowerBitsToAscii(int b) {
        int lowerFourBits = b & 0xF;
        if (lowerFourBits < 10)
            return (char) ('0' + lowerFourBits);
        return (char) ('A' + (lowerFourBits - 10));
    }
}
