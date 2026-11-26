package okhttp3;

import androidx.activity.AbstractC0068h;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.http1.HeadersReader;
import p091l3.C1372i;
import p140r6.AbstractC1804b;
import p140r6.C1815g0;
import p140r6.C1817h0;
import p140r6.C1820k;
import p140r6.C1823n;
import p140r6.C1831v;
import p140r6.InterfaceC1811e0;
import p140r6.InterfaceC1822m;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class MultipartReader implements Closeable {
    public static final Companion Companion = new Companion(null);
    private static final C1831v afterBoundaryOptions;
    private final String boundary;
    private boolean closed;
    private final C1823n crlfDashDashBoundary;
    private PartSource currentPart;
    private final C1823n dashDashBoundary;
    private boolean noMoreParts;
    private int partCount;
    private final InterfaceC1822m source;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        public final C1831v getAfterBoundaryOptions() {
            return MultipartReader.afterBoundaryOptions;
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Part implements Closeable {
        private final InterfaceC1822m body;
        private final Headers headers;

        public Part(Headers headers, InterfaceC1822m interfaceC1822m) {
            AbstractC2326h.m5099e("headers", headers);
            AbstractC2326h.m5099e("body", interfaceC1822m);
            this.headers = headers;
            this.body = interfaceC1822m;
        }

        public final InterfaceC1822m body() {
            return this.body;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.body.close();
        }

        public final Headers headers() {
            return this.headers;
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class PartSource implements InterfaceC1811e0 {
        private final C1817h0 timeout = new C1817h0();

        public PartSource() {
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (AbstractC2326h.m5095a(MultipartReader.this.currentPart, this)) {
                MultipartReader.this.currentPart = null;
            }
        }

        @Override // p140r6.InterfaceC1811e0
        public long read(C1820k c1820k, long j7) {
            long j8;
            AbstractC2326h.m5099e("sink", c1820k);
            if (j7 < 0) {
                throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount < 0: ", j7).toString());
            }
            if (!AbstractC2326h.m5095a(MultipartReader.this.currentPart, this)) {
                throw new IllegalStateException("closed");
            }
            C1817h0 c1817h0Timeout = MultipartReader.this.source.timeout();
            C1817h0 c1817h0 = this.timeout;
            MultipartReader multipartReader = MultipartReader.this;
            long jTimeoutNanos = c1817h0Timeout.timeoutNanos();
            C1815g0 c1815g0 = C1817h0.Companion;
            long jTimeoutNanos2 = c1817h0.timeoutNanos();
            long jTimeoutNanos3 = c1817h0Timeout.timeoutNanos();
            c1815g0.getClass();
            if (jTimeoutNanos2 == 0 || (jTimeoutNanos3 != 0 && jTimeoutNanos2 >= jTimeoutNanos3)) {
                jTimeoutNanos2 = jTimeoutNanos3;
            }
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            c1817h0Timeout.timeout(jTimeoutNanos2, timeUnit);
            if (!c1817h0Timeout.hasDeadline()) {
                if (c1817h0.hasDeadline()) {
                    c1817h0Timeout.deadlineNanoTime(c1817h0.deadlineNanoTime());
                }
                try {
                    long jCurrentPartBytesRemaining = multipartReader.currentPartBytesRemaining(j7);
                    long j9 = jCurrentPartBytesRemaining == 0 ? -1L : multipartReader.source.read(c1820k, jCurrentPartBytesRemaining);
                    c1817h0Timeout.timeout(jTimeoutNanos, timeUnit);
                    if (c1817h0.hasDeadline()) {
                        c1817h0Timeout.clearDeadline();
                    }
                    return j9;
                } catch (Throwable th) {
                    c1817h0Timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                    if (c1817h0.hasDeadline()) {
                        c1817h0Timeout.clearDeadline();
                    }
                    throw th;
                }
            }
            long jDeadlineNanoTime = c1817h0Timeout.deadlineNanoTime();
            if (c1817h0.hasDeadline()) {
                j8 = jDeadlineNanoTime;
                c1817h0Timeout.deadlineNanoTime(Math.min(c1817h0Timeout.deadlineNanoTime(), c1817h0.deadlineNanoTime()));
            } else {
                j8 = jDeadlineNanoTime;
            }
            try {
                long jCurrentPartBytesRemaining2 = multipartReader.currentPartBytesRemaining(j7);
                long j10 = jCurrentPartBytesRemaining2 == 0 ? -1L : multipartReader.source.read(c1820k, jCurrentPartBytesRemaining2);
                c1817h0Timeout.timeout(jTimeoutNanos, timeUnit);
                if (c1817h0.hasDeadline()) {
                    c1817h0Timeout.deadlineNanoTime(j8);
                }
                return j10;
            } catch (Throwable th2) {
                long j11 = j8;
                c1817h0Timeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                if (c1817h0.hasDeadline()) {
                    c1817h0Timeout.deadlineNanoTime(j11);
                }
                throw th2;
            }
        }

        @Override // p140r6.InterfaceC1811e0
        public C1817h0 timeout() {
            return this.timeout;
        }
    }

    static {
        C1823n c1823n = C1823n.f7724f;
        afterBoundaryOptions = AbstractC1804b.m4115g(C1372i.m3379e("\r\n"), C1372i.m3379e("--"), C1372i.m3379e(" "), C1372i.m3379e("\t"));
    }

    public MultipartReader(InterfaceC1822m interfaceC1822m, String str) {
        AbstractC2326h.m5099e("source", interfaceC1822m);
        AbstractC2326h.m5099e("boundary", str);
        this.source = interfaceC1822m;
        this.boundary = str;
        C1820k c1820k = new C1820k();
        c1820k.m4151S("--");
        c1820k.m4151S(str);
        this.dashDashBoundary = c1820k.mo4160h(c1820k.f7723d);
        C1820k c1820k2 = new C1820k();
        c1820k2.m4151S("\r\n--");
        c1820k2.m4151S(str);
        this.crlfDashDashBoundary = c1820k2.mo4160h(c1820k2.f7723d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long currentPartBytesRemaining(long r25) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.MultipartReader.currentPartBytesRemaining(long):long");
    }

    public final String boundary() {
        return this.boundary;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.currentPart = null;
        this.source.close();
    }

    public final Part nextPart() throws ProtocolException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (this.noMoreParts) {
            return null;
        }
        if (this.partCount == 0 && this.source.mo4176x(0L, this.dashDashBoundary)) {
            this.source.skip(this.dashDashBoundary.mo4120c());
        } else {
            while (true) {
                long jCurrentPartBytesRemaining = currentPartBytesRemaining(8192L);
                if (jCurrentPartBytesRemaining == 0) {
                    break;
                }
                this.source.skip(jCurrentPartBytesRemaining);
            }
            this.source.skip(this.crlfDashDashBoundary.mo4120c());
        }
        boolean z6 = false;
        while (true) {
            int iMo4134B = this.source.mo4134B(afterBoundaryOptions);
            if (iMo4134B == -1) {
                throw new ProtocolException("unexpected characters after boundary");
            }
            if (iMo4134B == 0) {
                this.partCount++;
                Headers headers = new HeadersReader(this.source).readHeaders();
                PartSource partSource = new PartSource();
                this.currentPart = partSource;
                return new Part(headers, AbstractC1804b.m4111c(partSource));
            }
            if (iMo4134B == 1) {
                if (z6) {
                    throw new ProtocolException("unexpected characters after boundary");
                }
                if (this.partCount == 0) {
                    throw new ProtocolException("expected at least 1 part");
                }
                this.noMoreParts = true;
                return null;
            }
            if (iMo4134B == 2 || iMo4134B == 3) {
                z6 = true;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MultipartReader(ResponseBody responseBody) throws ProtocolException {
        String strParameter;
        AbstractC2326h.m5099e("response", responseBody);
        InterfaceC1822m interfaceC1822mSource = responseBody.source();
        MediaType mediaTypeContentType = responseBody.contentType();
        if (mediaTypeContentType != null && (strParameter = mediaTypeContentType.parameter("boundary")) != null) {
            this(interfaceC1822mSource, strParameter);
            return;
        }
        throw new ProtocolException("expected the Content-Type to have a boundary parameter");
    }
}
