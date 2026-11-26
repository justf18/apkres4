package okhttp3;

import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import p140r6.C1820k;
import p140r6.InterfaceC1821l;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class FormBody extends RequestBody {
    private final List<String> encodedNames;
    private final List<String> encodedValues;
    public static final Companion Companion = new Companion(null);
    private static final MediaType CONTENT_TYPE = MediaType.Companion.get("application/x-www-form-urlencoded");

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Builder {
        private final Charset charset;
        private final List<String> names;
        private final List<String> values;

        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final Builder add(String str, String str2) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", str2);
            List<String> list = this.names;
            HttpUrl.Companion companion = HttpUrl.Companion;
            list.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.FORM_ENCODE_SET, false, false, true, false, this.charset, 91, null));
            this.values.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, str2, 0, 0, HttpUrl.FORM_ENCODE_SET, false, false, true, false, this.charset, 91, null));
            return this;
        }

        public final Builder addEncoded(String str, String str2) {
            AbstractC2326h.m5099e("name", str);
            AbstractC2326h.m5099e("value", str2);
            List<String> list = this.names;
            HttpUrl.Companion companion = HttpUrl.Companion;
            list.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.FORM_ENCODE_SET, true, false, true, false, this.charset, 83, null));
            this.values.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, str2, 0, 0, HttpUrl.FORM_ENCODE_SET, true, false, true, false, this.charset, 83, null));
            return this;
        }

        public final FormBody build() {
            return new FormBody(this.names, this.values);
        }

        public Builder(Charset charset) {
            this.charset = charset;
            this.names = new ArrayList();
            this.values = new ArrayList();
        }

        public /* synthetic */ Builder(Charset charset, int i7, AbstractC2323e abstractC2323e) {
            this((i7 & 1) != 0 ? null : charset);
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

    public FormBody(List<String> list, List<String> list2) {
        AbstractC2326h.m5099e("encodedNames", list);
        AbstractC2326h.m5099e("encodedValues", list2);
        this.encodedNames = Util.toImmutableList(list);
        this.encodedValues = Util.toImmutableList(list2);
    }

    private final long writeOrCountBytes(InterfaceC1821l interfaceC1821l, boolean z6) throws EOFException {
        C1820k c1820kMo4153a;
        if (z6) {
            c1820kMo4153a = new C1820k();
        } else {
            AbstractC2326h.m5096b(interfaceC1821l);
            c1820kMo4153a = interfaceC1821l.mo4153a();
        }
        int size = this.encodedNames.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (i7 > 0) {
                c1820kMo4153a.m4143K(38);
            }
            c1820kMo4153a.m4151S(this.encodedNames.get(i7));
            c1820kMo4153a.m4143K(61);
            c1820kMo4153a.m4151S(this.encodedValues.get(i7));
        }
        if (!z6) {
            return 0L;
        }
        long j7 = c1820kMo4153a.f7723d;
        c1820kMo4153a.m4154b();
        return j7;
    }

    /* renamed from: -deprecated_size, reason: not valid java name */
    public final int m5164deprecated_size() {
        return size();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return writeOrCountBytes(null, true);
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return CONTENT_TYPE;
    }

    public final String encodedName(int i7) {
        return this.encodedNames.get(i7);
    }

    public final String encodedValue(int i7) {
        return this.encodedValues.get(i7);
    }

    public final String name(int i7) {
        return HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, encodedName(i7), 0, 0, true, 3, null);
    }

    public final int size() {
        return this.encodedNames.size();
    }

    public final String value(int i7) {
        return HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, encodedValue(i7), 0, 0, true, 3, null);
    }

    @Override // okhttp3.RequestBody
    public void writeTo(InterfaceC1821l interfaceC1821l) throws EOFException {
        AbstractC2326h.m5099e("sink", interfaceC1821l);
        writeOrCountBytes(interfaceC1821l, false);
    }
}
