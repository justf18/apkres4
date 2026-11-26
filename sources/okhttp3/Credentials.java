package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import p140r6.C1823n;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Credentials {
    public static final Credentials INSTANCE = new Credentials();

    private Credentials() {
    }

    public static final String basic(String str, String str2) {
        AbstractC2326h.m5099e("username", str);
        AbstractC2326h.m5099e("password", str2);
        return basic$default(str, str2, null, 4, null);
    }

    public static /* synthetic */ String basic$default(String str, String str2, Charset charset, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            charset = StandardCharsets.ISO_8859_1;
            AbstractC2326h.m5098d("ISO_8859_1", charset);
        }
        return basic(str, str2, charset);
    }

    public static final String basic(String str, String str2, Charset charset) {
        AbstractC2326h.m5099e("username", str);
        AbstractC2326h.m5099e("password", str2);
        AbstractC2326h.m5099e("charset", charset);
        String str3 = str + ':' + str2;
        C1823n c1823n = C1823n.f7724f;
        AbstractC2326h.m5099e("<this>", str3);
        byte[] bytes = str3.getBytes(charset);
        AbstractC2326h.m5098d("this as java.lang.String).getBytes(charset)", bytes);
        return "Basic " + new C1823n(bytes).mo4118a();
    }
}
