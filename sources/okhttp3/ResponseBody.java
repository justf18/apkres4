package okhttp3;

import androidx.activity.AbstractC0068h;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import okhttp3.internal.Util;
import p063h6.AbstractC0967a;
import p093l5.C1386i;
import p121p1.AbstractC1593j;
import p140r6.C1820k;
import p140r6.C1823n;
import p140r6.InterfaceC1822m;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public abstract class ResponseBody implements Closeable {
    public static final Companion Companion = new Companion(null);
    private Reader reader;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class BomAwareReader extends Reader {
        private final Charset charset;
        private boolean closed;
        private Reader delegate;
        private final InterfaceC1822m source;

        public BomAwareReader(InterfaceC1822m interfaceC1822m, Charset charset) {
            AbstractC2326h.m5099e("source", interfaceC1822m);
            AbstractC2326h.m5099e("charset", charset);
            this.source = interfaceC1822m;
            this.charset = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C1386i c1386i;
            this.closed = true;
            Reader reader = this.delegate;
            if (reader != null) {
                reader.close();
                c1386i = C1386i.f6605a;
            } else {
                c1386i = null;
            }
            if (c1386i == null) {
                this.source.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i7, int i8) throws IOException {
            AbstractC2326h.m5099e("cbuf", cArr);
            if (this.closed) {
                throw new IOException("Stream closed");
            }
            Reader inputStreamReader = this.delegate;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.source.mo4139G(), Util.readBomAsCharset(this.source, this.charset));
                this.delegate = inputStreamReader;
            }
            return inputStreamReader.read(cArr, i7, i8);
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, String str, MediaType mediaType, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                mediaType = null;
            }
            return companion.create(str, mediaType);
        }

        public final ResponseBody create(String str, MediaType mediaType) {
            AbstractC2326h.m5099e("<this>", str);
            Charset charset = AbstractC0967a.f5515a;
            if (mediaType != null) {
                Charset charsetCharset$default = MediaType.charset$default(mediaType, null, 1, null);
                if (charsetCharset$default == null) {
                    mediaType = MediaType.Companion.parse(mediaType + "; charset=utf-8");
                } else {
                    charset = charsetCharset$default;
                }
            }
            C1820k c1820k = new C1820k();
            AbstractC2326h.m5099e("charset", charset);
            c1820k.m4149Q(str, 0, str.length(), charset);
            return create(c1820k, mediaType, c1820k.f7723d);
        }

        private Companion() {
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, byte[] bArr, MediaType mediaType, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                mediaType = null;
            }
            return companion.create(bArr, mediaType);
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, C1823n c1823n, MediaType mediaType, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                mediaType = null;
            }
            return companion.create(c1823n, mediaType);
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, InterfaceC1822m interfaceC1822m, MediaType mediaType, long j7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                mediaType = null;
            }
            if ((i7 & 2) != 0) {
                j7 = -1;
            }
            return companion.create(interfaceC1822m, mediaType, j7);
        }

        public final ResponseBody create(byte[] bArr, MediaType mediaType) {
            AbstractC2326h.m5099e("<this>", bArr);
            C1820k c1820k = new C1820k();
            c1820k.m5259write(bArr);
            return create(c1820k, mediaType, bArr.length);
        }

        public final ResponseBody create(C1823n c1823n, MediaType mediaType) {
            AbstractC2326h.m5099e("<this>", c1823n);
            C1820k c1820k = new C1820k();
            c1820k.m4142J(c1823n);
            return create(c1820k, mediaType, c1823n.mo4120c());
        }

        public final ResponseBody create(final InterfaceC1822m interfaceC1822m, final MediaType mediaType, final long j7) {
            AbstractC2326h.m5099e("<this>", interfaceC1822m);
            return new ResponseBody() { // from class: okhttp3.ResponseBody$Companion$asResponseBody$1
                @Override // okhttp3.ResponseBody
                public long contentLength() {
                    return j7;
                }

                @Override // okhttp3.ResponseBody
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.ResponseBody
                public InterfaceC1822m source() {
                    return interfaceC1822m;
                }
            };
        }

        public final ResponseBody create(MediaType mediaType, String str) {
            AbstractC2326h.m5099e("content", str);
            return create(str, mediaType);
        }

        public final ResponseBody create(MediaType mediaType, byte[] bArr) {
            AbstractC2326h.m5099e("content", bArr);
            return create(bArr, mediaType);
        }

        public final ResponseBody create(MediaType mediaType, C1823n c1823n) {
            AbstractC2326h.m5099e("content", c1823n);
            return create(c1823n, mediaType);
        }

        public final ResponseBody create(MediaType mediaType, long j7, InterfaceC1822m interfaceC1822m) {
            AbstractC2326h.m5099e("content", interfaceC1822m);
            return create(interfaceC1822m, mediaType, j7);
        }
    }

    private final Charset charset() {
        Charset charset;
        MediaType mediaTypeContentType = contentType();
        return (mediaTypeContentType == null || (charset = mediaTypeContentType.charset(AbstractC0967a.f5515a)) == null) ? AbstractC0967a.f5515a : charset;
    }

    private final <T> T consumeSource(InterfaceC2210c interfaceC2210c, InterfaceC2210c interfaceC2210c2) throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException(AbstractC0068h.m149i("Cannot buffer entire body for content length: ", jContentLength));
        }
        InterfaceC1822m interfaceC1822mSource = source();
        try {
            T t6 = (T) interfaceC2210c.invoke(interfaceC1822mSource);
            AbstractC1593j.m3779l(interfaceC1822mSource, null);
            int iIntValue = ((Number) interfaceC2210c2.invoke(t6)).intValue();
            if (jContentLength == -1 || jContentLength == iIntValue) {
                return t6;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + iIntValue + ") disagree");
        } finally {
        }
    }

    public static final ResponseBody create(String str, MediaType mediaType) {
        return Companion.create(str, mediaType);
    }

    public final InputStream byteStream() {
        return source().mo4139G();
    }

    public final C1823n byteString() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException(AbstractC0068h.m149i("Cannot buffer entire body for content length: ", jContentLength));
        }
        InterfaceC1822m interfaceC1822mSource = source();
        try {
            C1823n c1823nMo4159g = interfaceC1822mSource.mo4159g();
            interfaceC1822mSource.close();
            int iMo4120c = c1823nMo4159g.mo4120c();
            if (jContentLength == -1 || jContentLength == iMo4120c) {
                return c1823nMo4159g;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + iMo4120c + ") disagree");
        } finally {
        }
    }

    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException(AbstractC0068h.m149i("Cannot buffer entire body for content length: ", jContentLength));
        }
        InterfaceC1822m interfaceC1822mSource = source();
        try {
            byte[] bArrMo4167o = interfaceC1822mSource.mo4167o();
            interfaceC1822mSource.close();
            int length = bArrMo4167o.length;
            if (jContentLength == -1 || jContentLength == length) {
                return bArrMo4167o;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        BomAwareReader bomAwareReader = new BomAwareReader(source(), charset());
        this.reader = bomAwareReader;
        return bomAwareReader;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.closeQuietly(source());
    }

    public abstract long contentLength();

    public abstract MediaType contentType();

    public abstract InterfaceC1822m source();

    public final String string() {
        InterfaceC1822m interfaceC1822mSource = source();
        try {
            String strMo4138F = interfaceC1822mSource.mo4138F(Util.readBomAsCharset(interfaceC1822mSource, charset()));
            interfaceC1822mSource.close();
            return strMo4138F;
        } finally {
        }
    }

    public static final ResponseBody create(MediaType mediaType, long j7, InterfaceC1822m interfaceC1822m) {
        return Companion.create(mediaType, j7, interfaceC1822m);
    }

    public static final ResponseBody create(MediaType mediaType, String str) {
        return Companion.create(mediaType, str);
    }

    public static final ResponseBody create(MediaType mediaType, C1823n c1823n) {
        return Companion.create(mediaType, c1823n);
    }

    public static final ResponseBody create(MediaType mediaType, byte[] bArr) {
        return Companion.create(mediaType, bArr);
    }

    public static final ResponseBody create(InterfaceC1822m interfaceC1822m, MediaType mediaType, long j7) {
        return Companion.create(interfaceC1822m, mediaType, j7);
    }

    public static final ResponseBody create(C1823n c1823n, MediaType mediaType) {
        return Companion.create(c1823n, mediaType);
    }

    public static final ResponseBody create(byte[] bArr, MediaType mediaType) {
        return Companion.create(bArr, mediaType);
    }
}
