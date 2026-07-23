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
package bt.bencoding.serializers;

import bt.bencoding.BEType;
import bt.bencoding.model.BEObject;
import bt.bencoding.types.BEInteger;
import bt.bencoding.types.BEList;
import bt.bencoding.types.BEMap;
import bt.bencoding.types.BEString;
import com.google.common.base.CharMatcher;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Objects;

/**
 * BEncoding parser. Should be closed when the source is processed.
 *
 * @since 1.0
 */
public class BEParser implements AutoCloseable {

    public static final CharMatcher IS_DIGIT = CharMatcher.inRange('0', '9');

    static final char EOF = 'e';

    static final char INTEGER_PREFIX = 'i';

    static final char LIST_PREFIX = 'l';

    static final char MAP_PREFIX = 'd';

    private Scanner scanner;

    private final BEType type;

    private Object parsedObject;

    /**
     * Create a parser for the provided URL's content.
     *
     * @param url URL's content must be a well-formed bencoded document.
     * @since 1.0
     */
    public BEParser(URL url) {
        Objects.requireNonNull(url, "Missing URL");
        try {
            this.scanner = new Scanner(url.openStream());
        } catch (IOException e) {
            throw new BtParseException("Failed to open stream for URL: " + url, new byte[0], e);
        }
        this.type = getTypeForPrefix((char) scanner.peek());
    }

    /**
     * Create a parser for the provided binary input.
     *
     * @param in Input's content must be a well-formed bencoded document.
     * @since 1.0
     */
    public BEParser(InputStream in) {
        Objects.requireNonNull(in, "Input stream is null");
        this.scanner = new Scanner(in);
        this.type = getTypeForPrefix((char) scanner.peek());
    }

    /**
     * Create a parser for the provided bencoded document.
     *
     * @param bs Bencoded document.
     * @since 1.0
     */
    public BEParser(byte[] bs) {
        if (bs == null || bs.length == 0) {
            throw new IllegalArgumentException("Can't parse bytes array: null or empty");
        }
        this.scanner = new Scanner(bs);
        this.type = getTypeForPrefix((char) scanner.peek());
    }

    public BEType readType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static char getPrefixForType(BEType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BEType getTypeForPrefix(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BEObjectDecoder<? extends BEObject<?>> builderForType(BEType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BEString readString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BEInteger readInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BEList readList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BEMap readMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T extends BEObject> T readObject(BEType type, Class<? extends BEObjectDecoder<T>> builderClass) {
        assertType(type);
        @SuppressWarnings("unchecked")
        T result = (T) parsedObject;
        if (result == null) {
            try {
                // relying on the default constructor being present
                parsedObject = result = scanner.readObject(builderClass.getDeclaredConstructor().newInstance());
            } catch (Exception e) {
                throw new BtParseException("Failed to read from encoded data", scanner.getScannedContents(), e);
            }
        }
        return result;
    }

    private void assertType(BEType type) {
        if (type == null) {
            throw new NullPointerException("Invalid type -- null");
        }
        if (this.type != type) {
            throw new IllegalStateException("Can't read " + type.name().toLowerCase() + " from: " + this.type.name().toLowerCase());
        }
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
