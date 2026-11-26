package p138r4;

import android.animation.TimeInterpolator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.x */
/* loaded from: classes.dex */
public final class C1792x implements TimeInterpolator {

    /* renamed from: a */
    public final TimeInterpolator f7679a;

    public C1792x(TimeInterpolator timeInterpolator) {
        this.f7679a = timeInterpolator;
    }

    /* renamed from: a */
    public static TimeInterpolator m4099a(boolean z6, TimeInterpolator timeInterpolator) {
        return z6 ? timeInterpolator : new C1792x(timeInterpolator);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f7) {
        return 1.0f - this.f7679a.getInterpolation(f7);
    }
}
