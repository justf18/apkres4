package okhttp3.internal.cache2;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import okhttp3.internal.Util;
import p091l3.C1372i;
import p140r6.C1817h0;
import p140r6.C1820k;
import p140r6.C1823n;
import p140r6.InterfaceC1811e0;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Relay {
    public static final Companion Companion = new Companion(null);
    private static final long FILE_HEADER_SIZE = 32;
    public static final C1823n PREFIX_CLEAN;
    public static final C1823n PREFIX_DIRTY;
    private static final int SOURCE_FILE = 2;
    private static final int SOURCE_UPSTREAM = 1;
    private final C1820k buffer;
    private final long bufferMaxSize;
    private boolean complete;
    private RandomAccessFile file;
    private final C1823n metadata;
    private int sourceCount;
    private InterfaceC1811e0 upstream;
    private final C1820k upstreamBuffer;
    private long upstreamPos;
    private Thread upstreamReader;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        public final Relay edit(File file, InterfaceC1811e0 interfaceC1811e0, C1823n c1823n, long j7) throws IOException {
            AbstractC2326h.m5099e("file", file);
            AbstractC2326h.m5099e("upstream", interfaceC1811e0);
            AbstractC2326h.m5099e("metadata", c1823n);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            Relay relay = new Relay(randomAccessFile, interfaceC1811e0, 0L, c1823n, j7, null);
            randomAccessFile.setLength(0L);
            relay.writeHeader(Relay.PREFIX_DIRTY, -1L, -1L);
            return relay;
        }

        public final Relay read(File file) throws IOException {
            AbstractC2326h.m5099e("file", file);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            FileChannel channel = randomAccessFile.getChannel();
            AbstractC2326h.m5098d("randomAccessFile.channel", channel);
            FileOperator fileOperator = new FileOperator(channel);
            C1820k c1820k = new C1820k();
            fileOperator.read(0L, c1820k, Relay.FILE_HEADER_SIZE);
            if (!AbstractC2326h.m5095a(c1820k.mo4160h(r11.mo4120c()), Relay.PREFIX_CLEAN)) {
                throw new IOException("unreadable cache file");
            }
            long j7 = c1820k.readLong();
            long j8 = c1820k.readLong();
            C1820k c1820k2 = new C1820k();
            fileOperator.read(Relay.FILE_HEADER_SIZE + j7, c1820k2, j8);
            return new Relay(randomAccessFile, null, j7, c1820k2.mo4160h(c1820k2.f7723d), 0L, null);
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class RelaySource implements InterfaceC1811e0 {
        private FileOperator fileOperator;
        private long sourcePos;
        private final C1817h0 timeout = new C1817h0();

        public RelaySource() {
            RandomAccessFile file = Relay.this.getFile();
            AbstractC2326h.m5096b(file);
            FileChannel channel = file.getChannel();
            AbstractC2326h.m5098d("file!!.channel", channel);
            this.fileOperator = new FileOperator(channel);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.fileOperator == null) {
                return;
            }
            RandomAccessFile randomAccessFile = null;
            this.fileOperator = null;
            Relay relay = Relay.this;
            synchronized (relay) {
                relay.setSourceCount(relay.getSourceCount() - 1);
                if (relay.getSourceCount() == 0) {
                    RandomAccessFile file = relay.getFile();
                    relay.setFile(null);
                    randomAccessFile = file;
                }
            }
            if (randomAccessFile != null) {
                Util.closeQuietly(randomAccessFile);
            }
        }

        @Override // p140r6.InterfaceC1811e0
        public long read(C1820k c1820k, long j7) throws IOException {
            char c7;
            AbstractC2326h.m5099e("sink", c1820k);
            if (this.fileOperator == null) {
                throw new IllegalStateException("Check failed.");
            }
            Relay relay = Relay.this;
            synchronized (relay) {
                while (true) {
                    try {
                        if (this.sourcePos != relay.getUpstreamPos()) {
                            long upstreamPos = relay.getUpstreamPos() - relay.getBuffer().f7723d;
                            if (this.sourcePos >= upstreamPos) {
                                long jMin = Math.min(j7, relay.getUpstreamPos() - this.sourcePos);
                                relay.getBuffer().m4157e(this.sourcePos - upstreamPos, c1820k, jMin);
                                this.sourcePos += jMin;
                                return jMin;
                            }
                            c7 = 2;
                        } else if (!relay.getComplete()) {
                            if (relay.getUpstreamReader() == null) {
                                relay.setUpstreamReader(Thread.currentThread());
                                c7 = 1;
                                break;
                            }
                            this.timeout.waitUntilNotified(relay);
                        } else {
                            return -1L;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (c7 == 2) {
                    long jMin2 = Math.min(j7, Relay.this.getUpstreamPos() - this.sourcePos);
                    FileOperator fileOperator = this.fileOperator;
                    AbstractC2326h.m5096b(fileOperator);
                    fileOperator.read(this.sourcePos + Relay.FILE_HEADER_SIZE, c1820k, jMin2);
                    this.sourcePos += jMin2;
                    return jMin2;
                }
                try {
                    InterfaceC1811e0 upstream = Relay.this.getUpstream();
                    AbstractC2326h.m5096b(upstream);
                    long j8 = upstream.read(Relay.this.getUpstreamBuffer(), Relay.this.getBufferMaxSize());
                    if (j8 == -1) {
                        Relay relay2 = Relay.this;
                        relay2.commit(relay2.getUpstreamPos());
                        Relay relay3 = Relay.this;
                        synchronized (relay3) {
                            relay3.setUpstreamReader(null);
                            relay3.notifyAll();
                        }
                        return -1L;
                    }
                    long jMin3 = Math.min(j8, j7);
                    Relay.this.getUpstreamBuffer().m4157e(0L, c1820k, jMin3);
                    this.sourcePos += jMin3;
                    FileOperator fileOperator2 = this.fileOperator;
                    AbstractC2326h.m5096b(fileOperator2);
                    fileOperator2.write(Relay.this.getUpstreamPos() + Relay.FILE_HEADER_SIZE, Relay.this.getUpstreamBuffer().clone(), j8);
                    Relay relay4 = Relay.this;
                    synchronized (relay4) {
                        try {
                            relay4.getBuffer().write(relay4.getUpstreamBuffer(), j8);
                            if (relay4.getBuffer().f7723d > relay4.getBufferMaxSize()) {
                                relay4.getBuffer().skip(relay4.getBuffer().f7723d - relay4.getBufferMaxSize());
                            }
                            relay4.setUpstreamPos(relay4.getUpstreamPos() + j8);
                        } finally {
                        }
                    }
                    Relay relay5 = Relay.this;
                    synchronized (relay5) {
                        relay5.setUpstreamReader(null);
                        relay5.notifyAll();
                    }
                    return jMin3;
                } catch (Throwable th2) {
                    Relay relay6 = Relay.this;
                    synchronized (relay6) {
                        relay6.setUpstreamReader(null);
                        relay6.notifyAll();
                        throw th2;
                    }
                }
            }
        }

        @Override // p140r6.InterfaceC1811e0
        public C1817h0 timeout() {
            return this.timeout;
        }
    }

    static {
        C1823n c1823n = C1823n.f7724f;
        PREFIX_CLEAN = C1372i.m3379e("OkHttp cache v1\n");
        PREFIX_DIRTY = C1372i.m3379e("OkHttp DIRTY :(\n");
    }

    public /* synthetic */ Relay(RandomAccessFile randomAccessFile, InterfaceC1811e0 interfaceC1811e0, long j7, C1823n c1823n, long j8, AbstractC2323e abstractC2323e) {
        this(randomAccessFile, interfaceC1811e0, j7, c1823n, j8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeHeader(C1823n c1823n, long j7, long j8) throws IOException {
        C1820k c1820k = new C1820k();
        c1820k.m4142J(c1823n);
        c1820k.m4147O(j7);
        c1820k.m4147O(j8);
        if (c1820k.f7723d != FILE_HEADER_SIZE) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        RandomAccessFile randomAccessFile = this.file;
        AbstractC2326h.m5096b(randomAccessFile);
        FileChannel channel = randomAccessFile.getChannel();
        AbstractC2326h.m5098d("file!!.channel", channel);
        new FileOperator(channel).write(0L, c1820k, FILE_HEADER_SIZE);
    }

    private final void writeMetadata(long j7) throws IOException {
        C1820k c1820k = new C1820k();
        c1820k.m4142J(this.metadata);
        RandomAccessFile randomAccessFile = this.file;
        AbstractC2326h.m5096b(randomAccessFile);
        FileChannel channel = randomAccessFile.getChannel();
        AbstractC2326h.m5098d("file!!.channel", channel);
        new FileOperator(channel).write(FILE_HEADER_SIZE + j7, c1820k, this.metadata.mo4120c());
    }

    public final void commit(long j7) throws IOException {
        writeMetadata(j7);
        RandomAccessFile randomAccessFile = this.file;
        AbstractC2326h.m5096b(randomAccessFile);
        randomAccessFile.getChannel().force(false);
        writeHeader(PREFIX_CLEAN, j7, this.metadata.mo4120c());
        RandomAccessFile randomAccessFile2 = this.file;
        AbstractC2326h.m5096b(randomAccessFile2);
        randomAccessFile2.getChannel().force(false);
        synchronized (this) {
            this.complete = true;
        }
        InterfaceC1811e0 interfaceC1811e0 = this.upstream;
        if (interfaceC1811e0 != null) {
            Util.closeQuietly(interfaceC1811e0);
        }
        this.upstream = null;
    }

    public final C1820k getBuffer() {
        return this.buffer;
    }

    public final long getBufferMaxSize() {
        return this.bufferMaxSize;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    public final RandomAccessFile getFile() {
        return this.file;
    }

    public final int getSourceCount() {
        return this.sourceCount;
    }

    public final InterfaceC1811e0 getUpstream() {
        return this.upstream;
    }

    public final C1820k getUpstreamBuffer() {
        return this.upstreamBuffer;
    }

    public final long getUpstreamPos() {
        return this.upstreamPos;
    }

    public final Thread getUpstreamReader() {
        return this.upstreamReader;
    }

    public final boolean isClosed() {
        return this.file == null;
    }

    public final C1823n metadata() {
        return this.metadata;
    }

    public final InterfaceC1811e0 newSource() {
        synchronized (this) {
            if (this.file == null) {
                return null;
            }
            this.sourceCount++;
            return new RelaySource();
        }
    }

    public final void setComplete(boolean z6) {
        this.complete = z6;
    }

    public final void setFile(RandomAccessFile randomAccessFile) {
        this.file = randomAccessFile;
    }

    public final void setSourceCount(int i7) {
        this.sourceCount = i7;
    }

    public final void setUpstream(InterfaceC1811e0 interfaceC1811e0) {
        this.upstream = interfaceC1811e0;
    }

    public final void setUpstreamPos(long j7) {
        this.upstreamPos = j7;
    }

    public final void setUpstreamReader(Thread thread) {
        this.upstreamReader = thread;
    }

    private Relay(RandomAccessFile randomAccessFile, InterfaceC1811e0 interfaceC1811e0, long j7, C1823n c1823n, long j8) {
        this.file = randomAccessFile;
        this.upstream = interfaceC1811e0;
        this.upstreamPos = j7;
        this.metadata = c1823n;
        this.bufferMaxSize = j8;
        this.upstreamBuffer = new C1820k();
        this.complete = interfaceC1811e0 == null;
        this.buffer = new C1820k();
    }
}
