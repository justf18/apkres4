package okhttp3.internal.http2;

import p091l3.C1372i;
import p140r6.C1823n;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Header {
    public static final Companion Companion = new Companion(null);
    public static final C1823n PSEUDO_PREFIX;
    public static final C1823n RESPONSE_STATUS;
    public static final String RESPONSE_STATUS_UTF8 = ":status";
    public static final C1823n TARGET_AUTHORITY;
    public static final String TARGET_AUTHORITY_UTF8 = ":authority";
    public static final C1823n TARGET_METHOD;
    public static final String TARGET_METHOD_UTF8 = ":method";
    public static final C1823n TARGET_PATH;
    public static final String TARGET_PATH_UTF8 = ":path";
    public static final C1823n TARGET_SCHEME;
    public static final String TARGET_SCHEME_UTF8 = ":scheme";
    public final int hpackSize;
    public final C1823n name;
    public final C1823n value;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        private Companion() {
        }
    }

    static {
        C1823n c1823n = C1823n.f7724f;
        PSEUDO_PREFIX = C1372i.m3379e(":");
        RESPONSE_STATUS = C1372i.m3379e(RESPONSE_STATUS_UTF8);
        TARGET_METHOD = C1372i.m3379e(TARGET_METHOD_UTF8);
        TARGET_PATH = C1372i.m3379e(TARGET_PATH_UTF8);
        TARGET_SCHEME = C1372i.m3379e(TARGET_SCHEME_UTF8);
        TARGET_AUTHORITY = C1372i.m3379e(TARGET_AUTHORITY_UTF8);
    }

    public Header(C1823n c1823n, C1823n c1823n2) {
        AbstractC2326h.m5099e("name", c1823n);
        AbstractC2326h.m5099e("value", c1823n2);
        this.name = c1823n;
        this.value = c1823n2;
        this.hpackSize = c1823n2.mo4120c() + c1823n.mo4120c() + 32;
    }

    public static /* synthetic */ Header copy$default(Header header, C1823n c1823n, C1823n c1823n2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            c1823n = header.name;
        }
        if ((i7 & 2) != 0) {
            c1823n2 = header.value;
        }
        return header.copy(c1823n, c1823n2);
    }

    public final C1823n component1() {
        return this.name;
    }

    public final C1823n component2() {
        return this.value;
    }

    public final Header copy(C1823n c1823n, C1823n c1823n2) {
        AbstractC2326h.m5099e("name", c1823n);
        AbstractC2326h.m5099e("value", c1823n2);
        return new Header(c1823n, c1823n2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return AbstractC2326h.m5095a(this.name, header.name) && AbstractC2326h.m5095a(this.value, header.value);
    }

    public int hashCode() {
        return this.value.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        return this.name.m4179j() + ": " + this.value.m4179j();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(String str, String str2) {
        this(C1372i.m3379e(str), C1372i.m3379e(str2));
        AbstractC2326h.m5099e("name", str);
        AbstractC2326h.m5099e("value", str2);
        C1823n c1823n = C1823n.f7724f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(C1823n c1823n, String str) {
        this(c1823n, C1372i.m3379e(str));
        AbstractC2326h.m5099e("name", c1823n);
        AbstractC2326h.m5099e("value", str);
        C1823n c1823n2 = C1823n.f7724f;
    }
}
