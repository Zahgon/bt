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
package bt.peer.lan;

import java.util.Random;

/**
 * Opaque valueStr, allowing the sending client to filter out its own announces if it receives them via multicast loopback.
 *
 * @since 1.6
 */
public class Cookie {

    private static final int UNDEFINED = -1;

    public static Cookie unknownCookie() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Cookie UNKNOWN_COOKIE = new UnknownCookie();

    private static class UnknownCookie extends Cookie {
    }

    public static Cookie newCookie() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Cookie fromString(String s) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean sameValue(Cookie c1, Cookie c2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int maxLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final int value;

    private final String valueStr;

    private Cookie() {
        this.value = UNDEFINED;
        this.valueStr = null;
    }

    private Cookie(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Negative valueStr: " + value);
        }
        this.value = value;
        this.valueStr = Integer.toString(value, 16);
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
