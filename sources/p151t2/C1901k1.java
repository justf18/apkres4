package p151t2;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
import p090l2.C1353c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.k1 */
/* loaded from: classes.dex */
public final class C1901k1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ C1919q1 f7822a;

    /* renamed from: b */
    public final /* synthetic */ C1879e2 f7823b;

    /* renamed from: c */
    public final /* synthetic */ C1879e2 f7824c;

    /* renamed from: d */
    public final /* synthetic */ int f7825d;

    /* renamed from: e */
    public final /* synthetic */ View f7826e;

    public C1901k1(C1919q1 c1919q1, C1879e2 c1879e2, C1879e2 c1879e22, int i7, View view) {
        this.f7822a = c1919q1;
        this.f7823b = c1879e2;
        this.f7824c = c1879e22;
        this.f7825d = i7;
        this.f7826e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        C1919q1 c1919q1 = this.f7822a;
        AbstractC1916p1 abstractC1916p1 = c1919q1.f7851a;
        abstractC1916p1.mo4372d(animatedFraction);
        C1879e2 c1879e2 = this.f7823b;
        C1867b2 c1867b2 = c1879e2.f7805a;
        float fMo4370b = abstractC1916p1.mo4370b();
        PathInterpolator pathInterpolator = C1907m1.f7832e;
        int i7 = Build.VERSION.SDK_INT;
        AbstractC1934v1 c1931u1 = i7 >= 30 ? new C1931u1(c1879e2) : i7 >= 29 ? new C1928t1(c1879e2) : new C1925s1(c1879e2);
        for (int i8 = 1; i8 <= 256; i8 <<= 1) {
            if ((this.f7825d & i8) == 0) {
                c1931u1.mo4446c(i8, c1867b2.mo4215f(i8));
            } else {
                C1353c c1353cMo4215f = c1867b2.mo4215f(i8);
                C1353c c1353cMo4215f2 = this.f7824c.f7805a.mo4215f(i8);
                float f7 = 1.0f - fMo4370b;
                c1931u1.mo4446c(i8, C1879e2.m4253e(c1353cMo4215f, (int) (((c1353cMo4215f.f6529a - c1353cMo4215f2.f6529a) * f7) + 0.5d), (int) (((c1353cMo4215f.f6530b - c1353cMo4215f2.f6530b) * f7) + 0.5d), (int) (((c1353cMo4215f.f6531c - c1353cMo4215f2.f6531c) * f7) + 0.5d), (int) (((c1353cMo4215f.f6532d - c1353cMo4215f2.f6532d) * f7) + 0.5d)));
            }
        }
        C1907m1.m4334g(this.f7826e, c1931u1.mo4420b(), Collections.singletonList(c1919q1));
    }
}
