package androidx.compose.p008ui.platform;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import p048g.AbstractC0836a;
import p071i6.AbstractC1064q;
import p093l5.C1384g;
import p101m5.C1443i;
import p124p5.InterfaceC1639i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.y0 */
/* loaded from: classes.dex */
public final class C0208y0 extends AbstractC1064q {

    /* renamed from: o */
    public static final C1384g f958o = AbstractC0836a.m2472S(C0168o0.f841j);

    /* renamed from: p */
    public static final C0200w0 f959p = new C0200w0(0);

    /* renamed from: e */
    public final Choreographer f960e;

    /* renamed from: f */
    public final Handler f961f;

    /* renamed from: k */
    public boolean f966k;

    /* renamed from: l */
    public boolean f967l;

    /* renamed from: n */
    public final C0106a1 f969n;

    /* renamed from: g */
    public final Object f962g = new Object();

    /* renamed from: h */
    public final C1443i f963h = new C1443i();

    /* renamed from: i */
    public ArrayList f964i = new ArrayList();

    /* renamed from: j */
    public ArrayList f965j = new ArrayList();

    /* renamed from: m */
    public final ChoreographerFrameCallbackC0204x0 f968m = new ChoreographerFrameCallbackC0204x0(this);

    public C0208y0(Choreographer choreographer, Handler handler) {
        this.f960e = choreographer;
        this.f961f = handler;
        this.f969n = new C0106a1(choreographer, this);
    }

    /* renamed from: J */
    public static final void m664J(C0208y0 c0208y0) {
        Runnable runnable;
        boolean z6;
        do {
            synchronized (c0208y0.f962g) {
                C1443i c1443i = c0208y0.f963h;
                runnable = (Runnable) (c1443i.isEmpty() ? null : c1443i.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (c0208y0.f962g) {
                    C1443i c1443i2 = c0208y0.f963h;
                    runnable = (Runnable) (c1443i2.isEmpty() ? null : c1443i2.removeFirst());
                }
            }
            synchronized (c0208y0.f962g) {
                if (c0208y0.f963h.isEmpty()) {
                    z6 = false;
                    c0208y0.f966k = false;
                } else {
                    z6 = true;
                }
            }
        } while (z6);
    }

    @Override // p071i6.AbstractC1064q
    /* renamed from: H */
    public final void mo665H(InterfaceC1639i interfaceC1639i, Runnable runnable) {
        synchronized (this.f962g) {
            this.f963h.addLast(runnable);
            if (!this.f966k) {
                this.f966k = true;
                this.f961f.post(this.f968m);
                if (!this.f967l) {
                    this.f967l = true;
                    this.f960e.postFrameCallback(this.f968m);
                }
            }
        }
    }
}
