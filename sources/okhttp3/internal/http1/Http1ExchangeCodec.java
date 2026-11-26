package okhttp3.internal.http1;

import androidx.activity.AbstractC0068h;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import p063h6.AbstractC0970d;
import p063h6.AbstractC0978l;
import p140r6.C1817h0;
import p140r6.C1820k;
import p140r6.C1827r;
import p140r6.InterfaceC1807c0;
import p140r6.InterfaceC1811e0;
import p140r6.InterfaceC1821l;
import p140r6.InterfaceC1822m;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Http1ExchangeCodec implements ExchangeCodec {
    public static final Companion Companion = new Companion(null);
    private static final long NO_CHUNK_YET = -1;
    private static final int STATE_CLOSED = 6;
    private static final int STATE_IDLE = 0;
    private static final int STATE_OPEN_REQUEST_BODY = 1;
    private static final int STATE_OPEN_RESPONSE_BODY = 4;
    private static final int STATE_READING_RESPONSE_BODY = 5;
    private static final int STATE_READ_RESPONSE_HEADERS = 3;
    private static final int STATE_WRITING_REQUEST_BODY = 2;
    private final OkHttpClient client;
    private final RealConnection connection;
    private final HeadersReader headersReader;
    private final InterfaceC1821l sink;
    private final InterfaceC1822m source;
    private int state;
    private Headers trailers;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public abstract class AbstractSource implements InterfaceC1811e0 {
        private boolean closed;
        private final C1827r timeout;

        public AbstractSource() {
            this.timeout = new C1827r(Http1ExchangeCodec.this.source.timeout());
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public abstract /* synthetic */ void close();

        public final boolean getClosed() {
            return this.closed;
        }

        public final C1827r getTimeout() {
            return this.timeout;
        }

        @Override // p140r6.InterfaceC1811e0
        public long read(C1820k c1820k, long j7) throws IOException {
            AbstractC2326h.m5099e("sink", c1820k);
            try {
                return Http1ExchangeCodec.this.source.read(c1820k, j7);
            } catch (IOException e7) {
                Http1ExchangeCodec.this.getConnection().noNewExchanges$okhttp();
                responseBodyComplete();
                throw e7;
            }
        }

        public final void responseBodyComplete() {
            if (Http1ExchangeCodec.this.state == 6) {
                return;
            }
            if (Http1ExchangeCodec.this.state == 5) {
                Http1ExchangeCodec.this.detachTimeout(this.timeout);
                Http1ExchangeCodec.this.state = 6;
            } else {
                throw new IllegalStateException("state: " + Http1ExchangeCodec.this.state);
            }
        }

        public final void setClosed(boolean z6) {
            this.closed = z6;
        }

        @Override // p140r6.InterfaceC1811e0
        public C1817h0 timeout() {
            return this.timeout;
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class ChunkedSink implements InterfaceC1807c0 {
        private boolean closed;
        private final C1827r timeout;

        public ChunkedSink() {
            this.timeout = new C1827r(Http1ExchangeCodec.this.sink.timeout());
        }

        @Override // p140r6.InterfaceC1807c0, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Http1ExchangeCodec.this.sink.mo4133A("0\r\n\r\n");
            Http1ExchangeCodec.this.detachTimeout(this.timeout);
            Http1ExchangeCodec.this.state = 3;
        }

        @Override // p140r6.InterfaceC1807c0, java.io.Flushable
        public synchronized void flush() {
            if (this.closed) {
                return;
            }
            Http1ExchangeCodec.this.sink.flush();
        }

        @Override // p140r6.InterfaceC1807c0
        public C1817h0 timeout() {
            return this.timeout;
        }

        @Override // p140r6.InterfaceC1807c0
        public void write(C1820k c1820k, long j7) {
            AbstractC2326h.m5099e("source", c1820k);
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            if (j7 == 0) {
                return;
            }
            Http1ExchangeCodec.this.sink.mo4158f(j7);
            Http1ExchangeCodec.this.sink.mo4133A("\r\n");
            Http1ExchangeCodec.this.sink.write(c1820k, j7);
            Http1ExchangeCodec.this.sink.mo4133A("\r\n");
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class ChunkedSource extends AbstractSource {
        private long bytesRemainingInChunk;
        private boolean hasMoreChunks;
        final /* synthetic */ Http1ExchangeCodec this$0;
        private final HttpUrl url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChunkedSource(Http1ExchangeCodec http1ExchangeCodec, HttpUrl httpUrl) {
            super();
            AbstractC2326h.m5099e("url", httpUrl);
            this.this$0 = http1ExchangeCodec;
            this.url = httpUrl;
            this.bytesRemainingInChunk = Http1ExchangeCodec.NO_CHUNK_YET;
            this.hasMoreChunks = true;
        }

        private final void readChunkSize() throws ProtocolException {
            if (this.bytesRemainingInChunk != Http1ExchangeCodec.NO_CHUNK_YET) {
                this.this$0.source.mo4166n();
            }
            try {
                this.bytesRemainingInChunk = this.this$0.source.mo4137E();
                String string = AbstractC0970d.m2715N0(this.this$0.source.mo4166n()).toString();
                if (this.bytesRemainingInChunk < 0 || (string.length() > 0 && !AbstractC0978l.m2731t0(string, ";", false))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + string + '\"');
                }
                if (this.bytesRemainingInChunk == 0) {
                    this.hasMoreChunks = false;
                    Http1ExchangeCodec http1ExchangeCodec = this.this$0;
                    http1ExchangeCodec.trailers = http1ExchangeCodec.headersReader.readHeaders();
                    OkHttpClient okHttpClient = this.this$0.client;
                    AbstractC2326h.m5096b(okHttpClient);
                    CookieJar cookieJar = okHttpClient.cookieJar();
                    HttpUrl httpUrl = this.url;
                    Headers headers = this.this$0.trailers;
                    AbstractC2326h.m5096b(headers);
                    HttpHeaders.receiveHeaders(cookieJar, httpUrl, headers);
                    responseBodyComplete();
                }
            } catch (NumberFormatException e7) {
                throw new ProtocolException(e7.getMessage());
            }
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.hasMoreChunks && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                this.this$0.getConnection().noNewExchanges$okhttp();
                responseBodyComplete();
            }
            setClosed(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, p140r6.InterfaceC1811e0
        public long read(C1820k c1820k, long j7) throws IOException {
            AbstractC2326h.m5099e("sink", c1820k);
            if (j7 < 0) {
                throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount < 0: ", j7).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            if (!this.hasMoreChunks) {
                return Http1ExchangeCodec.NO_CHUNK_YET;
            }
            long j8 = this.bytesRemainingInChunk;
            if (j8 == 0 || j8 == Http1ExchangeCodec.NO_CHUNK_YET) {
                readChunkSize();
                if (!this.hasMoreChunks) {
                    return Http1ExchangeCodec.NO_CHUNK_YET;
                }
            }
            long j9 = super.read(c1820k, Math.min(j7, this.bytesRemainingInChunk));
            if (j9 != Http1ExchangeCodec.NO_CHUNK_YET) {
                this.bytesRemainingInChunk -= j9;
                return j9;
            }
            this.this$0.getConnection().noNewExchanges$okhttp();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            responseBodyComplete();
            throw protocolException;
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class FixedLengthSource extends AbstractSource {
        private long bytesRemaining;

        public FixedLengthSource(long j7) {
            super();
            this.bytesRemaining = j7;
            if (j7 == 0) {
                responseBodyComplete();
            }
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.bytesRemaining != 0 && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                Http1ExchangeCodec.this.getConnection().noNewExchanges$okhttp();
                responseBodyComplete();
            }
            setClosed(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, p140r6.InterfaceC1811e0
        public long read(C1820k c1820k, long j7) throws IOException {
            AbstractC2326h.m5099e("sink", c1820k);
            if (j7 < 0) {
                throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount < 0: ", j7).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            long j8 = this.bytesRemaining;
            if (j8 == 0) {
                return Http1ExchangeCodec.NO_CHUNK_YET;
            }
            long j9 = super.read(c1820k, Math.min(j8, j7));
            if (j9 == Http1ExchangeCodec.NO_CHUNK_YET) {
                Http1ExchangeCodec.this.getConnection().noNewExchanges$okhttp();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                responseBodyComplete();
                throw protocolException;
            }
            long j10 = this.bytesRemaining - j9;
            this.bytesRemaining = j10;
            if (j10 == 0) {
                responseBodyComplete();
            }
            return j9;
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class KnownLengthSink implements InterfaceC1807c0 {
        private boolean closed;
        private final C1827r timeout;

        public KnownLengthSink() {
            this.timeout = new C1827r(Http1ExchangeCodec.this.sink.timeout());
        }

        @Override // p140r6.InterfaceC1807c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Http1ExchangeCodec.this.detachTimeout(this.timeout);
            Http1ExchangeCodec.this.state = 3;
        }

        @Override // p140r6.InterfaceC1807c0, java.io.Flushable
        public void flush() {
            if (this.closed) {
                return;
            }
            Http1ExchangeCodec.this.sink.flush();
        }

        @Override // p140r6.InterfaceC1807c0
        public C1817h0 timeout() {
            return this.timeout;
        }

        @Override // p140r6.InterfaceC1807c0
        public void write(C1820k c1820k, long j7) {
            AbstractC2326h.m5099e("source", c1820k);
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            Util.checkOffsetAndCount(c1820k.f7723d, 0L, j7);
            Http1ExchangeCodec.this.sink.write(c1820k, j7);
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class UnknownLengthSource extends AbstractSource {
        private boolean inputExhausted;

        public UnknownLengthSource() {
            super();
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (!this.inputExhausted) {
                responseBodyComplete();
            }
            setClosed(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, p140r6.InterfaceC1811e0
        public long read(C1820k c1820k, long j7) throws IOException {
            AbstractC2326h.m5099e("sink", c1820k);
            if (j7 < 0) {
                throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount < 0: ", j7).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            if (this.inputExhausted) {
                return Http1ExchangeCodec.NO_CHUNK_YET;
            }
            long j8 = super.read(c1820k, j7);
            if (j8 != Http1ExchangeCodec.NO_CHUNK_YET) {
                return j8;
            }
            this.inputExhausted = true;
            responseBodyComplete();
            return Http1ExchangeCodec.NO_CHUNK_YET;
        }
    }

    public Http1ExchangeCodec(OkHttpClient okHttpClient, RealConnection realConnection, InterfaceC1822m interfaceC1822m, InterfaceC1821l interfaceC1821l) {
        AbstractC2326h.m5099e("connection", realConnection);
        AbstractC2326h.m5099e("source", interfaceC1822m);
        AbstractC2326h.m5099e("sink", interfaceC1821l);
        this.client = okHttpClient;
        this.connection = realConnection;
        this.source = interfaceC1822m;
        this.sink = interfaceC1821l;
        this.headersReader = new HeadersReader(interfaceC1822m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void detachTimeout(C1827r c1827r) {
        C1817h0 c1817h0 = c1827r.f7731a;
        C1817h0 c1817h02 = C1817h0.NONE;
        AbstractC2326h.m5099e("delegate", c1817h02);
        c1827r.f7731a = c1817h02;
        c1817h0.clearDeadline();
        c1817h0.clearTimeout();
    }

    private final boolean isChunked(Response response) {
        return "chunked".equalsIgnoreCase(Response.header$default(response, "Transfer-Encoding", null, 2, null));
    }

    private final InterfaceC1807c0 newChunkedSink() {
        if (this.state == 1) {
            this.state = 2;
            return new ChunkedSink();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final InterfaceC1811e0 newChunkedSource(HttpUrl httpUrl) {
        if (this.state == 4) {
            this.state = 5;
            return new ChunkedSource(this, httpUrl);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final InterfaceC1811e0 newFixedLengthSource(long j7) {
        if (this.state == 4) {
            this.state = 5;
            return new FixedLengthSource(j7);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final InterfaceC1807c0 newKnownLengthSink() {
        if (this.state == 1) {
            this.state = 2;
            return new KnownLengthSink();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final InterfaceC1811e0 newUnknownLengthSource() {
        if (this.state == 4) {
            this.state = 5;
            getConnection().noNewExchanges$okhttp();
            return new UnknownLengthSource();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void cancel() {
        getConnection().cancel();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public InterfaceC1807c0 createRequestBody(Request request, long j7) throws ProtocolException {
        AbstractC2326h.m5099e("request", request);
        if (request.body() != null && request.body().isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (isChunked(request)) {
            return newChunkedSink();
        }
        if (j7 != NO_CHUNK_YET) {
            return newKnownLengthSink();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void finishRequest() {
        this.sink.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void flushRequest() {
        this.sink.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public RealConnection getConnection() {
        return this.connection;
    }

    public final boolean isClosed() {
        return this.state == 6;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public InterfaceC1811e0 openResponseBodySource(Response response) {
        AbstractC2326h.m5099e("response", response);
        if (!HttpHeaders.promisesBody(response)) {
            return newFixedLengthSource(0L);
        }
        if (isChunked(response)) {
            return newChunkedSource(response.request().url());
        }
        long jHeadersContentLength = Util.headersContentLength(response);
        return jHeadersContentLength != NO_CHUNK_YET ? newFixedLengthSource(jHeadersContentLength) : newUnknownLengthSource();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Response.Builder readResponseHeaders(boolean z6) {
        int i7 = this.state;
        if (i7 != 1 && i7 != 2 && i7 != 3) {
            throw new IllegalStateException(("state: " + this.state).toString());
        }
        try {
            StatusLine statusLine = StatusLine.Companion.parse(this.headersReader.readLine());
            Response.Builder builderHeaders = new Response.Builder().protocol(statusLine.protocol).code(statusLine.code).message(statusLine.message).headers(this.headersReader.readHeaders());
            if (z6 && statusLine.code == 100) {
                return null;
            }
            int i8 = statusLine.code;
            if (i8 == 100) {
                this.state = 3;
                return builderHeaders;
            }
            if (102 > i8 || i8 >= 200) {
                this.state = 4;
                return builderHeaders;
            }
            this.state = 3;
            return builderHeaders;
        } catch (EOFException e7) {
            throw new IOException("unexpected end of stream on " + getConnection().route().address().url().redact(), e7);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public long reportedContentLength(Response response) {
        AbstractC2326h.m5099e("response", response);
        if (HttpHeaders.promisesBody(response)) {
            return isChunked(response) ? NO_CHUNK_YET : Util.headersContentLength(response);
        }
        return 0L;
    }

    public final void skipConnectBody(Response response) {
        AbstractC2326h.m5099e("response", response);
        long jHeadersContentLength = Util.headersContentLength(response);
        if (jHeadersContentLength == NO_CHUNK_YET) {
            return;
        }
        InterfaceC1811e0 interfaceC1811e0NewFixedLengthSource = newFixedLengthSource(jHeadersContentLength);
        Util.skipAll(interfaceC1811e0NewFixedLengthSource, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        interfaceC1811e0NewFixedLengthSource.close();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Headers trailers() {
        if (this.state != 6) {
            throw new IllegalStateException("too early; can't read the trailers yet");
        }
        Headers headers = this.trailers;
        return headers == null ? Util.EMPTY_HEADERS : headers;
    }

    public final void writeRequest(Headers headers, String str) {
        AbstractC2326h.m5099e("headers", headers);
        AbstractC2326h.m5099e("requestLine", str);
        if (this.state != 0) {
            throw new IllegalStateException(("state: " + this.state).toString());
        }
        this.sink.mo4133A(str).mo4133A("\r\n");
        int size = headers.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.sink.mo4133A(headers.name(i7)).mo4133A(": ").mo4133A(headers.value(i7)).mo4133A("\r\n");
        }
        this.sink.mo4133A("\r\n");
        this.state = 1;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void writeRequestHeaders(Request request) {
        AbstractC2326h.m5099e("request", request);
        RequestLine requestLine = RequestLine.INSTANCE;
        Proxy.Type type = getConnection().route().proxy().type();
        AbstractC2326h.m5098d("connection.route().proxy.type()", type);
        writeRequest(request.headers(), requestLine.get(request, type));
    }

    private final boolean isChunked(Request request) {
        return "chunked".equalsIgnoreCase(request.header("Transfer-Encoding"));
    }
}
