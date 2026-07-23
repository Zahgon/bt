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
package bt.service;

import bt.runtime.Config;
import java.time.Duration;
import java.util.Objects;
import java.util.Optional;

/**
 * @since 1.1
 */
public class LifecycleBinding {

    public static Builder bind(Runnable r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Optional<String> description;

    private Runnable r;

    private boolean async;

    private LifecycleBinding(String description, Runnable r, boolean async) {
        this.description = Optional.ofNullable(description);
        this.r = r;
        this.async = async;
    }

    public Optional<String> getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Runnable getRunnable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.1
     */
    public static class Builder {

        private Runnable r;

        private String description;

        private boolean async;

        private Builder(Runnable r) {
            this.r = Objects.requireNonNull(r);
        }

        public Builder description(String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder async() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public LifecycleBinding build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
