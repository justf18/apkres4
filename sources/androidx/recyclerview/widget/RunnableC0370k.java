package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.k */
/* loaded from: classes.dex */
public final class RunnableC0370k implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f2035c;

    /* renamed from: d */
    public final /* synthetic */ Object f2036d;

    public /* synthetic */ RunnableC0370k(int i7, Object obj) {
        this.f2035c = i7;
        this.f2036d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f2035c;
        Object obj = this.f2036d;
        switch (i7) {
            case 0:
                C0382o c0382o = (C0382o) obj;
                ValueAnimator valueAnimator = c0382o.f2107z;
                int i8 = c0382o.f2080A;
                if (i8 == 1) {
                    valueAnimator.cancel();
                } else if (i8 != 2) {
                }
                c0382o.f2080A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                break;
            default:
                ((StaggeredGridLayoutManager) obj).m1195A0();
                break;
        }
    }
}
