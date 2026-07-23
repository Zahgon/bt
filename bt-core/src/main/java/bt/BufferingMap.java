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
package bt;

import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;

/**
 * Convenient utility class to create maps, that act as temporary buffers
 * for storing values between their initial collection and retrieval for further processing.
 *
 * Thread-safe.
 *
 * @param <K> Key type
 * @param <E> Collection element type
 * @since 1.6
 */
public class BufferingMap<K, E> {

    private final ConcurrentMap<K, Collection<E>> m;

    private final Supplier<? extends Collection<E>> valueSupplier;

    /**
     * @param valueSupplier Factory of new containers for elements
     * @since 1.6
     */
    public BufferingMap(Supplier<? extends Collection<E>> valueSupplier) {
        this.m = new ConcurrentHashMap<>();
        this.valueSupplier = valueSupplier;
    }

    public synchronized boolean containsKey(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void add(K key, E element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized Collection<E> removeCopy(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
