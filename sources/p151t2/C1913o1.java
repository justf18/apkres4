package p151t2;

import android.view.WindowInsetsAnimation;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.o1 */
/* loaded from: classes.dex */
public final class C1913o1 extends AbstractC1916p1 {

    /* renamed from: e */
    public final WindowInsetsAnimation f7843e;

    public C1913o1(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f7843e = windowInsetsAnimation;
    }

    @Override // p151t2.AbstractC1916p1
    /* renamed from: a */
    public final long mo4369a() {
        return this.f7843e.getDurationMillis();
    }

    @Override // p151t2.AbstractC1916p1
    /* renamed from: b */
    public final float mo4370b() {
        return this.f7843e.getInterpolatedFraction();
    }

    @Override // p151t2.AbstractC1916p1
    /* renamed from: c */
    public final int mo4371c() {
        return this.f7843e.getTypeMask();
    }

    @Override // p151t2.AbstractC1916p1
    /* renamed from: d */
    public final void mo4372d(float f7) {
        this.f7843e.setFraction(f7);
    }
}
