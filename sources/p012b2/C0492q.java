package p012b2;

import androidx.constraintlayout.motion.widget.MotionLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.q */
/* loaded from: classes.dex */
public final class C0492q extends AbstractInterpolatorC0490o {

    /* renamed from: a */
    public float f2743a = 0.0f;

    /* renamed from: b */
    public float f2744b = 0.0f;

    /* renamed from: c */
    public float f2745c;

    /* renamed from: d */
    public final /* synthetic */ MotionLayout f2746d;

    public C0492q(MotionLayout motionLayout) {
        this.f2746d = motionLayout;
    }

    @Override // p012b2.AbstractInterpolatorC0490o
    /* renamed from: a */
    public final float mo112a() {
        return this.f2746d.f1124x;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f7) {
        float f8 = this.f2743a;
        MotionLayout motionLayout = this.f2746d;
        if (f8 > 0.0f) {
            float f9 = this.f2745c;
            if (f8 / f9 < f7) {
                f7 = f8 / f9;
            }
            motionLayout.f1124x = f8 - (f9 * f7);
            return ((f8 * f7) - (((f9 * f7) * f7) / 2.0f)) + this.f2744b;
        }
        float f10 = this.f2745c;
        if ((-f8) / f10 < f7) {
            f7 = (-f8) / f10;
        }
        motionLayout.f1124x = (f10 * f7) + f8;
        return (((f10 * f7) * f7) / 2.0f) + (f8 * f7) + this.f2744b;
    }
}
