package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealResponseBody;
import okhttp3.internal.p118ws.RealWebSocket;
import p140r6.AbstractC1804b;
import p140r6.AbstractC1825p;
import p140r6.AbstractC1826q;
import p140r6.C1820k;
import p140r6.InterfaceC1807c0;
import p140r6.InterfaceC1811e0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Exchange {
    private final RealCall call;
    private final ExchangeCodec codec;
    private final RealConnection connection;
    private final EventListener eventListener;
    private final ExchangeFinder finder;
    private boolean hasFailure;
    private boolean isDuplex;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class RequestBodySink extends AbstractC1825p {
        private long bytesReceived;
        private boolean closed;
        private boolean completed;
        private final long contentLength;
        final /* synthetic */ Exchange this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestBodySink(Exchange exchange, InterfaceC1807c0 interfaceC1807c0, long j7) {
            super(interfaceC1807c0);
            AbstractC2326h.m5099e("delegate", interfaceC1807c0);
            this.this$0 = exchange;
            this.contentLength = j7;
        }

        private final <E extends IOException> E complete(E e7) {
            if (this.completed) {
                return e7;
            }
            this.completed = true;
            return (E) this.this$0.bodyComplete(this.bytesReceived, false, true, e7);
        }

        @Override // p140r6.AbstractC1825p, p140r6.InterfaceC1807c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            long j7 = this.contentLength;
            if (j7 != -1 && this.bytesReceived != j7) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                complete(null);
            } catch (IOException e7) {
                throw complete(e7);
            }
        }

        @Override // p140r6.AbstractC1825p, p140r6.InterfaceC1807c0, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e7) {
                throw complete(e7);
            }
        }

        @Override // p140r6.AbstractC1825p, p140r6.InterfaceC1807c0
        public void write(C1820k c1820k, long j7) throws IOException {
            AbstractC2326h.m5099e("source", c1820k);
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            long j8 = this.contentLength;
            if (j8 == -1 || this.bytesReceived + j7 <= j8) {
                try {
                    super.write(c1820k, j7);
                    this.bytesReceived += j7;
                    return;
                } catch (IOException e7) {
                    throw complete(e7);
                }
            }
            throw new ProtocolException("expected " + this.contentLength + " bytes but received " + (this.bytesReceived + j7));
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class ResponseBodySource extends AbstractC1826q {
        private long bytesReceived;
        private boolean closed;
        private boolean completed;
        private final long contentLength;
        private boolean invokeStartEvent;
        final /* synthetic */ Exchange this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResponseBodySource(Exchange exchange, InterfaceC1811e0 interfaceC1811e0, long j7) {
            super(interfaceC1811e0);
            AbstractC2326h.m5099e("delegate", interfaceC1811e0);
            this.this$0 = exchange;
            this.contentLength = j7;
            this.invokeStartEvent = true;
            if (j7 == 0) {
                complete(null);
            }
        }

        @Override // p140r6.AbstractC1826q, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            try {
                super.close();
                complete(null);
            } catch (IOException e7) {
                throw complete(e7);
            }
        }

        public final <E extends IOException> E complete(E e7) {
            if (this.completed) {
                return e7;
            }
            this.completed = true;
            if (e7 == null && this.invokeStartEvent) {
                this.invokeStartEvent = false;
                this.this$0.getEventListener$okhttp().responseBodyStart(this.this$0.getCall$okhttp());
            }
            return (E) this.this$0.bodyComplete(this.bytesReceived, true, false, e7);
        }

        @Override // p140r6.AbstractC1826q, p140r6.InterfaceC1811e0
        public long read(C1820k c1820k, long j7) throws IOException {
            AbstractC2326h.m5099e("sink", c1820k);
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            try {
                long j8 = delegate().read(c1820k, j7);
                if (this.invokeStartEvent) {
                    this.invokeStartEvent = false;
                    this.this$0.getEventListener$okhttp().responseBodyStart(this.this$0.getCall$okhttp());
                }
                if (j8 == -1) {
                    complete(null);
                    return -1L;
                }
                long j9 = this.bytesReceived + j8;
                long j10 = this.contentLength;
                if (j10 != -1 && j9 > j10) {
                    throw new ProtocolException("expected " + this.contentLength + " bytes but received " + j9);
                }
                this.bytesReceived = j9;
                if (j9 == j10) {
                    complete(null);
                }
                return j8;
            } catch (IOException e7) {
                throw complete(e7);
            }
        }
    }

    public Exchange(RealCall realCall, EventListener eventListener, ExchangeFinder exchangeFinder, ExchangeCodec exchangeCodec) {
        AbstractC2326h.m5099e("call", realCall);
        AbstractC2326h.m5099e("eventListener", eventListener);
        AbstractC2326h.m5099e("finder", exchangeFinder);
        AbstractC2326h.m5099e("codec", exchangeCodec);
        this.call = realCall;
        this.eventListener = eventListener;
        this.finder = exchangeFinder;
        this.codec = exchangeCodec;
        this.connection = exchangeCodec.getConnection();
    }

    private final void trackFailure(IOException iOException) {
        this.hasFailure = true;
        this.finder.trackFailure(iOException);
        this.codec.getConnection().trackFailure$okhttp(this.call, iOException);
    }

    public final <E extends IOException> E bodyComplete(long j7, boolean z6, boolean z7, E e7) {
        if (e7 != null) {
            trackFailure(e7);
        }
        if (z7) {
            if (e7 != null) {
                this.eventListener.requestFailed(this.call, e7);
            } else {
                this.eventListener.requestBodyEnd(this.call, j7);
            }
        }
        if (z6) {
            if (e7 != null) {
                this.eventListener.responseFailed(this.call, e7);
            } else {
                this.eventListener.responseBodyEnd(this.call, j7);
            }
        }
        return (E) this.call.messageDone$okhttp(this, z7, z6, e7);
    }

    public final void cancel() {
        this.codec.cancel();
    }

    public final InterfaceC1807c0 createRequestBody(Request request, boolean z6) {
        AbstractC2326h.m5099e("request", request);
        this.isDuplex = z6;
        RequestBody requestBodyBody = request.body();
        AbstractC2326h.m5096b(requestBodyBody);
        long jContentLength = requestBodyBody.contentLength();
        this.eventListener.requestBodyStart(this.call);
        return new RequestBodySink(this, this.codec.createRequestBody(request, jContentLength), jContentLength);
    }

    public final void detachWithViolence() {
        this.codec.cancel();
        this.call.messageDone$okhttp(this, true, true, null);
    }

    public final void finishRequest() throws IOException {
        try {
            this.codec.finishRequest();
        } catch (IOException e7) {
            this.eventListener.requestFailed(this.call, e7);
            trackFailure(e7);
            throw e7;
        }
    }

    public final void flushRequest() throws IOException {
        try {
            this.codec.flushRequest();
        } catch (IOException e7) {
            this.eventListener.requestFailed(this.call, e7);
            trackFailure(e7);
            throw e7;
        }
    }

    public final RealCall getCall$okhttp() {
        return this.call;
    }

    public final RealConnection getConnection$okhttp() {
        return this.connection;
    }

    public final EventListener getEventListener$okhttp() {
        return this.eventListener;
    }

    public final ExchangeFinder getFinder$okhttp() {
        return this.finder;
    }

    public final boolean getHasFailure$okhttp() {
        return this.hasFailure;
    }

    public final boolean isCoalescedConnection$okhttp() {
        return !AbstractC2326h.m5095a(this.finder.getAddress$okhttp().url().host(), this.connection.route().address().url().host());
    }

    public final boolean isDuplex$okhttp() {
        return this.isDuplex;
    }

    public final RealWebSocket.Streams newWebSocketStreams() {
        this.call.timeoutEarlyExit();
        return this.codec.getConnection().newWebSocketStreams$okhttp(this);
    }

    public final void noNewExchangesOnConnection() {
        this.codec.getConnection().noNewExchanges$okhttp();
    }

    public final void noRequestBody() {
        this.call.messageDone$okhttp(this, true, false, null);
    }

    public final ResponseBody openResponseBody(Response response) throws IOException {
        AbstractC2326h.m5099e("response", response);
        try {
            String strHeader$default = Response.header$default(response, "Content-Type", null, 2, null);
            long jReportedContentLength = this.codec.reportedContentLength(response);
            return new RealResponseBody(strHeader$default, jReportedContentLength, AbstractC1804b.m4111c(new ResponseBodySource(this, this.codec.openResponseBodySource(response), jReportedContentLength)));
        } catch (IOException e7) {
            this.eventListener.responseFailed(this.call, e7);
            trackFailure(e7);
            throw e7;
        }
    }

    public final Response.Builder readResponseHeaders(boolean z6) throws IOException {
        try {
            Response.Builder responseHeaders = this.codec.readResponseHeaders(z6);
            if (responseHeaders == null) {
                return responseHeaders;
            }
            responseHeaders.initExchange$okhttp(this);
            return responseHeaders;
        } catch (IOException e7) {
            this.eventListener.responseFailed(this.call, e7);
            trackFailure(e7);
            throw e7;
        }
    }

    public final void responseHeadersEnd(Response response) {
        AbstractC2326h.m5099e("response", response);
        this.eventListener.responseHeadersEnd(this.call, response);
    }

    public final void responseHeadersStart() {
        this.eventListener.responseHeadersStart(this.call);
    }

    public final Headers trailers() {
        return this.codec.trailers();
    }

    public final void webSocketUpgradeFailed() {
        bodyComplete(-1L, true, true, null);
    }

    public final void writeRequestHeaders(Request request) throws IOException {
        AbstractC2326h.m5099e("request", request);
        try {
            this.eventListener.requestHeadersStart(this.call);
            this.codec.writeRequestHeaders(request);
            this.eventListener.requestHeadersEnd(this.call, request);
        } catch (IOException e7) {
            this.eventListener.requestFailed(this.call, e7);
            trackFailure(e7);
            throw e7;
        }
    }
}
