package p151t2;

import android.os.Build;
import android.view.animation.Interpolator;
import p100m4.AbstractC1434a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.q1 */
/* loaded from: classes.dex */
public final class C1919q1 {

    /* renamed from: a */
    public AbstractC1916p1 f7851a;

    public C1919q1(int i7, Interpolator interpolator, long j7) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f7851a = new C1913o1(AbstractC1434a.m3446j(i7, interpolator, j7));
        } else {
            this.f7851a = new C1907m1(i7, interpolator, j7);
        }
    }
}
