package okhttp3.internal.http2;

import java.util.List;
import p140r6.InterfaceC1822m;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public interface PushObserver {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final PushObserver CANCEL = new Companion.PushObserverCancel();

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
        public static final class PushObserverCancel implements PushObserver {
            @Override // okhttp3.internal.http2.PushObserver
            public boolean onData(int i7, InterfaceC1822m interfaceC1822m, int i8, boolean z6) {
                AbstractC2326h.m5099e("source", interfaceC1822m);
                interfaceC1822m.skip(i8);
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onHeaders(int i7, List<Header> list, boolean z6) {
                AbstractC2326h.m5099e("responseHeaders", list);
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onRequest(int i7, List<Header> list) {
                AbstractC2326h.m5099e("requestHeaders", list);
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public void onReset(int i7, ErrorCode errorCode) {
                AbstractC2326h.m5099e("errorCode", errorCode);
            }
        }

        private Companion() {
        }
    }

    boolean onData(int i7, InterfaceC1822m interfaceC1822m, int i8, boolean z6);

    boolean onHeaders(int i7, List<Header> list, boolean z6);

    boolean onRequest(int i7, List<Header> list);

    void onReset(int i7, ErrorCode errorCode);
}
