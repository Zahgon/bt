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
package bt.net.pipeline;

import bt.net.Peer;
import bt.net.buffer.BorrowedBuffer;
import bt.net.buffer.BufferMutator;
import bt.protocol.Message;
import bt.protocol.handler.MessageHandler;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public abstract class ChannelPipelineBuilder {

    private final Peer peer;

    private ByteChannel channel;

    private MessageHandler<Message> protocol;

    private BorrowedBuffer<ByteBuffer> inboundBuffer;

    private BorrowedBuffer<ByteBuffer> outboundBuffer;

    private List<BufferMutator> decoders;

    private List<BufferMutator> encoders;

    ChannelPipelineBuilder(Peer peer) {
        this.peer = Objects.requireNonNull(peer);
    }

    public ChannelPipelineBuilder channel(ByteChannel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChannelPipelineBuilder protocol(MessageHandler<Message> protocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChannelPipelineBuilder inboundBuffer(BorrowedBuffer<ByteBuffer> inboundBuffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChannelPipelineBuilder outboundBuffer(BorrowedBuffer<ByteBuffer> outboundBuffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChannelPipelineBuilder decoders(BufferMutator firstDecoder, BufferMutator... otherDecoders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChannelPipelineBuilder encoders(BufferMutator firstEncoder, BufferMutator... otherEncoders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<BufferMutator> asList(BufferMutator firstMutator, BufferMutator... otherMutators) {
        List<BufferMutator> mutators = new ArrayList<>();
        mutators.add(firstMutator);
        if (otherMutators != null) {
            mutators.addAll(Arrays.asList(otherMutators));
        }
        return mutators;
    }

    public ChannelPipeline build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract ChannelPipeline doBuild(Peer peer, ByteChannel channel, MessageHandler<Message> protocol, Optional<BorrowedBuffer<ByteBuffer>> inboundBuffer, Optional<BorrowedBuffer<ByteBuffer>> outboundBuffer, List<BufferMutator> decoders, List<BufferMutator> encoders);
}
