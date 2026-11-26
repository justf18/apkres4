package p012b2;

import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.p */
/* loaded from: classes.dex */
public final class RunnableC0491p implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f2741c;

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f2742d;

    public /* synthetic */ RunnableC0491p(ViewGroup viewGroup, int i7) {
        this.f2741c = i7;
        this.f2742d = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2741c) {
            case 0:
                this.f2742d.setNestedScrollingEnabled(true);
                break;
            default:
                ((MotionLayout) this.f2742d).f1127y0.m1684a();
                break;
        }
    }
}
