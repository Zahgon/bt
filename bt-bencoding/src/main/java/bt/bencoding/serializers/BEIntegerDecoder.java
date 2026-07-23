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
import bt.bencoding.types.BEInteger;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;

class BEIntegerDecoder extends BEPrefixedTypeDecoder<BEInteger> {

    private enum State {

        // haven't read anything
        EXPECT_DIGIT_OR_MINUS,
        // Read '-', so a zero after is invalid
        EXPECT_NON_ZERO_DIGIT,
        // Read partial number. Number may be done, or more digits
        EXPECT_DIGIT_OR_END,
        // Number fully read. Either after a beginning zero, or number was built.
        DONE,
        // Invalid state, irrecoverable.
        ERROR
    }

    private State currState = State.EXPECT_DIGIT_OR_MINUS;

    BEIntegerDecoder() {
    }

    @Override
    protected boolean doAccept(int b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void ensureDigit(char c) {
        if (!BEParser.IS_DIGIT.matches(c)) {
            throw illegalCharacterRead(c);
        }
    }

    private IllegalArgumentException illegalCharacterRead(char c) {
        currState = State.ERROR;
        return new IllegalArgumentException("Unexpected token while reading integer (as ASCII char): " + c);
    }

    @Override
    protected boolean acceptEOF() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BEType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected BEInteger doBuild(byte[] content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
