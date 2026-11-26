package p178x3;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x3.f */
/* loaded from: classes.dex */
public final class C2161f {

    /* renamed from: a */
    public long f8740a;

    /* renamed from: c */
    public TimeInterpolator f8742c = null;

    /* renamed from: d */
    public int f8743d = 0;

    /* renamed from: e */
    public int f8744e = 1;

    /* renamed from: b */
    public long f8741b = 150;

    public C2161f(long j7) {
        this.f8740a = j7;
    }

    /* renamed from: a */
    public final void m4815a(Animator animator) {
        animator.setStartDelay(this.f8740a);
        animator.setDuration(this.f8741b);
        animator.setInterpolator(m4816b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f8743d);
            valueAnimator.setRepeatMode(this.f8744e);
        }
    }

    /* renamed from: b */
    public final TimeInterpolator m4816b() {
        TimeInterpolator timeInterpolator = this.f8742c;
        return timeInterpolator != null ? timeInterpolator : AbstractC2156a.f8731b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2161f)) {
            return false;
        }
        C2161f c2161f = (C2161f) obj;
        if (this.f8740a == c2161f.f8740a && this.f8741b == c2161f.f8741b && this.f8743d == c2161f.f8743d && this.f8744e == c2161f.f8744e) {
            return m4816b().getClass().equals(c2161f.m4816b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j7 = this.f8740a;
        long j8 = this.f8741b;
        return ((((m4816b().getClass().hashCode() + (((((int) (j7 ^ (j7 >>> 32))) * 31) + ((int) ((j8 >>> 32) ^ j8))) * 31)) * 31) + this.f8743d) * 31) + this.f8744e;
    }

    public final String toString() {
        return "\n" + C2161f.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f8740a + " duration: " + this.f8741b + " interpolator: " + m4816b().getClass() + " repeatCount: " + this.f8743d + " repeatMode: " + this.f8744e + "}\n";
    }
}
