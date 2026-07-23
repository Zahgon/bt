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
package yourip;

import bt.bencoding.model.BEObject;
import bt.bencoding.types.BEMap;
import bt.bencoding.types.BEString;
import bt.protocol.extended.ExtendedMessage;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

public class YourIP extends ExtendedMessage {

    private static final String id = "yourip";

    private static final String addressField = "address";

    public static String id() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String addressField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final String address;

    public YourIP(String address) {
        this.address = address;
    }

    public String getAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void writeTo(OutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
