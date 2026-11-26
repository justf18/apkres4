package okhttp3;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.logging.Logger;
import okhttp3.internal.Util;
import p063h6.AbstractC0967a;
import p140r6.AbstractC1830u;
import p140r6.C1812f;
import p140r6.C1817h0;
import p140r6.C1823n;
import p140r6.InterfaceC1821l;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public abstract class RequestBody {
    public static final Companion Companion = new Companion(null);

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, String str, MediaType mediaType, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                mediaType = null;
            }
            return companion.create(str, mediaType);
        }

        public final RequestBody create(MediaType mediaType, byte[] bArr) {
            AbstractC2326h.m5099e("content", bArr);
            return create$default(this, mediaType, bArr, 0, 0, 12, (Object) null);
        }

        private Companion() {
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, C1823n c1823n, MediaType mediaType, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                mediaType = null;
            }
            return companion.create(c1823n, mediaType);
        }

        public final RequestBody create(MediaType mediaType, byte[] bArr, int i7) {
            AbstractC2326h.m5099e("content", bArr);
            return create$default(this, mediaType, bArr, i7, 0, 8, (Object) null);
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, byte[] bArr, MediaType mediaType, int i7, int i8, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                mediaType = null;
            }
            if ((i9 & 2) != 0) {
                i7 = 0;
            }
            if ((i9 & 4) != 0) {
                i8 = bArr.length;
            }
            return companion.create(bArr, mediaType, i7, i8);
        }

        public final RequestBody create(byte[] bArr) {
            AbstractC2326h.m5099e("<this>", bArr);
            return create$default(this, bArr, (MediaType) null, 0, 0, 7, (Object) null);
        }

        public final RequestBody create(byte[] bArr, MediaType mediaType) {
            AbstractC2326h.m5099e("<this>", bArr);
            return create$default(this, bArr, mediaType, 0, 0, 6, (Object) null);
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, File file, MediaType mediaType, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                mediaType = null;
            }
            return companion.create(file, mediaType);
        }

        public final RequestBody create(byte[] bArr, MediaType mediaType, int i7) {
            AbstractC2326h.m5099e("<this>", bArr);
            return create$default(this, bArr, mediaType, i7, 0, 4, (Object) null);
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, MediaType mediaType, byte[] bArr, int i7, int i8, int i9, Object obj) {
            if ((i9 & 4) != 0) {
                i7 = 0;
            }
            if ((i9 & 8) != 0) {
                i8 = bArr.length;
            }
            return companion.create(mediaType, bArr, i7, i8);
        }

        public final RequestBody create(String str, MediaType mediaType) {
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
            byte[] bytes = str.getBytes(charset);
            AbstractC2326h.m5098d("this as java.lang.String).getBytes(charset)", bytes);
            return create(bytes, mediaType, 0, bytes.length);
        }

        public final RequestBody create(final C1823n c1823n, final MediaType mediaType) {
            AbstractC2326h.m5099e("<this>", c1823n);
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$1
                @Override // okhttp3.RequestBody
                public long contentLength() {
                    return c1823n.mo4120c();
                }

                @Override // okhttp3.RequestBody
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.RequestBody
                public void writeTo(InterfaceC1821l interfaceC1821l) {
                    AbstractC2326h.m5099e("sink", interfaceC1821l);
                    interfaceC1821l.mo4156d(c1823n);
                }
            };
        }

        public final RequestBody create(final byte[] bArr, final MediaType mediaType, final int i7, final int i8) {
            AbstractC2326h.m5099e("<this>", bArr);
            Util.checkOffsetAndCount(bArr.length, i7, i8);
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$2
                @Override // okhttp3.RequestBody
                public long contentLength() {
                    return i8;
                }

                @Override // okhttp3.RequestBody
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.RequestBody
                public void writeTo(InterfaceC1821l interfaceC1821l) {
                    AbstractC2326h.m5099e("sink", interfaceC1821l);
                    interfaceC1821l.write(bArr, i7, i8);
                }
            };
        }

        public final RequestBody create(final File file, final MediaType mediaType) {
            AbstractC2326h.m5099e("<this>", file);
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$asRequestBody$1
                @Override // okhttp3.RequestBody
                public long contentLength() {
                    return file.length();
                }

                @Override // okhttp3.RequestBody
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.RequestBody
                public void writeTo(InterfaceC1821l interfaceC1821l) throws IOException {
                    AbstractC2326h.m5099e("sink", interfaceC1821l);
                    File file2 = file;
                    Logger logger = AbstractC1830u.f7741a;
                    AbstractC2326h.m5099e("<this>", file2);
                    C1812f c1812f = new C1812f(new FileInputStream(file2), C1817h0.NONE);
                    try {
                        interfaceC1821l.mo4171s(c1812f);
                        c1812f.close();
                    } finally {
                    }
                }
            };
        }

        public final RequestBody create(MediaType mediaType, String str) {
            AbstractC2326h.m5099e("content", str);
            return create(str, mediaType);
        }

        public final RequestBody create(MediaType mediaType, C1823n c1823n) {
            AbstractC2326h.m5099e("content", c1823n);
            return create(c1823n, mediaType);
        }

        public final RequestBody create(MediaType mediaType, byte[] bArr, int i7, int i8) {
            AbstractC2326h.m5099e("content", bArr);
            return create(bArr, mediaType, i7, i8);
        }

        public final RequestBody create(MediaType mediaType, File file) {
            AbstractC2326h.m5099e("file", file);
            return create(file, mediaType);
        }
    }

    public static final RequestBody create(File file, MediaType mediaType) {
        return Companion.create(file, mediaType);
    }

    public long contentLength() {
        return -1L;
    }

    public abstract MediaType contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(InterfaceC1821l interfaceC1821l);

    public static final RequestBody create(String str, MediaType mediaType) {
        return Companion.create(str, mediaType);
    }

    public static final RequestBody create(MediaType mediaType, File file) {
        return Companion.create(mediaType, file);
    }

    public static final RequestBody create(MediaType mediaType, String str) {
        return Companion.create(mediaType, str);
    }

    public static final RequestBody create(MediaType mediaType, C1823n c1823n) {
        return Companion.create(mediaType, c1823n);
    }

    public static final RequestBody create(MediaType mediaType, byte[] bArr) {
        return Companion.create(mediaType, bArr);
    }

    public static final RequestBody create(MediaType mediaType, byte[] bArr, int i7) {
        return Companion.create(mediaType, bArr, i7);
    }

    public static final RequestBody create(MediaType mediaType, byte[] bArr, int i7, int i8) {
        return Companion.create(mediaType, bArr, i7, i8);
    }

    public static final RequestBody create(C1823n c1823n, MediaType mediaType) {
        return Companion.create(c1823n, mediaType);
    }

    public static final RequestBody create(byte[] bArr) {
        return Companion.create(bArr);
    }

    public static final RequestBody create(byte[] bArr, MediaType mediaType) {
        return Companion.create(bArr, mediaType);
    }

    public static final RequestBody create(byte[] bArr, MediaType mediaType, int i7) {
        return Companion.create(bArr, mediaType, i7);
    }

    public static final RequestBody create(byte[] bArr, MediaType mediaType, int i7, int i8) {
        return Companion.create(bArr, mediaType, i7, i8);
    }
}
