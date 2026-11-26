package okhttp3.internal.http2;

import androidx.activity.AbstractC0068h;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.platform.Platform;
import p093l5.C1386i;
import p140r6.AbstractC1804b;
import p140r6.C1820k;
import p140r6.C1823n;
import p140r6.InterfaceC1821l;
import p140r6.InterfaceC1822m;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;
import p193z5.C2331m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Http2Connection implements Closeable {
    public static final int AWAIT_PING = 3;
    public static final Companion Companion = new Companion(null);
    private static final Settings DEFAULT_SETTINGS;
    public static final int DEGRADED_PING = 2;
    public static final int DEGRADED_PONG_TIMEOUT_NS = 1000000000;
    public static final int INTERVAL_PING = 1;
    public static final int OKHTTP_CLIENT_WINDOW_SIZE = 16777216;
    private long awaitPingsSent;
    private long awaitPongsReceived;
    private final boolean client;
    private final String connectionName;
    private final Set<Integer> currentPushRequests;
    private long degradedPingsSent;
    private long degradedPongDeadlineNs;
    private long degradedPongsReceived;
    private long intervalPingsSent;
    private long intervalPongsReceived;
    private boolean isShutdown;
    private int lastGoodStreamId;
    private final Listener listener;
    private int nextStreamId;
    private final Settings okHttpSettings;
    private Settings peerSettings;
    private final PushObserver pushObserver;
    private final TaskQueue pushQueue;
    private long readBytesAcknowledged;
    private long readBytesTotal;
    private final ReaderRunnable readerRunnable;
    private final TaskQueue settingsListenerQueue;
    private final Socket socket;
    private final Map<Integer, Http2Stream> streams;
    private final TaskRunner taskRunner;
    private long writeBytesMaximum;
    private long writeBytesTotal;
    private final Http2Writer writer;
    private final TaskQueue writerQueue;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Builder {
        private boolean client;
        public String connectionName;
        private Listener listener;
        private int pingIntervalMillis;
        private PushObserver pushObserver;
        public InterfaceC1821l sink;
        public Socket socket;
        public InterfaceC1822m source;
        private final TaskRunner taskRunner;

        public Builder(boolean z6, TaskRunner taskRunner) {
            AbstractC2326h.m5099e("taskRunner", taskRunner);
            this.client = z6;
            this.taskRunner = taskRunner;
            this.listener = Listener.REFUSE_INCOMING_STREAMS;
            this.pushObserver = PushObserver.CANCEL;
        }

        public static /* synthetic */ Builder socket$default(Builder builder, Socket socket, String str, InterfaceC1822m interfaceC1822m, InterfaceC1821l interfaceC1821l, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                str = Util.peerName(socket);
            }
            if ((i7 & 4) != 0) {
                interfaceC1822m = AbstractC1804b.m4111c(AbstractC1804b.m4117i(socket));
            }
            if ((i7 & 8) != 0) {
                interfaceC1821l = AbstractC1804b.m4110b(AbstractC1804b.m4116h(socket));
            }
            return builder.socket(socket, str, interfaceC1822m, interfaceC1821l);
        }

        public final Http2Connection build() {
            return new Http2Connection(this);
        }

        public final boolean getClient$okhttp() {
            return this.client;
        }

        public final String getConnectionName$okhttp() {
            String str = this.connectionName;
            if (str != null) {
                return str;
            }
            AbstractC2326h.m5102h("connectionName");
            throw null;
        }

        public final Listener getListener$okhttp() {
            return this.listener;
        }

        public final int getPingIntervalMillis$okhttp() {
            return this.pingIntervalMillis;
        }

        public final PushObserver getPushObserver$okhttp() {
            return this.pushObserver;
        }

        public final InterfaceC1821l getSink$okhttp() {
            InterfaceC1821l interfaceC1821l = this.sink;
            if (interfaceC1821l != null) {
                return interfaceC1821l;
            }
            AbstractC2326h.m5102h("sink");
            throw null;
        }

        public final Socket getSocket$okhttp() {
            Socket socket = this.socket;
            if (socket != null) {
                return socket;
            }
            AbstractC2326h.m5102h("socket");
            throw null;
        }

        public final InterfaceC1822m getSource$okhttp() {
            InterfaceC1822m interfaceC1822m = this.source;
            if (interfaceC1822m != null) {
                return interfaceC1822m;
            }
            AbstractC2326h.m5102h("source");
            throw null;
        }

        public final TaskRunner getTaskRunner$okhttp() {
            return this.taskRunner;
        }

        public final Builder listener(Listener listener) {
            AbstractC2326h.m5099e("listener", listener);
            this.listener = listener;
            return this;
        }

        public final Builder pingIntervalMillis(int i7) {
            this.pingIntervalMillis = i7;
            return this;
        }

        public final Builder pushObserver(PushObserver pushObserver) {
            AbstractC2326h.m5099e("pushObserver", pushObserver);
            this.pushObserver = pushObserver;
            return this;
        }

        public final void setClient$okhttp(boolean z6) {
            this.client = z6;
        }

        public final void setConnectionName$okhttp(String str) {
            AbstractC2326h.m5099e("<set-?>", str);
            this.connectionName = str;
        }

        public final void setListener$okhttp(Listener listener) {
            AbstractC2326h.m5099e("<set-?>", listener);
            this.listener = listener;
        }

        public final void setPingIntervalMillis$okhttp(int i7) {
            this.pingIntervalMillis = i7;
        }

        public final void setPushObserver$okhttp(PushObserver pushObserver) {
            AbstractC2326h.m5099e("<set-?>", pushObserver);
            this.pushObserver = pushObserver;
        }

        public final void setSink$okhttp(InterfaceC1821l interfaceC1821l) {
            AbstractC2326h.m5099e("<set-?>", interfaceC1821l);
            this.sink = interfaceC1821l;
        }

        public final void setSocket$okhttp(Socket socket) {
            AbstractC2326h.m5099e("<set-?>", socket);
            this.socket = socket;
        }

        public final void setSource$okhttp(InterfaceC1822m interfaceC1822m) {
            AbstractC2326h.m5099e("<set-?>", interfaceC1822m);
            this.source = interfaceC1822m;
        }

        public final Builder socket(Socket socket) {
            AbstractC2326h.m5099e("socket", socket);
            return socket$default(this, socket, null, null, null, 14, null);
        }

        public final Builder socket(Socket socket, String str) {
            AbstractC2326h.m5099e("socket", socket);
            AbstractC2326h.m5099e("peerName", str);
            return socket$default(this, socket, str, null, null, 12, null);
        }

        public final Builder socket(Socket socket, String str, InterfaceC1822m interfaceC1822m) {
            AbstractC2326h.m5099e("socket", socket);
            AbstractC2326h.m5099e("peerName", str);
            AbstractC2326h.m5099e("source", interfaceC1822m);
            return socket$default(this, socket, str, interfaceC1822m, null, 8, null);
        }

        public final Builder socket(Socket socket, String str, InterfaceC1822m interfaceC1822m, InterfaceC1821l interfaceC1821l) {
            String strConcat;
            AbstractC2326h.m5099e("socket", socket);
            AbstractC2326h.m5099e("peerName", str);
            AbstractC2326h.m5099e("source", interfaceC1822m);
            AbstractC2326h.m5099e("sink", interfaceC1821l);
            setSocket$okhttp(socket);
            if (this.client) {
                strConcat = Util.okHttpName + ' ' + str;
            } else {
                strConcat = "MockWebServer ".concat(str);
            }
            setConnectionName$okhttp(strConcat);
            setSource$okhttp(interfaceC1822m);
            setSink$okhttp(interfaceC1821l);
            return this;
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        public final Settings getDEFAULT_SETTINGS() {
            return Http2Connection.DEFAULT_SETTINGS;
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static abstract class Listener {
        public static final Companion Companion = new Companion(null);
        public static final Listener REFUSE_INCOMING_STREAMS = new Listener() { // from class: okhttp3.internal.http2.Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1
            @Override // okhttp3.internal.http2.Http2Connection.Listener
            public void onStream(Http2Stream http2Stream) {
                AbstractC2326h.m5099e("stream", http2Stream);
                http2Stream.close(ErrorCode.REFUSED_STREAM, null);
            }
        };

        /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
        public static final class Companion {
            public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
                this();
            }

            private Companion() {
            }
        }

        public void onSettings(Http2Connection http2Connection, Settings settings) {
            AbstractC2326h.m5099e("connection", http2Connection);
            AbstractC2326h.m5099e("settings", settings);
        }

        public abstract void onStream(Http2Stream http2Stream);
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class ReaderRunnable implements Http2Reader.Handler, InterfaceC2208a {
        private final Http2Reader reader;
        final /* synthetic */ Http2Connection this$0;

        public ReaderRunnable(Http2Connection http2Connection, Http2Reader http2Reader) {
            AbstractC2326h.m5099e("reader", http2Reader);
            this.this$0 = http2Connection;
            this.reader = http2Reader;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void alternateService(int i7, String str, C1823n c1823n, String str2, int i8, long j7) {
            AbstractC2326h.m5099e("origin", str);
            AbstractC2326h.m5099e("protocol", c1823n);
            AbstractC2326h.m5099e("host", str2);
        }

        public final void applyAndAckSettings(boolean z6, Settings settings) {
            long initialWindowSize;
            int i7;
            Http2Stream[] http2StreamArr;
            AbstractC2326h.m5099e("settings", settings);
            final C2331m c2331m = new C2331m();
            Http2Writer writer = this.this$0.getWriter();
            final Http2Connection http2Connection = this.this$0;
            synchronized (writer) {
                synchronized (http2Connection) {
                    try {
                        Settings peerSettings = http2Connection.getPeerSettings();
                        if (!z6) {
                            Settings settings2 = new Settings();
                            settings2.merge(peerSettings);
                            settings2.merge(settings);
                            settings = settings2;
                        }
                        c2331m.f9483c = settings;
                        initialWindowSize = settings.getInitialWindowSize() - peerSettings.getInitialWindowSize();
                        http2StreamArr = (initialWindowSize == 0 || http2Connection.getStreams$okhttp().isEmpty()) ? null : (Http2Stream[]) http2Connection.getStreams$okhttp().values().toArray(new Http2Stream[0]);
                        http2Connection.setPeerSettings((Settings) c2331m.f9483c);
                        TaskQueue taskQueue = http2Connection.settingsListenerQueue;
                        final String str = http2Connection.getConnectionName$okhttp() + " onSettings";
                        final boolean z7 = true;
                        taskQueue.schedule(new Task(str, z7) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$applyAndAckSettings$lambda$7$lambda$6$$inlined$execute$default$1
                            @Override // okhttp3.internal.concurrent.Task
                            public long runOnce() {
                                http2Connection.getListener$okhttp().onSettings(http2Connection, (Settings) c2331m.f9483c);
                                return -1L;
                            }
                        }, 0L);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    http2Connection.getWriter().applyAndAckSettings((Settings) c2331m.f9483c);
                } catch (IOException e7) {
                    http2Connection.failConnection(e7);
                }
            }
            if (http2StreamArr != null) {
                for (Http2Stream http2Stream : http2StreamArr) {
                    synchronized (http2Stream) {
                        http2Stream.addBytesToWriteWindow(initialWindowSize);
                    }
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void data(boolean z6, int i7, InterfaceC1822m interfaceC1822m, int i8) {
            AbstractC2326h.m5099e("source", interfaceC1822m);
            if (this.this$0.pushedStream$okhttp(i7)) {
                this.this$0.pushDataLater$okhttp(i7, interfaceC1822m, i8, z6);
                return;
            }
            Http2Stream stream = this.this$0.getStream(i7);
            if (stream == null) {
                this.this$0.writeSynResetLater$okhttp(i7, ErrorCode.PROTOCOL_ERROR);
                long j7 = i8;
                this.this$0.updateConnectionFlowControl$okhttp(j7);
                interfaceC1822m.skip(j7);
                return;
            }
            stream.receiveData(interfaceC1822m, i8);
            if (z6) {
                stream.receiveHeaders(Util.EMPTY_HEADERS, true);
            }
        }

        public final Http2Reader getReader$okhttp() {
            return this.reader;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void goAway(int i7, ErrorCode errorCode, C1823n c1823n) {
            int i8;
            Object[] array;
            AbstractC2326h.m5099e("errorCode", errorCode);
            AbstractC2326h.m5099e("debugData", c1823n);
            c1823n.mo4120c();
            Http2Connection http2Connection = this.this$0;
            synchronized (http2Connection) {
                array = http2Connection.getStreams$okhttp().values().toArray(new Http2Stream[0]);
                http2Connection.isShutdown = true;
            }
            for (Http2Stream http2Stream : (Http2Stream[]) array) {
                if (http2Stream.getId() > i7 && http2Stream.isLocallyInitiated()) {
                    http2Stream.receiveRstStream(ErrorCode.REFUSED_STREAM);
                    this.this$0.removeStream$okhttp(http2Stream.getId());
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void headers(boolean z6, int i7, int i8, List<Header> list) {
            AbstractC2326h.m5099e("headerBlock", list);
            if (this.this$0.pushedStream$okhttp(i7)) {
                this.this$0.pushHeadersLater$okhttp(i7, list, z6);
                return;
            }
            final Http2Connection http2Connection = this.this$0;
            synchronized (http2Connection) {
                Http2Stream stream = http2Connection.getStream(i7);
                if (stream != null) {
                    stream.receiveHeaders(Util.toHeaders(list), z6);
                    return;
                }
                if (http2Connection.isShutdown) {
                    return;
                }
                if (i7 <= http2Connection.getLastGoodStreamId$okhttp()) {
                    return;
                }
                if (i7 % 2 == http2Connection.getNextStreamId$okhttp() % 2) {
                    return;
                }
                final Http2Stream http2Stream = new Http2Stream(i7, http2Connection, false, z6, Util.toHeaders(list));
                http2Connection.setLastGoodStreamId$okhttp(i7);
                http2Connection.getStreams$okhttp().put(Integer.valueOf(i7), http2Stream);
                TaskQueue taskQueueNewQueue = http2Connection.taskRunner.newQueue();
                final String str = http2Connection.getConnectionName$okhttp() + '[' + i7 + "] onStream";
                final boolean z7 = true;
                taskQueueNewQueue.schedule(new Task(str, z7) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$headers$lambda$2$$inlined$execute$default$1
                    @Override // okhttp3.internal.concurrent.Task
                    public long runOnce() {
                        try {
                            http2Connection.getListener$okhttp().onStream(http2Stream);
                            return -1L;
                        } catch (IOException e7) {
                            Platform.Companion.get().log("Http2Connection.Listener failure for " + http2Connection.getConnectionName$okhttp(), 4, e7);
                            try {
                                http2Stream.close(ErrorCode.PROTOCOL_ERROR, e7);
                                return -1L;
                            } catch (IOException unused) {
                                return -1L;
                            }
                        }
                    }
                }, 0L);
            }
        }

        @Override // p186y5.InterfaceC2208a
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            m5258invoke();
            return C1386i.f6605a;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void ping(boolean z6, final int i7, final int i8) {
            if (!z6) {
                TaskQueue taskQueue = this.this$0.writerQueue;
                final String str = this.this$0.getConnectionName$okhttp() + " ping";
                final Http2Connection http2Connection = this.this$0;
                final boolean z7 = true;
                taskQueue.schedule(new Task(str, z7) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$ping$$inlined$execute$default$1
                    @Override // okhttp3.internal.concurrent.Task
                    public long runOnce() throws IOException {
                        http2Connection.writePing(true, i7, i8);
                        return -1L;
                    }
                }, 0L);
                return;
            }
            Http2Connection http2Connection2 = this.this$0;
            synchronized (http2Connection2) {
                try {
                    if (i7 == 1) {
                        http2Connection2.intervalPongsReceived++;
                    } else if (i7 == 2) {
                        http2Connection2.degradedPongsReceived++;
                    } else if (i7 == 3) {
                        http2Connection2.awaitPongsReceived++;
                        AbstractC2326h.m5097c("null cannot be cast to non-null type java.lang.Object", http2Connection2);
                        http2Connection2.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void pushPromise(int i7, int i8, List<Header> list) throws Throwable {
            AbstractC2326h.m5099e("requestHeaders", list);
            this.this$0.pushRequestLater$okhttp(i8, list);
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void rstStream(int i7, ErrorCode errorCode) {
            AbstractC2326h.m5099e("errorCode", errorCode);
            if (this.this$0.pushedStream$okhttp(i7)) {
                this.this$0.pushResetLater$okhttp(i7, errorCode);
                return;
            }
            Http2Stream http2StreamRemoveStream$okhttp = this.this$0.removeStream$okhttp(i7);
            if (http2StreamRemoveStream$okhttp != null) {
                http2StreamRemoveStream$okhttp.receiveRstStream(errorCode);
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void settings(final boolean z6, final Settings settings) {
            AbstractC2326h.m5099e("settings", settings);
            TaskQueue taskQueue = this.this$0.writerQueue;
            final String str = this.this$0.getConnectionName$okhttp() + " applyAndAckSettings";
            final boolean z7 = true;
            taskQueue.schedule(new Task(str, z7) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1
                @Override // okhttp3.internal.concurrent.Task
                public long runOnce() {
                    this.applyAndAckSettings(z6, settings);
                    return -1L;
                }
            }, 0L);
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void windowUpdate(int i7, long j7) {
            if (i7 == 0) {
                Http2Connection http2Connection = this.this$0;
                synchronized (http2Connection) {
                    http2Connection.writeBytesMaximum = http2Connection.getWriteBytesMaximum() + j7;
                    http2Connection.notifyAll();
                }
                return;
            }
            Http2Stream stream = this.this$0.getStream(i7);
            if (stream != null) {
                synchronized (stream) {
                    stream.addBytesToWriteWindow(j7);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [okhttp3.internal.http2.ErrorCode] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, okhttp3.internal.http2.Http2Reader] */
        /* renamed from: invoke, reason: collision with other method in class */
        public void m5258invoke() throws Throwable {
            ErrorCode errorCode;
            ErrorCode errorCode2;
            ErrorCode errorCode3 = ErrorCode.INTERNAL_ERROR;
            IOException e7 = null;
            try {
                try {
                    this.reader.readConnectionPreface(this);
                    while (this.reader.nextFrame(false, this)) {
                    }
                    errorCode2 = ErrorCode.NO_ERROR;
                } catch (IOException e8) {
                    e7 = e8;
                } catch (Throwable th) {
                    th = th;
                    errorCode = errorCode3;
                    this.this$0.close$okhttp(errorCode, errorCode3, e7);
                    Util.closeQuietly(this.reader);
                    throw th;
                }
                try {
                    this.this$0.close$okhttp(errorCode2, ErrorCode.CANCEL, null);
                    errorCode = errorCode2;
                } catch (IOException e9) {
                    e7 = e9;
                    ErrorCode errorCode4 = ErrorCode.PROTOCOL_ERROR;
                    Http2Connection http2Connection = this.this$0;
                    http2Connection.close$okhttp(errorCode4, errorCode4, e7);
                    errorCode = http2Connection;
                    errorCode3 = this.reader;
                    Util.closeQuietly((Closeable) errorCode3);
                }
                errorCode3 = this.reader;
                Util.closeQuietly((Closeable) errorCode3);
            } catch (Throwable th2) {
                th = th2;
                this.this$0.close$okhttp(errorCode, errorCode3, e7);
                Util.closeQuietly(this.reader);
                throw th;
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void ackSettings() {
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void priority(int i7, int i8, int i9, boolean z6) {
        }
    }

    static {
        Settings settings = new Settings();
        settings.set(7, Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        settings.set(5, Http2.INITIAL_MAX_FRAME_SIZE);
        DEFAULT_SETTINGS = settings;
    }

    public Http2Connection(Builder builder) {
        AbstractC2326h.m5099e("builder", builder);
        boolean client$okhttp = builder.getClient$okhttp();
        this.client = client$okhttp;
        this.listener = builder.getListener$okhttp();
        this.streams = new LinkedHashMap();
        String connectionName$okhttp = builder.getConnectionName$okhttp();
        this.connectionName = connectionName$okhttp;
        this.nextStreamId = builder.getClient$okhttp() ? 3 : 2;
        TaskRunner taskRunner$okhttp = builder.getTaskRunner$okhttp();
        this.taskRunner = taskRunner$okhttp;
        TaskQueue taskQueueNewQueue = taskRunner$okhttp.newQueue();
        this.writerQueue = taskQueueNewQueue;
        this.pushQueue = taskRunner$okhttp.newQueue();
        this.settingsListenerQueue = taskRunner$okhttp.newQueue();
        this.pushObserver = builder.getPushObserver$okhttp();
        Settings settings = new Settings();
        if (builder.getClient$okhttp()) {
            settings.set(7, OKHTTP_CLIENT_WINDOW_SIZE);
        }
        this.okHttpSettings = settings;
        this.peerSettings = DEFAULT_SETTINGS;
        this.writeBytesMaximum = r2.getInitialWindowSize();
        this.socket = builder.getSocket$okhttp();
        this.writer = new Http2Writer(builder.getSink$okhttp(), client$okhttp);
        this.readerRunnable = new ReaderRunnable(this, new Http2Reader(builder.getSource$okhttp(), client$okhttp));
        this.currentPushRequests = new LinkedHashSet();
        if (builder.getPingIntervalMillis$okhttp() != 0) {
            final long nanos = TimeUnit.MILLISECONDS.toNanos(builder.getPingIntervalMillis$okhttp());
            final String strM150j = AbstractC0068h.m150j(connectionName$okhttp, " ping");
            taskQueueNewQueue.schedule(new Task(strM150j) { // from class: okhttp3.internal.http2.Http2Connection$special$$inlined$schedule$1
                @Override // okhttp3.internal.concurrent.Task
                public long runOnce() throws IOException {
                    boolean z6;
                    synchronized (this) {
                        if (this.intervalPongsReceived < this.intervalPingsSent) {
                            z6 = true;
                        } else {
                            this.intervalPingsSent++;
                            z6 = false;
                        }
                    }
                    if (z6) {
                        this.failConnection(null);
                        return -1L;
                    }
                    this.writePing(false, 1, 0);
                    return nanos;
                }
            }, nanos);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failConnection(IOException iOException) throws IOException {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        close$okhttp(errorCode, errorCode, iOException);
    }

    public static /* synthetic */ void start$default(Http2Connection http2Connection, boolean z6, TaskRunner taskRunner, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = true;
        }
        if ((i7 & 2) != 0) {
            taskRunner = TaskRunner.INSTANCE;
        }
        http2Connection.start(z6, taskRunner);
    }

    public final synchronized void awaitPong() {
        while (this.awaitPongsReceived < this.awaitPingsSent) {
            wait();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        close$okhttp(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void close$okhttp(ErrorCode errorCode, ErrorCode errorCode2, IOException iOException) throws IOException {
        int i7;
        Object[] array;
        AbstractC2326h.m5099e("connectionCode", errorCode);
        AbstractC2326h.m5099e("streamCode", errorCode2);
        if (Util.assertionsEnabled && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            shutdown(errorCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.streams.isEmpty()) {
                array = null;
            } else {
                array = this.streams.values().toArray(new Http2Stream[0]);
                this.streams.clear();
            }
        }
        Http2Stream[] http2StreamArr = (Http2Stream[]) array;
        if (http2StreamArr != null) {
            for (Http2Stream http2Stream : http2StreamArr) {
                try {
                    http2Stream.close(errorCode2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.writer.close();
        } catch (IOException unused3) {
        }
        try {
            this.socket.close();
        } catch (IOException unused4) {
        }
        this.writerQueue.shutdown();
        this.pushQueue.shutdown();
        this.settingsListenerQueue.shutdown();
    }

    public final void flush() {
        this.writer.flush();
    }

    public final boolean getClient$okhttp() {
        return this.client;
    }

    public final String getConnectionName$okhttp() {
        return this.connectionName;
    }

    public final int getLastGoodStreamId$okhttp() {
        return this.lastGoodStreamId;
    }

    public final Listener getListener$okhttp() {
        return this.listener;
    }

    public final int getNextStreamId$okhttp() {
        return this.nextStreamId;
    }

    public final Settings getOkHttpSettings() {
        return this.okHttpSettings;
    }

    public final Settings getPeerSettings() {
        return this.peerSettings;
    }

    public final long getReadBytesAcknowledged() {
        return this.readBytesAcknowledged;
    }

    public final long getReadBytesTotal() {
        return this.readBytesTotal;
    }

    public final ReaderRunnable getReaderRunnable() {
        return this.readerRunnable;
    }

    public final Socket getSocket$okhttp() {
        return this.socket;
    }

    public final synchronized Http2Stream getStream(int i7) {
        return this.streams.get(Integer.valueOf(i7));
    }

    public final Map<Integer, Http2Stream> getStreams$okhttp() {
        return this.streams;
    }

    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    public final Http2Writer getWriter() {
        return this.writer;
    }

    public final synchronized boolean isHealthy(long j7) {
        if (this.isShutdown) {
            return false;
        }
        if (this.degradedPongsReceived < this.degradedPingsSent) {
            if (j7 >= this.degradedPongDeadlineNs) {
                return false;
            }
        }
        return true;
    }

    public final Http2Stream newStream(List<Header> list, boolean z6) {
        AbstractC2326h.m5099e("requestHeaders", list);
        return newStream(0, list, z6);
    }

    public final synchronized int openStreamCount() {
        return this.streams.size();
    }

    public final void pushDataLater$okhttp(final int i7, InterfaceC1822m interfaceC1822m, final int i8, final boolean z6) {
        AbstractC2326h.m5099e("source", interfaceC1822m);
        final C1820k c1820k = new C1820k();
        long j7 = i8;
        interfaceC1822m.mo4178z(j7);
        interfaceC1822m.read(c1820k, j7);
        TaskQueue taskQueue = this.pushQueue;
        final String str = this.connectionName + '[' + i7 + "] onData";
        final boolean z7 = true;
        taskQueue.schedule(new Task(str, z7) { // from class: okhttp3.internal.http2.Http2Connection$pushDataLater$$inlined$execute$default$1
            @Override // okhttp3.internal.concurrent.Task
            public long runOnce() {
                try {
                    boolean zOnData = this.pushObserver.onData(i7, c1820k, i8, z6);
                    if (zOnData) {
                        this.getWriter().rstStream(i7, ErrorCode.CANCEL);
                    }
                    if (!zOnData && !z6) {
                        return -1L;
                    }
                    synchronized (this) {
                        this.currentPushRequests.remove(Integer.valueOf(i7));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            }
        }, 0L);
    }

    public final void pushHeadersLater$okhttp(final int i7, final List<Header> list, final boolean z6) {
        AbstractC2326h.m5099e("requestHeaders", list);
        TaskQueue taskQueue = this.pushQueue;
        final String str = this.connectionName + '[' + i7 + "] onHeaders";
        final boolean z7 = true;
        taskQueue.schedule(new Task(str, z7) { // from class: okhttp3.internal.http2.Http2Connection$pushHeadersLater$$inlined$execute$default$1
            @Override // okhttp3.internal.concurrent.Task
            public long runOnce() {
                boolean zOnHeaders = this.pushObserver.onHeaders(i7, list, z6);
                if (zOnHeaders) {
                    try {
                        this.getWriter().rstStream(i7, ErrorCode.CANCEL);
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
                if (!zOnHeaders && !z6) {
                    return -1L;
                }
                synchronized (this) {
                    this.currentPushRequests.remove(Integer.valueOf(i7));
                }
                return -1L;
            }
        }, 0L);
    }

    public final void pushRequestLater$okhttp(final int i7, final List<Header> list) throws Throwable {
        Throwable th;
        AbstractC2326h.m5099e("requestHeaders", list);
        synchronized (this) {
            try {
                if (this.currentPushRequests.contains(Integer.valueOf(i7))) {
                    try {
                        writeSynResetLater$okhttp(i7, ErrorCode.PROTOCOL_ERROR);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.currentPushRequests.add(Integer.valueOf(i7));
                TaskQueue taskQueue = this.pushQueue;
                final String str = this.connectionName + '[' + i7 + "] onRequest";
                final boolean z6 = true;
                taskQueue.schedule(new Task(str, z6) { // from class: okhttp3.internal.http2.Http2Connection$pushRequestLater$$inlined$execute$default$1
                    @Override // okhttp3.internal.concurrent.Task
                    public long runOnce() {
                        if (!this.pushObserver.onRequest(i7, list)) {
                            return -1L;
                        }
                        try {
                            this.getWriter().rstStream(i7, ErrorCode.CANCEL);
                            synchronized (this) {
                                this.currentPushRequests.remove(Integer.valueOf(i7));
                            }
                            return -1L;
                        } catch (IOException unused) {
                            return -1L;
                        }
                    }
                }, 0L);
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final void pushResetLater$okhttp(final int i7, final ErrorCode errorCode) {
        AbstractC2326h.m5099e("errorCode", errorCode);
        TaskQueue taskQueue = this.pushQueue;
        final String str = this.connectionName + '[' + i7 + "] onReset";
        final boolean z6 = true;
        taskQueue.schedule(new Task(str, z6) { // from class: okhttp3.internal.http2.Http2Connection$pushResetLater$$inlined$execute$default$1
            @Override // okhttp3.internal.concurrent.Task
            public long runOnce() {
                this.pushObserver.onReset(i7, errorCode);
                synchronized (this) {
                    this.currentPushRequests.remove(Integer.valueOf(i7));
                }
                return -1L;
            }
        }, 0L);
    }

    public final Http2Stream pushStream(int i7, List<Header> list, boolean z6) {
        AbstractC2326h.m5099e("requestHeaders", list);
        if (this.client) {
            throw new IllegalStateException("Client cannot push requests.");
        }
        return newStream(i7, list, z6);
    }

    public final boolean pushedStream$okhttp(int i7) {
        return i7 != 0 && (i7 & 1) == 0;
    }

    public final synchronized Http2Stream removeStream$okhttp(int i7) {
        Http2Stream http2StreamRemove;
        http2StreamRemove = this.streams.remove(Integer.valueOf(i7));
        notifyAll();
        return http2StreamRemove;
    }

    public final void sendDegradedPingLater$okhttp() {
        synchronized (this) {
            long j7 = this.degradedPongsReceived;
            long j8 = this.degradedPingsSent;
            if (j7 < j8) {
                return;
            }
            this.degradedPingsSent = j8 + 1;
            this.degradedPongDeadlineNs = System.nanoTime() + DEGRADED_PONG_TIMEOUT_NS;
            TaskQueue taskQueue = this.writerQueue;
            final String strM152l = AbstractC0068h.m152l(new StringBuilder(), this.connectionName, " ping");
            final boolean z6 = true;
            taskQueue.schedule(new Task(strM152l, z6) { // from class: okhttp3.internal.http2.Http2Connection$sendDegradedPingLater$$inlined$execute$default$1
                @Override // okhttp3.internal.concurrent.Task
                public long runOnce() throws IOException {
                    this.writePing(false, 2, 0);
                    return -1L;
                }
            }, 0L);
        }
    }

    public final void setLastGoodStreamId$okhttp(int i7) {
        this.lastGoodStreamId = i7;
    }

    public final void setNextStreamId$okhttp(int i7) {
        this.nextStreamId = i7;
    }

    public final void setPeerSettings(Settings settings) {
        AbstractC2326h.m5099e("<set-?>", settings);
        this.peerSettings = settings;
    }

    public final void setSettings(Settings settings) {
        AbstractC2326h.m5099e("settings", settings);
        synchronized (this.writer) {
            synchronized (this) {
                if (this.isShutdown) {
                    throw new ConnectionShutdownException();
                }
                this.okHttpSettings.merge(settings);
            }
            this.writer.settings(settings);
        }
    }

    public final void shutdown(ErrorCode errorCode) {
        AbstractC2326h.m5099e("statusCode", errorCode);
        synchronized (this.writer) {
            synchronized (this) {
                if (this.isShutdown) {
                    return;
                }
                this.isShutdown = true;
                this.writer.goAway(this.lastGoodStreamId, errorCode, Util.EMPTY_BYTE_ARRAY);
            }
        }
    }

    public final void start() {
        start$default(this, false, null, 3, null);
    }

    public final synchronized void updateConnectionFlowControl$okhttp(long j7) {
        long j8 = this.readBytesTotal + j7;
        this.readBytesTotal = j8;
        long j9 = j8 - this.readBytesAcknowledged;
        if (j9 >= this.okHttpSettings.getInitialWindowSize() / 2) {
            writeWindowUpdateLater$okhttp(0, j9);
            this.readBytesAcknowledged += j9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.writer.maxDataLength());
        r6 = r2;
        r8.writeBytesTotal += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void writeData(int r9, boolean r10, p140r6.C1820k r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            okhttp3.internal.http2.Http2Writer r12 = r8.writer
            r12.data(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L6a
            monitor-enter(r8)
        L12:
            long r4 = r8.writeBytesTotal     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            long r6 = r8.writeBytesMaximum     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L34
            java.util.Map<java.lang.Integer, okhttp3.internal.http2.Http2Stream> r2 = r8.streams     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            if (r2 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            goto L12
        L2a:
            r9 = move-exception
            goto L68
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5b
        L34:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2a
            okhttp3.internal.http2.Http2Writer r4 = r8.writer     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.maxDataLength()     // Catch: java.lang.Throwable -> L2a
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.writeBytesTotal     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.writeBytesTotal = r4     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            okhttp3.internal.http2.Http2Writer r4 = r8.writer
            if (r10 == 0) goto L56
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L56
            r5 = 1
            goto L57
        L56:
            r5 = r3
        L57:
            r4.data(r5, r9, r11, r2)
            goto Ld
        L5b:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L68:
            monitor-exit(r8)
            throw r9
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.writeData(int, boolean, r6.k, long):void");
    }

    public final void writeHeaders$okhttp(int i7, boolean z6, List<Header> list) {
        AbstractC2326h.m5099e("alternating", list);
        this.writer.headers(z6, i7, list);
    }

    public final void writePing(boolean z6, int i7, int i8) throws IOException {
        try {
            this.writer.ping(z6, i7, i8);
        } catch (IOException e7) {
            failConnection(e7);
        }
    }

    public final void writePingAndAwaitPong() throws IOException {
        writePing();
        awaitPong();
    }

    public final void writeSynReset$okhttp(int i7, ErrorCode errorCode) {
        AbstractC2326h.m5099e("statusCode", errorCode);
        this.writer.rstStream(i7, errorCode);
    }

    public final void writeSynResetLater$okhttp(final int i7, final ErrorCode errorCode) {
        AbstractC2326h.m5099e("errorCode", errorCode);
        TaskQueue taskQueue = this.writerQueue;
        final String str = this.connectionName + '[' + i7 + "] writeSynReset";
        final boolean z6 = true;
        taskQueue.schedule(new Task(str, z6) { // from class: okhttp3.internal.http2.Http2Connection$writeSynResetLater$$inlined$execute$default$1
            @Override // okhttp3.internal.concurrent.Task
            public long runOnce() throws IOException {
                try {
                    this.writeSynReset$okhttp(i7, errorCode);
                    return -1L;
                } catch (IOException e7) {
                    this.failConnection(e7);
                    return -1L;
                }
            }
        }, 0L);
    }

    public final void writeWindowUpdateLater$okhttp(final int i7, final long j7) {
        TaskQueue taskQueue = this.writerQueue;
        final String str = this.connectionName + '[' + i7 + "] windowUpdate";
        final boolean z6 = true;
        taskQueue.schedule(new Task(str, z6) { // from class: okhttp3.internal.http2.Http2Connection$writeWindowUpdateLater$$inlined$execute$default$1
            @Override // okhttp3.internal.concurrent.Task
            public long runOnce() throws IOException {
                try {
                    this.getWriter().windowUpdate(i7, j7);
                    return -1L;
                } catch (IOException e7) {
                    this.failConnection(e7);
                    return -1L;
                }
            }
        }, 0L);
    }

    private final Http2Stream newStream(int i7, List<Header> list, boolean z6) throws Throwable {
        Throwable th;
        boolean z7 = !z6;
        synchronized (this.writer) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (this.nextStreamId > 1073741823) {
                                try {
                                    shutdown(ErrorCode.REFUSED_STREAM);
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            if (this.isShutdown) {
                                throw new ConnectionShutdownException();
                            }
                            int i8 = this.nextStreamId;
                            this.nextStreamId = i8 + 2;
                            Http2Stream http2Stream = new Http2Stream(i8, this, z7, false, null);
                            boolean z8 = !z6 || this.writeBytesTotal >= this.writeBytesMaximum || http2Stream.getWriteBytesTotal() >= http2Stream.getWriteBytesMaximum();
                            if (http2Stream.isOpen()) {
                                this.streams.put(Integer.valueOf(i8), http2Stream);
                            }
                            if (i7 == 0) {
                                this.writer.headers(z7, i8, list);
                            } else {
                                if (this.client) {
                                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                }
                                this.writer.pushPromise(i7, i8, list);
                            }
                            if (z8) {
                                this.writer.flush();
                            }
                            return http2Stream;
                        } catch (Throwable th4) {
                            th = th4;
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        }
    }

    public final void start(boolean z6) {
        start$default(this, z6, null, 2, null);
    }

    public final void start(boolean z6, TaskRunner taskRunner) {
        AbstractC2326h.m5099e("taskRunner", taskRunner);
        if (z6) {
            this.writer.connectionPreface();
            this.writer.settings(this.okHttpSettings);
            if (this.okHttpSettings.getInitialWindowSize() != 65535) {
                this.writer.windowUpdate(0, r5 - Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            }
        }
        taskRunner.newQueue().schedule(new TaskQueue.C15551(this.connectionName, true, this.readerRunnable), 0L);
    }

    public final void writePing() throws IOException {
        synchronized (this) {
            this.awaitPingsSent++;
        }
        writePing(false, 3, 1330343787);
    }
}
