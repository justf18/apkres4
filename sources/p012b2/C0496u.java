package p012b2;

import androidx.constraintlayout.motion.widget.MotionLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.u */
/* loaded from: classes.dex */
public final class C0496u {

    /* renamed from: a */
    public float f2770a = Float.NaN;

    /* renamed from: b */
    public float f2771b = Float.NaN;

    /* renamed from: c */
    public int f2772c = -1;

    /* renamed from: d */
    public int f2773d = -1;

    /* renamed from: e */
    public final /* synthetic */ MotionLayout f2774e;

    public C0496u(MotionLayout motionLayout) {
        this.f2774e = motionLayout;
    }

    /* renamed from: a */
    public final void m1684a() {
        int i7 = this.f2772c;
        MotionLayout motionLayout = this.f2774e;
        if (i7 != -1 || this.f2773d != -1) {
            if (i7 == -1) {
                motionLayout.m695D(this.f2773d);
            } else {
                int i8 = this.f2773d;
                if (i8 == -1) {
                    motionLayout.setState(i7, -1, -1);
                } else {
                    motionLayout.setTransition(i7, i8);
                }
            }
            motionLayout.setState(EnumC0498w.f2776d);
        }
        if (Float.isNaN(this.f2771b)) {
            if (Float.isNaN(this.f2770a)) {
                return;
            }
            motionLayout.setProgress(this.f2770a);
        } else {
            motionLayout.setProgress(this.f2770a, this.f2771b);
            this.f2770a = Float.NaN;
            this.f2771b = Float.NaN;
            this.f2772c = -1;
            this.f2773d = -1;
        }
    }
}
