package androidx.compose.p008ui.platform;

import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.x0 */
/* loaded from: classes.dex */
public final class ChoreographerFrameCallbackC0204x0 implements Choreographer.FrameCallback, Runnable {

    /* renamed from: c */
    public final /* synthetic */ C0208y0 f943c;

    public ChoreographerFrameCallbackC0204x0(C0208y0 c0208y0) {
        this.f943c = c0208y0;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j7) {
        this.f943c.f961f.removeCallbacks(this);
        C0208y0.m664J(this.f943c);
        C0208y0 c0208y0 = this.f943c;
        synchronized (c0208y0.f962g) {
            if (c0208y0.f967l) {
                c0208y0.f967l = false;
                ArrayList arrayList = c0208y0.f964i;
                c0208y0.f964i = c0208y0.f965j;
                c0208y0.f965j = arrayList;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((Choreographer.FrameCallback) arrayList.get(i7)).doFrame(j7);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0208y0.m664J(this.f943c);
        C0208y0 c0208y0 = this.f943c;
        synchronized (c0208y0.f962g) {
            if (c0208y0.f964i.isEmpty()) {
                c0208y0.f960e.removeFrameCallback(this);
                c0208y0.f967l = false;
            }
        }
    }
}
