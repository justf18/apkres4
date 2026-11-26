package okhttp3;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.p117io.FileSystem;
import okhttp3.internal.platform.Platform;
import p007a6.InterfaceC0051a;
import p063h6.AbstractC0970d;
import p091l3.C1372i;
import p101m5.C1454t;
import p101m5.C1456v;
import p121p1.AbstractC1593j;
import p140r6.AbstractC1804b;
import p140r6.AbstractC1825p;
import p140r6.AbstractC1826q;
import p140r6.C1819j;
import p140r6.C1820k;
import p140r6.C1823n;
import p140r6.C1833x;
import p140r6.C1834y;
import p140r6.InterfaceC1807c0;
import p140r6.InterfaceC1811e0;
import p140r6.InterfaceC1821l;
import p140r6.InterfaceC1822m;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Cache implements Closeable, Flushable {
    public static final Companion Companion = new Companion(null);
    private static final int ENTRY_BODY = 1;
    private static final int ENTRY_COUNT = 2;
    private static final int ENTRY_METADATA = 0;
    private static final int VERSION = 201105;
    private final DiskLruCache cache;
    private int hitCount;
    private int networkCount;
    private int requestCount;
    private int writeAbortCount;
    private int writeSuccessCount;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class CacheResponseBody extends ResponseBody {
        private final InterfaceC1822m bodySource;
        private final String contentLength;
        private final String contentType;
        private final DiskLruCache.Snapshot snapshot;

        public CacheResponseBody(DiskLruCache.Snapshot snapshot, String str, String str2) {
            AbstractC2326h.m5099e("snapshot", snapshot);
            this.snapshot = snapshot;
            this.contentType = str;
            this.contentLength = str2;
            this.bodySource = AbstractC1804b.m4111c(new AbstractC1826q(snapshot.getSource(1)) { // from class: okhttp3.Cache.CacheResponseBody.1
                @Override // p140r6.AbstractC1826q, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    this.getSnapshot().close();
                    super.close();
                }
            });
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            String str = this.contentLength;
            if (str != null) {
                return Util.toLongOrDefault(str, -1L);
            }
            return -1L;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            String str = this.contentType;
            if (str != null) {
                return MediaType.Companion.parse(str);
            }
            return null;
        }

        public final DiskLruCache.Snapshot getSnapshot() {
            return this.snapshot;
        }

        @Override // okhttp3.ResponseBody
        public InterfaceC1822m source() {
            return this.bodySource;
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        private final Set<String> varyFields(Headers headers) {
            int size = headers.size();
            TreeSet treeSet = null;
            for (int i7 = 0; i7 < size; i7++) {
                if ("Vary".equalsIgnoreCase(headers.name(i7))) {
                    String strValue = headers.value(i7);
                    if (treeSet == null) {
                        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                        AbstractC2326h.m5098d("CASE_INSENSITIVE_ORDER", comparator);
                        treeSet = new TreeSet(comparator);
                    }
                    Iterator it = AbstractC0970d.m2710I0(strValue, new char[]{','}).iterator();
                    while (it.hasNext()) {
                        treeSet.add(AbstractC0970d.m2715N0((String) it.next()).toString());
                    }
                }
            }
            return treeSet == null ? C1456v.f6721c : treeSet;
        }

        public final boolean hasVaryAll(Response response) {
            AbstractC2326h.m5099e("<this>", response);
            return varyFields(response.headers()).contains("*");
        }

        public final String key(HttpUrl httpUrl) {
            AbstractC2326h.m5099e("url", httpUrl);
            C1823n c1823n = C1823n.f7724f;
            return C1372i.m3379e(httpUrl.toString()).mo4119b("MD5").mo4121d();
        }

        public final int readInt$okhttp(InterfaceC1822m interfaceC1822m) throws IOException {
            AbstractC2326h.m5099e("source", interfaceC1822m);
            try {
                long jMo4173u = interfaceC1822m.mo4173u();
                String strMo4166n = interfaceC1822m.mo4166n();
                if (jMo4173u >= 0 && jMo4173u <= 2147483647L && strMo4166n.length() <= 0) {
                    return (int) jMo4173u;
                }
                throw new IOException("expected an int but was \"" + jMo4173u + strMo4166n + '\"');
            } catch (NumberFormatException e7) {
                throw new IOException(e7.getMessage());
            }
        }

        public final Headers varyHeaders(Response response) {
            AbstractC2326h.m5099e("<this>", response);
            Response responseNetworkResponse = response.networkResponse();
            AbstractC2326h.m5096b(responseNetworkResponse);
            return varyHeaders(responseNetworkResponse.request().headers(), response.headers());
        }

        public final boolean varyMatches(Response response, Headers headers, Request request) {
            AbstractC2326h.m5099e("cachedResponse", response);
            AbstractC2326h.m5099e("cachedRequest", headers);
            AbstractC2326h.m5099e("newRequest", request);
            Set<String> setVaryFields = varyFields(response.headers());
            if ((setVaryFields instanceof Collection) && setVaryFields.isEmpty()) {
                return true;
            }
            for (String str : setVaryFields) {
                if (!AbstractC2326h.m5095a(headers.values(str), request.headers(str))) {
                    return false;
                }
            }
            return true;
        }

        private Companion() {
        }

        private final Headers varyHeaders(Headers headers, Headers headers2) {
            Set<String> setVaryFields = varyFields(headers2);
            if (setVaryFields.isEmpty()) {
                return Util.EMPTY_HEADERS;
            }
            Headers.Builder builder = new Headers.Builder();
            int size = headers.size();
            for (int i7 = 0; i7 < size; i7++) {
                String strName = headers.name(i7);
                if (setVaryFields.contains(strName)) {
                    builder.add(strName, headers.value(i7));
                }
            }
            return builder.build();
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class RealCacheRequest implements CacheRequest {
        private final InterfaceC1807c0 body;
        private final InterfaceC1807c0 cacheOut;
        private boolean done;
        private final DiskLruCache.Editor editor;
        final /* synthetic */ Cache this$0;

        public RealCacheRequest(final Cache cache, DiskLruCache.Editor editor) {
            AbstractC2326h.m5099e("editor", editor);
            this.this$0 = cache;
            this.editor = editor;
            InterfaceC1807c0 interfaceC1807c0NewSink = editor.newSink(1);
            this.cacheOut = interfaceC1807c0NewSink;
            this.body = new AbstractC1825p(interfaceC1807c0NewSink) { // from class: okhttp3.Cache.RealCacheRequest.1
                @Override // p140r6.AbstractC1825p, p140r6.InterfaceC1807c0, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                    Cache cache2 = cache;
                    RealCacheRequest realCacheRequest = this;
                    synchronized (cache2) {
                        if (realCacheRequest.getDone()) {
                            return;
                        }
                        realCacheRequest.setDone(true);
                        cache2.setWriteSuccessCount$okhttp(cache2.getWriteSuccessCount$okhttp() + 1);
                        super.close();
                        this.editor.commit();
                    }
                }
            };
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public void abort() throws IOException {
            Cache cache = this.this$0;
            synchronized (cache) {
                if (this.done) {
                    return;
                }
                this.done = true;
                cache.setWriteAbortCount$okhttp(cache.getWriteAbortCount$okhttp() + 1);
                Util.closeQuietly(this.cacheOut);
                try {
                    this.editor.abort();
                } catch (IOException unused) {
                }
            }
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public InterfaceC1807c0 body() {
            return this.body;
        }

        public final boolean getDone() {
            return this.done;
        }

        public final void setDone(boolean z6) {
            this.done = z6;
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    /* renamed from: okhttp3.Cache$urls$1 */
    public static final class C15511 implements Iterator<String>, InterfaceC0051a {
        private boolean canRemove;
        private final Iterator<DiskLruCache.Snapshot> delegate;
        private String nextUrl;

        public C15511(Cache cache) {
            this.delegate = cache.getCache$okhttp().snapshots();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextUrl != null) {
                return true;
            }
            this.canRemove = false;
            while (this.delegate.hasNext()) {
                try {
                    DiskLruCache.Snapshot next = this.delegate.next();
                    try {
                        continue;
                        this.nextUrl = AbstractC1804b.m4111c(next.getSource(0)).mo4174v(Long.MAX_VALUE);
                        AbstractC1593j.m3779l(next, null);
                        return true;
                    } finally {
                        try {
                            continue;
                        } catch (Throwable th) {
                        }
                    }
                } catch (IOException unused) {
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.canRemove) {
                throw new IllegalStateException("remove() before next()");
            }
            this.delegate.remove();
        }

        @Override // java.util.Iterator
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.nextUrl;
            AbstractC2326h.m5096b(str);
            this.nextUrl = null;
            this.canRemove = true;
            return str;
        }
    }

    public Cache(File file, long j7, FileSystem fileSystem) {
        AbstractC2326h.m5099e("directory", file);
        AbstractC2326h.m5099e("fileSystem", fileSystem);
        this.cache = new DiskLruCache(fileSystem, file, VERSION, 2, j7, TaskRunner.INSTANCE);
    }

    private final void abortQuietly(DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.abort();
            } catch (IOException unused) {
            }
        }
    }

    public static final String key(HttpUrl httpUrl) {
        return Companion.key(httpUrl);
    }

    /* renamed from: -deprecated_directory, reason: not valid java name */
    public final File m5135deprecated_directory() {
        return this.cache.getDirectory();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.cache.close();
    }

    public final void delete() {
        this.cache.delete();
    }

    public final File directory() {
        return this.cache.getDirectory();
    }

    public final void evictAll() {
        this.cache.evictAll();
    }

    @Override // java.io.Flushable
    public void flush() {
        this.cache.flush();
    }

    public final Response get$okhttp(Request request) throws IOException {
        AbstractC2326h.m5099e("request", request);
        try {
            DiskLruCache.Snapshot snapshot = this.cache.get(Companion.key(request.url()));
            if (snapshot == null) {
                return null;
            }
            try {
                Entry entry = new Entry(snapshot.getSource(0));
                Response response = entry.response(snapshot);
                if (entry.matches(request, response)) {
                    return response;
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    Util.closeQuietly(responseBodyBody);
                }
                return null;
            } catch (IOException unused) {
                Util.closeQuietly(snapshot);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    public final DiskLruCache getCache$okhttp() {
        return this.cache;
    }

    public final int getWriteAbortCount$okhttp() {
        return this.writeAbortCount;
    }

    public final int getWriteSuccessCount$okhttp() {
        return this.writeSuccessCount;
    }

    public final synchronized int hitCount() {
        return this.hitCount;
    }

    public final void initialize() {
        this.cache.initialize();
    }

    public final boolean isClosed() {
        return this.cache.isClosed();
    }

    public final long maxSize() {
        return this.cache.getMaxSize();
    }

    public final synchronized int networkCount() {
        return this.networkCount;
    }

    public final CacheRequest put$okhttp(Response response) throws Throwable {
        DiskLruCache.Editor editorEdit$default;
        AbstractC2326h.m5099e("response", response);
        String strMethod = response.request().method();
        if (HttpMethod.INSTANCE.invalidatesCache(response.request().method())) {
            try {
                remove$okhttp(response.request());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!AbstractC2326h.m5095a(strMethod, "GET")) {
            return null;
        }
        Companion companion = Companion;
        if (companion.hasVaryAll(response)) {
            return null;
        }
        Entry entry = new Entry(response);
        try {
            editorEdit$default = DiskLruCache.edit$default(this.cache, companion.key(response.request().url()), 0L, 2, null);
            if (editorEdit$default == null) {
                return null;
            }
            try {
                entry.writeTo(editorEdit$default);
                return new RealCacheRequest(this, editorEdit$default);
            } catch (IOException unused2) {
                abortQuietly(editorEdit$default);
                return null;
            }
        } catch (IOException unused3) {
            editorEdit$default = null;
        }
    }

    public final void remove$okhttp(Request request) {
        AbstractC2326h.m5099e("request", request);
        this.cache.remove(Companion.key(request.url()));
    }

    public final synchronized int requestCount() {
        return this.requestCount;
    }

    public final void setWriteAbortCount$okhttp(int i7) {
        this.writeAbortCount = i7;
    }

    public final void setWriteSuccessCount$okhttp(int i7) {
        this.writeSuccessCount = i7;
    }

    public final long size() {
        return this.cache.size();
    }

    public final synchronized void trackConditionalCacheHit$okhttp() {
        this.hitCount++;
    }

    public final synchronized void trackResponse$okhttp(CacheStrategy cacheStrategy) {
        try {
            AbstractC2326h.m5099e("cacheStrategy", cacheStrategy);
            this.requestCount++;
            if (cacheStrategy.getNetworkRequest() != null) {
                this.networkCount++;
            } else if (cacheStrategy.getCacheResponse() != null) {
                this.hitCount++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void update$okhttp(Response response, Response response2) throws Throwable {
        DiskLruCache.Editor editorEdit;
        AbstractC2326h.m5099e("cached", response);
        AbstractC2326h.m5099e("network", response2);
        Entry entry = new Entry(response2);
        ResponseBody responseBodyBody = response.body();
        AbstractC2326h.m5097c("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody", responseBodyBody);
        try {
            editorEdit = ((CacheResponseBody) responseBodyBody).getSnapshot().edit();
            if (editorEdit == null) {
                return;
            }
            try {
                entry.writeTo(editorEdit);
                editorEdit.commit();
            } catch (IOException unused) {
                abortQuietly(editorEdit);
            }
        } catch (IOException unused2) {
            editorEdit = null;
        }
    }

    public final Iterator<String> urls() {
        return new C15511(this);
    }

    public final synchronized int writeAbortCount() {
        return this.writeAbortCount;
    }

    public final synchronized int writeSuccessCount() {
        return this.writeSuccessCount;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Cache(File file, long j7) {
        this(file, j7, FileSystem.SYSTEM);
        AbstractC2326h.m5099e("directory", file);
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Entry {
        public static final Companion Companion = new Companion(null);
        private static final String RECEIVED_MILLIS;
        private static final String SENT_MILLIS;
        private final int code;
        private final Handshake handshake;
        private final String message;
        private final Protocol protocol;
        private final long receivedResponseMillis;
        private final String requestMethod;
        private final Headers responseHeaders;
        private final long sentRequestMillis;
        private final HttpUrl url;
        private final Headers varyHeaders;

        /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
        public static final class Companion {
            public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
                this();
            }

            private Companion() {
            }
        }

        static {
            StringBuilder sb = new StringBuilder();
            Platform.Companion companion = Platform.Companion;
            sb.append(companion.get().getPrefix());
            sb.append("-Sent-Millis");
            SENT_MILLIS = sb.toString();
            RECEIVED_MILLIS = companion.get().getPrefix() + "-Received-Millis";
        }

        public Entry(InterfaceC1811e0 interfaceC1811e0) throws IOException {
            AbstractC2326h.m5099e("rawSource", interfaceC1811e0);
            try {
                C1834y c1834yM4111c = AbstractC1804b.m4111c(interfaceC1811e0);
                String strMo4174v = c1834yM4111c.mo4174v(Long.MAX_VALUE);
                HttpUrl httpUrl = HttpUrl.Companion.parse(strMo4174v);
                if (httpUrl == null) {
                    IOException iOException = new IOException("Cache corruption for ".concat(strMo4174v));
                    Platform.Companion.get().log("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.url = httpUrl;
                this.requestMethod = c1834yM4111c.mo4174v(Long.MAX_VALUE);
                Headers.Builder builder = new Headers.Builder();
                int int$okhttp = Cache.Companion.readInt$okhttp(c1834yM4111c);
                for (int i7 = 0; i7 < int$okhttp; i7++) {
                    builder.addLenient$okhttp(c1834yM4111c.mo4174v(Long.MAX_VALUE));
                }
                this.varyHeaders = builder.build();
                StatusLine statusLine = StatusLine.Companion.parse(c1834yM4111c.mo4174v(Long.MAX_VALUE));
                this.protocol = statusLine.protocol;
                this.code = statusLine.code;
                this.message = statusLine.message;
                Headers.Builder builder2 = new Headers.Builder();
                int int$okhttp2 = Cache.Companion.readInt$okhttp(c1834yM4111c);
                for (int i8 = 0; i8 < int$okhttp2; i8++) {
                    builder2.addLenient$okhttp(c1834yM4111c.mo4174v(Long.MAX_VALUE));
                }
                String str = SENT_MILLIS;
                String str2 = builder2.get(str);
                String str3 = RECEIVED_MILLIS;
                String str4 = builder2.get(str3);
                builder2.removeAll(str);
                builder2.removeAll(str3);
                this.sentRequestMillis = str2 != null ? Long.parseLong(str2) : 0L;
                this.receivedResponseMillis = str4 != null ? Long.parseLong(str4) : 0L;
                this.responseHeaders = builder2.build();
                if (isHttps()) {
                    String strMo4174v2 = c1834yM4111c.mo4174v(Long.MAX_VALUE);
                    if (strMo4174v2.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strMo4174v2 + '\"');
                    }
                    this.handshake = Handshake.Companion.get(!c1834yM4111c.mo4170r() ? TlsVersion.Companion.forJavaName(c1834yM4111c.mo4174v(Long.MAX_VALUE)) : TlsVersion.SSL_3_0, CipherSuite.Companion.forJavaName(c1834yM4111c.mo4174v(Long.MAX_VALUE)), readCertificateList(c1834yM4111c), readCertificateList(c1834yM4111c));
                } else {
                    this.handshake = null;
                }
                interfaceC1811e0.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC1593j.m3779l(interfaceC1811e0, th);
                    throw th2;
                }
            }
        }

        private final boolean isHttps() {
            return AbstractC2326h.m5095a(this.url.scheme(), "https");
        }

        private final List<Certificate> readCertificateList(InterfaceC1822m interfaceC1822m) throws IOException, CertificateException {
            int int$okhttp = Cache.Companion.readInt$okhttp(interfaceC1822m);
            if (int$okhttp == -1) {
                return C1454t.f6719c;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(int$okhttp);
                for (int i7 = 0; i7 < int$okhttp; i7++) {
                    String strMo4166n = interfaceC1822m.mo4166n();
                    C1820k c1820k = new C1820k();
                    C1823n c1823n = C1823n.f7724f;
                    C1823n c1823nM3377c = C1372i.m3377c(strMo4166n);
                    if (c1823nM3377c == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    c1820k.m4142J(c1823nM3377c);
                    arrayList.add(certificateFactory.generateCertificate(new C1819j(c1820k, 0)));
                }
                return arrayList;
            } catch (CertificateException e7) {
                throw new IOException(e7.getMessage());
            }
        }

        private final void writeCertList(InterfaceC1821l interfaceC1821l, List<? extends Certificate> list) throws IOException, CertificateEncodingException {
            try {
                interfaceC1821l.mo4135C(list.size()).writeByte(10);
                Iterator<? extends Certificate> it = list.iterator();
                while (it.hasNext()) {
                    byte[] encoded = it.next().getEncoded();
                    C1823n c1823n = C1823n.f7724f;
                    AbstractC2326h.m5098d("bytes", encoded);
                    interfaceC1821l.mo4133A(C1372i.m3381g(encoded).mo4118a()).writeByte(10);
                }
            } catch (CertificateEncodingException e7) {
                throw new IOException(e7.getMessage());
            }
        }

        public final boolean matches(Request request, Response response) {
            AbstractC2326h.m5099e("request", request);
            AbstractC2326h.m5099e("response", response);
            return AbstractC2326h.m5095a(this.url, request.url()) && AbstractC2326h.m5095a(this.requestMethod, request.method()) && Cache.Companion.varyMatches(response, this.varyHeaders, request);
        }

        public final Response response(DiskLruCache.Snapshot snapshot) {
            AbstractC2326h.m5099e("snapshot", snapshot);
            String str = this.responseHeaders.get("Content-Type");
            String str2 = this.responseHeaders.get("Content-Length");
            return new Response.Builder().request(new Request.Builder().url(this.url).method(this.requestMethod, null).headers(this.varyHeaders).build()).protocol(this.protocol).code(this.code).message(this.message).headers(this.responseHeaders).body(new CacheResponseBody(snapshot, str, str2)).handshake(this.handshake).sentRequestAtMillis(this.sentRequestMillis).receivedResponseAtMillis(this.receivedResponseMillis).build();
        }

        public final void writeTo(DiskLruCache.Editor editor) throws Throwable {
            AbstractC2326h.m5099e("editor", editor);
            C1833x c1833xM4110b = AbstractC1804b.m4110b(editor.newSink(0));
            try {
                c1833xM4110b.mo4133A(this.url.toString());
                c1833xM4110b.writeByte(10);
                c1833xM4110b.mo4133A(this.requestMethod);
                c1833xM4110b.writeByte(10);
                c1833xM4110b.mo4135C(this.varyHeaders.size());
                c1833xM4110b.writeByte(10);
                int size = this.varyHeaders.size();
                for (int i7 = 0; i7 < size; i7++) {
                    c1833xM4110b.mo4133A(this.varyHeaders.name(i7));
                    c1833xM4110b.mo4133A(": ");
                    c1833xM4110b.mo4133A(this.varyHeaders.value(i7));
                    c1833xM4110b.writeByte(10);
                }
                c1833xM4110b.mo4133A(new StatusLine(this.protocol, this.code, this.message).toString());
                c1833xM4110b.writeByte(10);
                c1833xM4110b.mo4135C(this.responseHeaders.size() + 2);
                c1833xM4110b.writeByte(10);
                int size2 = this.responseHeaders.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    c1833xM4110b.mo4133A(this.responseHeaders.name(i8));
                    c1833xM4110b.mo4133A(": ");
                    c1833xM4110b.mo4133A(this.responseHeaders.value(i8));
                    c1833xM4110b.writeByte(10);
                }
                c1833xM4110b.mo4133A(SENT_MILLIS);
                c1833xM4110b.mo4133A(": ");
                c1833xM4110b.mo4135C(this.sentRequestMillis);
                c1833xM4110b.writeByte(10);
                c1833xM4110b.mo4133A(RECEIVED_MILLIS);
                c1833xM4110b.mo4133A(": ");
                c1833xM4110b.mo4135C(this.receivedResponseMillis);
                c1833xM4110b.writeByte(10);
                if (isHttps()) {
                    c1833xM4110b.writeByte(10);
                    Handshake handshake = this.handshake;
                    AbstractC2326h.m5096b(handshake);
                    c1833xM4110b.mo4133A(handshake.cipherSuite().javaName());
                    c1833xM4110b.writeByte(10);
                    writeCertList(c1833xM4110b, this.handshake.peerCertificates());
                    writeCertList(c1833xM4110b, this.handshake.localCertificates());
                    c1833xM4110b.mo4133A(this.handshake.tlsVersion().javaName());
                    c1833xM4110b.writeByte(10);
                }
                c1833xM4110b.close();
            } finally {
            }
        }

        public Entry(Response response) {
            AbstractC2326h.m5099e("response", response);
            this.url = response.request().url();
            this.varyHeaders = Cache.Companion.varyHeaders(response);
            this.requestMethod = response.request().method();
            this.protocol = response.protocol();
            this.code = response.code();
            this.message = response.message();
            this.responseHeaders = response.headers();
            this.handshake = response.handshake();
            this.sentRequestMillis = response.sentRequestAtMillis();
            this.receivedResponseMillis = response.receivedResponseAtMillis();
        }
    }
}
