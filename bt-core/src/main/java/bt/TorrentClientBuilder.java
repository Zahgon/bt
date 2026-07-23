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

import bt.data.Storage;
import bt.magnet.MagnetUri;
import bt.magnet.MagnetUriParser;
import bt.metainfo.IMetadataService;
import bt.metainfo.Torrent;
import bt.processor.ProcessingContext;
import bt.processor.ProcessingStage;
import bt.processor.listener.ListenerSource;
import bt.processor.listener.ProcessingEvent;
import bt.processor.magnet.MagnetContext;
import bt.processor.torrent.TorrentContext;
import bt.runtime.BtRuntime;
import bt.torrent.callbacks.FileDownloadCompleteCallback;
import bt.torrent.fileselector.FilePrioritySkipSelector;
import bt.torrent.selector.PieceSelector;
import bt.torrent.selector.RarestFirstSelector;
import bt.torrent.selector.SequentialSelector;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class TorrentClientBuilder<B extends TorrentClientBuilder> extends BaseClientBuilder<B> {

    private Storage storage;

    private URL torrentUrl;

    private Supplier<Torrent> torrentSupplier;

    private MagnetUri magnetUri;

    private FilePrioritySkipSelector fileSelector;

    private PieceSelector pieceSelector;

    private List<Consumer<Torrent>> torrentConsumers;

    private List<Runnable> fileSelectionListeners;

    private List<FileDownloadCompleteCallback> fileCompletionHandlers;

    private List<Consumer<Torrent>> downloadCompleteListeners;

    private boolean stopWhenDownloaded;

    /**
     * @since 1.4
     */
    protected TorrentClientBuilder() {
        // set default piece selector
        this.pieceSelector = RarestFirstSelector.randomizedRarest();
    }

    @SuppressWarnings("unchecked")
    public B storage(Storage storage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B torrent(URL torrentUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B torrent(Supplier<Torrent> torrentSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B magnet(String magnetUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B magnet(MagnetUri magnetUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B selector(PieceSelector pieceSelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public B sequentialSelector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public B rarestSelector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public B randomizedRarestSelector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B stopWhenDownloaded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B afterTorrentFetched(Consumer<Torrent> torrentConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B fileSelector(FilePrioritySkipSelector fileSelector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B afterFilesChosen(Runnable runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B afterFileDownloaded(FileDownloadCompleteCallback callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public B afterDownloaded(Consumer<Torrent> runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ProcessingContext buildProcessingContext(BtRuntime runtime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private FileDownloadCompleteCallback getCompletionCallback() {
        if (fileCompletionHandlers == null || fileCompletionHandlers.isEmpty()) {
            return null;
        }
        final List<FileDownloadCompleteCallback> callbacks = Collections.unmodifiableList(new ArrayList<>(fileCompletionHandlers));
        return (torrent, tf, s) -> {
            for (FileDownloadCompleteCallback callback : callbacks) {
                callback.fileDownloadCompleted(torrent, tf, s);
            }
        };
    }

    @Override
    protected <C extends ProcessingContext> void collectStageListeners(ListenerSource<C> listenerSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Torrent fetchTorrentFromUrl(BtRuntime runtime, URL metainfoUrl) {
        return runtime.service(IMetadataService.class).fromUrl(metainfoUrl);
    }
}
