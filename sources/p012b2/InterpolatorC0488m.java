package p012b2;

import android.view.animation.Interpolator;
import p171w1.C2069e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.m */
/* loaded from: classes.dex */
public final class InterpolatorC0488m implements Interpolator {

    /* renamed from: a */
    public final /* synthetic */ int f2706a;

    /* renamed from: b */
    public final /* synthetic */ C2069e f2707b;

    public /* synthetic */ InterpolatorC0488m(C2069e c2069e, int i7) {
        this.f2706a = i7;
        this.f2707b = c2069e;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f7) {
        double dMo4622a;
        switch (this.f2706a) {
            case 0:
                dMo4622a = this.f2707b.mo4622a(f7);
                break;
            case 1:
                dMo4622a = this.f2707b.mo4622a(f7);
                break;
            default:
                dMo4622a = this.f2707b.mo4622a(f7);
                break;
        }
        return (float) dMo4622a;
    }
}
