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

import java.util.ArrayList;
import java.util.List;

/**
 * A builder class to make a tracker query request with the correct encoding
 */
public class TrackerQueryBuilder {

    private List<BinaryQueryNamedValue> namedValues = new ArrayList<>();

    public void add(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(String name, byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(String name, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
