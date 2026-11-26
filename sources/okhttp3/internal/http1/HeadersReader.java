package okhttp3.internal.http1;

import okhttp3.Headers;
import p140r6.InterfaceC1822m;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class HeadersReader {
    public static final Companion Companion = new Companion(null);
    private static final int HEADER_LIMIT = 262144;
    private long headerLimit;
    private final InterfaceC1822m source;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        private Companion() {
        }
    }

    public HeadersReader(InterfaceC1822m interfaceC1822m) {
        AbstractC2326h.m5099e("source", interfaceC1822m);
        this.source = interfaceC1822m;
        this.headerLimit = 262144L;
    }

    public final InterfaceC1822m getSource() {
        return this.source;
    }

    public final Headers readHeaders() {
        Headers.Builder builder = new Headers.Builder();
        while (true) {
            String line = readLine();
            if (line.length() == 0) {
                return builder.build();
            }
            builder.addLenient$okhttp(line);
        }
    }

    public final String readLine() {
        String strMo4174v = this.source.mo4174v(this.headerLimit);
        this.headerLimit -= strMo4174v.length();
        return strMo4174v;
    }
}
