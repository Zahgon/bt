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
package bt.net;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ProtocolFamily;
import java.net.StandardProtocolFamily;

/**
 * @since 1.6
 */
public class InternetProtocolUtils {

    private static final int IP4_BYTES = 4;

    private static final int IP6_BYTES = 16;

    public static ProtocolFamily getProtocolFamily(InetAddress address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isIP4(InetSocketAddress address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isIP6(InetSocketAddress address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getLiteralIP(InetAddress address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
