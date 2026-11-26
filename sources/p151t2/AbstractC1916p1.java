package p151t2;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.p1 */
/* loaded from: classes.dex */
public abstract class AbstractC1916p1 {

    /* renamed from: a */
    public final int f7847a;

    /* renamed from: b */
    public float f7848b;

    /* renamed from: c */
    public final Interpolator f7849c;

    /* renamed from: d */
    public final long f7850d;

    public AbstractC1916p1(int i7, Interpolator interpolator, long j7) {
        this.f7847a = i7;
        this.f7849c = interpolator;
        this.f7850d = j7;
    }

    /* renamed from: a */
    public long mo4369a() {
        return this.f7850d;
    }

    /* renamed from: b */
    public float mo4370b() {
        Interpolator interpolator = this.f7849c;
        return interpolator != null ? interpolator.getInterpolation(this.f7848b) : this.f7848b;
    }

    /* renamed from: c */
    public int mo4371c() {
        return this.f7847a;
    }

    /* renamed from: d */
    public void mo4372d(float f7) {
        this.f7848b = f7;
    }
}
