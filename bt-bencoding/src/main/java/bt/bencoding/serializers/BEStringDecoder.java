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
import bt.bencoding.types.BEString;

class BEStringDecoder implements BEObjectDecoder<BEString> {

    static final char DELIMITER = ':';

    private byte[] buf;

    private long length;

    private int bytesAcceptedCount;

    private boolean shouldReadBody;

    BEStringDecoder() {
    }

    @Override
    public boolean accept(int b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BEString build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BEType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
