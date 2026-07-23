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
package bt.net;

import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.SelectorProvider;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Selector decorator with some convenient extensions, like {@link #wakeupAndRegister(SelectableChannel, int, Object)}.
 *
 * @since 1.5
 */
public class SharedSelector extends Selector {

    private final Selector delegate;

    private final ReentrantReadWriteLock registrationLock;

    private volatile boolean selectInProgress;

    public SharedSelector(Selector delegate) {
        this.delegate = delegate;
        this.registrationLock = new ReentrantReadWriteLock();
    }

    @Override
    public boolean isOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SelectorProvider provider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<SelectionKey> keys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<SelectionKey> selectedKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int selectNow() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int select(long timeout) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int select() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Selector wakeup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void wakeupAndRegister(SelectableChannel channel, int ops, Object attachment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<SelectionKey> keyFor(SelectableChannel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
