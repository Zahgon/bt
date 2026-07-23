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
package bt.torrent.fileselector;

/**
 * @since 1.7
 * @deprecated use {@link FilePriority} instead
 */
@Deprecated
public class SelectionResult {

    public static Builder select() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SelectionResult skip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final boolean skip;

    private SelectionResult(boolean skip) {
        this.skip = skip;
    }

    public boolean shouldSkip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // later we may add more options:
    // - priority
    // - nofify-on-completed
    // etc.
    /**
     * @since 1.7
     */
    public static class Builder {

        private Builder() {
        }

        public SelectionResult build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
