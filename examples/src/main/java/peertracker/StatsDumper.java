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
package peertracker;

import bt.metainfo.TorrentId;
import bt.net.Peer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.UUID;

public class StatsDumper {

    private static final Logger LOGGER = LoggerFactory.getLogger(StatsDumper.class);

    private static final String DUMP_PATH = "./stats.txt";

    private final long startedAt;

    public StatsDumper(long startedAt) {
        this.startedAt = startedAt;
    }

    public void dumpStats(Map<TorrentId, PeerStats> aggregateStats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int getAvailableDataPercentage(PeerStats.Counter counter) {
        int completed = counter.getPiecesCompleted();
        int remaining = counter.getPiecesRemaining();
        if (counter.getPiecesCompleted() == 0) {
            return 0;
        } else if (counter.getPiecesRemaining() == 0) {
            return 100;
        }
        int total = remaining + completed;
        System.out.println("Total: " + total + ", completed: " + completed + ", remaining: " + remaining);
        return (counter.getPiecesCompleted() / total) * 100;
    }
}
