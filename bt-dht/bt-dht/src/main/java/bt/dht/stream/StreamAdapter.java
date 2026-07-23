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
package bt.dht.stream;

import java.util.Iterator;
import java.util.Objects;
import java.util.Spliterators;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * @param <T> This stream's item type
 * @since 1.7
 */
public class StreamAdapter<T> {

    private final BlockingQueue<T> blockingQueue;

    private final AtomicBoolean streamFinished;

    /**
     * Thread, that is currently in the process of retrieving the next item
     * Can be null, if there is no such thread at the moment
     */
    private final AtomicReference<ConsumerThread> consumerThread;

    public StreamAdapter() {
        this.blockingQueue = new LinkedBlockingQueue<>();
        this.streamFinished = new AtomicBoolean(false);
        this.consumerThread = new AtomicReference<>(null);
    }

    public synchronized void finishStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized boolean addItem(T item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<T> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class ConsumerThread {

        private final Thread thread;

        private final boolean newItemExpected;

        ConsumerThread(Thread thread, boolean newItemExpected) {
            this.thread = thread;
            this.newItemExpected = newItemExpected;
        }

        public Thread getThread() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isNewItemExpected() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
