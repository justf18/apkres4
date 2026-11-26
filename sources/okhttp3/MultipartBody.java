package okhttp3;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.internal.Util;
import p091l3.C1372i;
import p140r6.C1820k;
import p140r6.C1823n;
import p140r6.InterfaceC1821l;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class MultipartBody extends RequestBody {
    public static final MediaType ALTERNATIVE;
    private static final byte[] COLONSPACE;
    private static final byte[] CRLF;
    public static final Companion Companion = new Companion(null);
    private static final byte[] DASHDASH;
    public static final MediaType DIGEST;
    public static final MediaType FORM;
    public static final MediaType MIXED;
    public static final MediaType PARALLEL;
    private final C1823n boundaryByteString;
    private long contentLength;
    private final MediaType contentType;
    private final List<Part> parts;
    private final MediaType type;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Builder {
        private final C1823n boundary;
        private final List<Part> parts;
        private MediaType type;

        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final Builder addFormDataPart(String str, String str2) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", str2);
            addPart(Part.Companion.createFormData(str, str2));
            return this;
        }

        public final Builder addPart(RequestBody requestBody) {
            AbstractC2326h.m5099e("body", requestBody);
            addPart(Part.Companion.create(requestBody));
            return this;
        }

        public final MultipartBody build() {
            if (this.parts.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new MultipartBody(this.boundary, this.type, Util.toImmutableList(this.parts));
        }

        public final Builder setType(MediaType mediaType) {
            AbstractC2326h.m5099e("type", mediaType);
            if (AbstractC2326h.m5095a(mediaType.type(), "multipart")) {
                this.type = mediaType;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + mediaType).toString());
        }

        public Builder(String str) {
            AbstractC2326h.m5099e("boundary", str);
            C1823n c1823n = C1823n.f7724f;
            this.boundary = C1372i.m3379e(str);
            this.type = MultipartBody.MIXED;
            this.parts = new ArrayList();
        }

        public final Builder addFormDataPart(String str, String str2, RequestBody requestBody) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("body", requestBody);
            addPart(Part.Companion.createFormData(str, str2, requestBody));
            return this;
        }

        public final Builder addPart(Headers headers, RequestBody requestBody) {
            AbstractC2326h.m5099e("body", requestBody);
            addPart(Part.Companion.create(headers, requestBody));
            return this;
        }

        public final Builder addPart(Part part) {
            AbstractC2326h.m5099e("part", part);
            this.parts.add(part);
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Builder(String str, int i7, AbstractC2323e abstractC2323e) {
            if ((i7 & 1) != 0) {
                str = UUID.randomUUID().toString();
                AbstractC2326h.m5098d("randomUUID().toString()", str);
            }
            this(str);
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        public final void appendQuotedString$okhttp(StringBuilder sb, String str) {
            AbstractC2326h.m5099e("<this>", sb);
            AbstractC2326h.m5099e("key", str);
            sb.append('\"');
            int length = str.length();
            for (int i7 = 0; i7 < length; i7++) {
                char cCharAt = str.charAt(i7);
                if (cCharAt == '\n') {
                    sb.append("%0A");
                } else if (cCharAt == '\r') {
                    sb.append("%0D");
                } else if (cCharAt == '\"') {
                    sb.append("%22");
                } else {
                    sb.append(cCharAt);
                }
            }
            sb.append('\"');
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Part {
        public static final Companion Companion = new Companion(null);
        private final RequestBody body;
        private final Headers headers;

        /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
        public static final class Companion {
            public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
                this();
            }

            public final Part create(RequestBody requestBody) {
                AbstractC2326h.m5099e("body", requestBody);
                return create(null, requestBody);
            }

            public final Part createFormData(String str, String str2) {
                AbstractC2326h.m5099e("name", str);
                AbstractC2326h.m5099e("value", str2);
                return createFormData(str, null, RequestBody.Companion.create$default(RequestBody.Companion, str2, (MediaType) null, 1, (Object) null));
            }

            private Companion() {
            }

            public final Part create(Headers headers, RequestBody requestBody) {
                AbstractC2326h.m5099e("body", requestBody);
                AbstractC2323e abstractC2323e = null;
                if ((headers != null ? headers.get("Content-Type") : null) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((headers != null ? headers.get("Content-Length") : null) == null) {
                    return new Part(headers, requestBody, abstractC2323e);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            public final Part createFormData(String str, String str2, RequestBody requestBody) {
                AbstractC2326h.m5099e("name", str);
                AbstractC2326h.m5099e("body", requestBody);
                StringBuilder sb = new StringBuilder();
                sb.append("form-data; name=");
                Companion companion = MultipartBody.Companion;
                companion.appendQuotedString$okhttp(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    companion.appendQuotedString$okhttp(sb, str2);
                }
                String string = sb.toString();
                AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string);
                return create(new Headers.Builder().addUnsafeNonAscii("Content-Disposition", string).build(), requestBody);
            }
        }

        public /* synthetic */ Part(Headers headers, RequestBody requestBody, AbstractC2323e abstractC2323e) {
            this(headers, requestBody);
        }

        public static final Part create(Headers headers, RequestBody requestBody) {
            return Companion.create(headers, requestBody);
        }

        public static final Part createFormData(String str, String str2) {
            return Companion.createFormData(str, str2);
        }

        /* renamed from: -deprecated_body, reason: not valid java name */
        public final RequestBody m5206deprecated_body() {
            return this.body;
        }

        /* renamed from: -deprecated_headers, reason: not valid java name */
        public final Headers m5207deprecated_headers() {
            return this.headers;
        }

        public final RequestBody body() {
            return this.body;
        }

        public final Headers headers() {
            return this.headers;
        }

        private Part(Headers headers, RequestBody requestBody) {
            this.headers = headers;
            this.body = requestBody;
        }

        public static final Part create(RequestBody requestBody) {
            return Companion.create(requestBody);
        }

        public static final Part createFormData(String str, String str2, RequestBody requestBody) {
            return Companion.createFormData(str, str2, requestBody);
        }
    }

    static {
        MediaType.Companion companion = MediaType.Companion;
        MIXED = companion.get("multipart/mixed");
        ALTERNATIVE = companion.get("multipart/alternative");
        DIGEST = companion.get("multipart/digest");
        PARALLEL = companion.get("multipart/parallel");
        FORM = companion.get("multipart/form-data");
        COLONSPACE = new byte[]{58, 32};
        CRLF = new byte[]{13, 10};
        DASHDASH = new byte[]{45, 45};
    }

    public MultipartBody(C1823n c1823n, MediaType mediaType, List<Part> list) {
        AbstractC2326h.m5099e("boundaryByteString", c1823n);
        AbstractC2326h.m5099e("type", mediaType);
        AbstractC2326h.m5099e("parts", list);
        this.boundaryByteString = c1823n;
        this.type = mediaType;
        this.parts = list;
        this.contentType = MediaType.Companion.get(mediaType + "; boundary=" + boundary());
        this.contentLength = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long writeOrCountBytes(InterfaceC1821l interfaceC1821l, boolean z6) throws EOFException {
        C1820k c1820k;
        if (z6) {
            interfaceC1821l = new C1820k();
            c1820k = interfaceC1821l;
        } else {
            c1820k = 0;
        }
        int size = this.parts.size();
        long j7 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Part part = this.parts.get(i7);
            Headers headers = part.headers();
            RequestBody requestBodyBody = part.body();
            AbstractC2326h.m5096b(interfaceC1821l);
            interfaceC1821l.write(DASHDASH);
            interfaceC1821l.mo4156d(this.boundaryByteString);
            interfaceC1821l.write(CRLF);
            if (headers != null) {
                int size2 = headers.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    interfaceC1821l.mo4133A(headers.name(i8)).write(COLONSPACE).mo4133A(headers.value(i8)).write(CRLF);
                }
            }
            MediaType mediaTypeContentType = requestBodyBody.contentType();
            if (mediaTypeContentType != null) {
                interfaceC1821l.mo4133A("Content-Type: ").mo4133A(mediaTypeContentType.toString()).write(CRLF);
            }
            long jContentLength = requestBodyBody.contentLength();
            if (jContentLength != -1) {
                interfaceC1821l.mo4133A("Content-Length: ").mo4135C(jContentLength).write(CRLF);
            } else if (z6) {
                AbstractC2326h.m5096b(c1820k);
                c1820k.m4154b();
                return -1L;
            }
            byte[] bArr = CRLF;
            interfaceC1821l.write(bArr);
            if (z6) {
                j7 += jContentLength;
            } else {
                requestBodyBody.writeTo(interfaceC1821l);
            }
            interfaceC1821l.write(bArr);
        }
        AbstractC2326h.m5096b(interfaceC1821l);
        byte[] bArr2 = DASHDASH;
        interfaceC1821l.write(bArr2);
        interfaceC1821l.mo4156d(this.boundaryByteString);
        interfaceC1821l.write(bArr2);
        interfaceC1821l.write(CRLF);
        if (!z6) {
            return j7;
        }
        AbstractC2326h.m5096b(c1820k);
        long j8 = j7 + c1820k.f7723d;
        c1820k.m4154b();
        return j8;
    }

    /* renamed from: -deprecated_boundary, reason: not valid java name */
    public final String m5202deprecated_boundary() {
        return boundary();
    }

    /* renamed from: -deprecated_parts, reason: not valid java name */
    public final List<Part> m5203deprecated_parts() {
        return this.parts;
    }

    /* renamed from: -deprecated_size, reason: not valid java name */
    public final int m5204deprecated_size() {
        return size();
    }

    /* renamed from: -deprecated_type, reason: not valid java name */
    public final MediaType m5205deprecated_type() {
        return this.type;
    }

    public final String boundary() {
        return this.boundaryByteString.m4179j();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws EOFException {
        long j7 = this.contentLength;
        if (j7 != -1) {
            return j7;
        }
        long jWriteOrCountBytes = writeOrCountBytes(null, true);
        this.contentLength = jWriteOrCountBytes;
        return jWriteOrCountBytes;
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.contentType;
    }

    public final Part part(int i7) {
        return this.parts.get(i7);
    }

    public final List<Part> parts() {
        return this.parts;
    }

    public final int size() {
        return this.parts.size();
    }

    public final MediaType type() {
        return this.type;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(InterfaceC1821l interfaceC1821l) throws EOFException {
        AbstractC2326h.m5099e("sink", interfaceC1821l);
        writeOrCountBytes(interfaceC1821l, false);
    }
}
