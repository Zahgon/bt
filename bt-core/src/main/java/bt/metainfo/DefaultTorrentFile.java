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
package bt.metainfo;

import bt.BtException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class DefaultTorrentFile implements TorrentFile {

    private final long size;

    private final List<String> pathElements;

    public DefaultTorrentFile(long size, List<String> pathElements) {
        this.size = size;
        this.pathElements = Collections.unmodifiableList(new ArrayList<>(pathElements));
        validateInternals();
    }

    private void validateInternals() {
        if (size < 0) {
            throw new BtException("Invalid torrent file size: " + size);
        }
        if (pathElements == null || pathElements.isEmpty()) {
            throw new BtException("Can't create torrent file without path");
        }
    }

    @Override
    public long getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getPathElements() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
