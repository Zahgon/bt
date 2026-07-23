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
package bt.data.range;

import bt.data.BlockSet;
import bt.data.DataRange;
import java.util.function.Function;

/**
 * @since 1.3
 */
public class Ranges {

    public static <T extends Range<T>> BlockRange<T> blockRange(T range, long transferBlockSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Range<T>> Range<T> synchronizedRange(T range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DataRange synchronizedDataRange(DataRange range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DataRange dataRange(BlockRange<DataRange> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DataRange synchronizedDataRange(BlockRange<DataRange> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BlockSet synchronizedBlockSet(BlockSet blockSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
