package androidx.compose.p008ui.platform;

import android.os.Looper;
import android.view.Choreographer;
import java.util.Random;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.w0 */
/* loaded from: classes.dex */
public final class C0200w0 extends ThreadLocal {

    /* renamed from: a */
    public final /* synthetic */ int f940a;

    public /* synthetic */ C0200w0(int i7) {
        this.f940a = i7;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f940a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    throw new IllegalStateException("no Looper on this thread");
                }
                C0208y0 c0208y0 = new C0208y0(choreographer, AbstractC1593j.m3780m(looperMyLooper));
                return AbstractC1593j.m3766Z(c0208y0, c0208y0.f969n);
            default:
                return new Random();
        }
    }
}
