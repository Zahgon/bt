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
package bt.protocol;

import bt.BtException;
import bt.net.buffer.ByteBufferView;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.BitSet;

/**
 * Provides utility functions for binary protocol implementations.
 *
 * @since 1.0
 */
public class Protocols {

    //-------------------------//
    //--- utility functions ---//
    //-------------------------//
    public static byte[] getLongBytes(long l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] getIntBytes(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] getShortBytes(int s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long readLong(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Long readLong(ByteBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readInt(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Integer readInt(ByteBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readInt(ByteBufferView buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean canReadInt(ByteBufferView buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static short readShort(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Short readShort(ByteBuffer buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Short readShort(ByteBufferView buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void verifyPayloadHasLength(Class<? extends Message> type, int expectedLength, int actualLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setBit(byte[] bytes, BitOrder bitOrder, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getBit(byte[] bytes, BitOrder bitOrder, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSet(byte[] bytes, BitOrder bitOrder, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toHex(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static char forHexDigit(int b) {
        if (b < 0 || b >= 16) {
            throw new IllegalArgumentException("Illegal hexadecimal digit: " + b);
        }
        return (b < 10) ? (char) ('0' + b) : (char) ('a' + b - 10);
    }

    public static byte[] fromHex(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] infoHashFromBase32(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int hexDigit(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        } else if (c >= 'A' && c <= 'F') {
            return c - 'A' + 10;
        } else if (c >= 'a' && c <= 'f') {
            return c - 'a' + 10;
        }
        throw new IllegalArgumentException("Illegal hexadecimal character: " + c);
    }

    public static byte[] reverseBits(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte reverseBits(byte b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BitSet copyOf(BitSet bitSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
