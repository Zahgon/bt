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
package bt.torrent.messaging;

import bt.protocol.Message;
import bt.torrent.compiler.CompilerVisitor;
import bt.torrent.compiler.MessagingAgentCompiler;
import java.lang.invoke.MethodHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class DefaultMessageRouter implements MessageRouter {

    private MessagingAgentCompiler compiler;

    private List<MessageConsumer<Message>> genericConsumers;

    private Map<Class<?>, Collection<MessageConsumer<?>>> typedConsumers;

    private List<MessageProducer> producers;

    // collection of added consumers/producers in the form of runnable "commands"..
    // quick and dirty!
    private List<Runnable> changes;

    private final Object changesLock;

    public DefaultMessageRouter() {
        this(Collections.emptyList());
    }

    public DefaultMessageRouter(Collection<Object> messagingAgents) {
        this.compiler = new MessagingAgentCompiler();
        this.genericConsumers = new ArrayList<>();
        this.typedConsumers = new HashMap<>();
        this.producers = new ArrayList<>();
        this.changes = new ArrayList<>();
        this.changesLock = new Object();
        messagingAgents.forEach(this::registerMessagingAgent);
    }

    @Override
    public final void registerMessagingAgent(Object agent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unregisterMessagingAgent(Object agent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private void addConsumers(List<MessageConsumer<?>> messageConsumers) {
        List<MessageConsumer<Message>> genericConsumers = new ArrayList<>();
        Map<Class<?>, Collection<MessageConsumer<?>>> typedMessageConsumers = new HashMap<>();
        messageConsumers.forEach(consumer -> {
            Class<?> consumedType = consumer.getConsumedType();
            if (Message.class.equals(consumedType)) {
                genericConsumers.add((MessageConsumer<Message>) consumer);
            } else {
                typedMessageConsumers.computeIfAbsent(consumedType, k -> new ArrayList<>()).add(consumer);
            }
        });
        synchronized (changesLock) {
            this.changes.add(() -> {
                this.genericConsumers.addAll(genericConsumers);
                typedMessageConsumers.keySet().forEach(key -> this.typedConsumers.computeIfAbsent(key, k -> new ArrayList<>()).addAll(typedMessageConsumers.get(key)));
            });
        }
    }

    private void addProducers(Collection<MessageProducer> producers) {
        synchronized (changesLock) {
            this.changes.add(() -> {
                this.producers.addAll(producers);
            });
        }
    }

    @Override
    public void consume(Message message, MessageContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T extends Message> void doConsume(T message, MessageContext context) {
        genericConsumers.forEach(consumer -> {
            consumer.consume(message, context);
        });
        Collection<MessageConsumer<?>> consumers = typedConsumers.get(message.getClass());
        if (consumers != null) {
            consumers.forEach(consumer -> {
                @SuppressWarnings("unchecked")
                MessageConsumer<T> typedConsumer = (MessageConsumer<T>) consumer;
                typedConsumer.consume(message, context);
            });
        }
    }

    @Override
    public void produce(Consumer<Message> messageConsumer, MessageContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void mergeChanges() {
        synchronized (changesLock) {
            if (!changes.isEmpty()) {
                changes.forEach(Runnable::run);
                changes.clear();
            }
        }
    }

    private static class CollectingCompilerVisitor implements CompilerVisitor {

        private Object agent;

        private final List<MessageConsumer<?>> consumers;

        private final List<MessageProducer> producers;

        public CollectingCompilerVisitor(Object agent) {
            this.agent = agent;
            this.consumers = new ArrayList<>();
            this.producers = new ArrayList<>();
        }

        @Override
        public <T extends Message> void visitConsumer(Class<T> consumedType, MethodHandle handle) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void visitProducer(MethodHandle handle) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<MessageProducer> getProducers() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<MessageConsumer<?>> getConsumers() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
