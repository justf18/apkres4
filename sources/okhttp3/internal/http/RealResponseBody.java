package okhttp3.internal.http;

import okhttp3.MediaType;
import okhttp3.ResponseBody;
import p140r6.InterfaceC1822m;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class RealResponseBody extends ResponseBody {
    private final long contentLength;
    private final String contentTypeString;
    private final InterfaceC1822m source;

    public RealResponseBody(String str, long j7, InterfaceC1822m interfaceC1822m) {
        AbstractC2326h.m5099e("source", interfaceC1822m);
        this.contentTypeString = str;
        this.contentLength = j7;
        this.source = interfaceC1822m;
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return this.contentLength;
    }

    @Override // okhttp3.ResponseBody
    public MediaType contentType() {
        String str = this.contentTypeString;
        if (str != null) {
            return MediaType.Companion.parse(str);
        }
        return null;
    }

    @Override // okhttp3.ResponseBody
    public InterfaceC1822m source() {
        return this.source;
    }
}
