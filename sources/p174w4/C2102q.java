package p174w4;

import android.animation.ObjectAnimator;
import java.util.Arrays;
import p005a4.C0047a;
import p048g.AbstractC0836a;
import p068i3.C1006a;
import p087l.C1329w2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.q */
/* loaded from: classes.dex */
public final class C2102q extends AbstractC2099n {

    /* renamed from: j */
    public static final C1329w2 f8355j = new C1329w2(Float.class, "animationFraction", 15);

    /* renamed from: d */
    public ObjectAnimator f8356d;

    /* renamed from: e */
    public final C1006a f8357e;

    /* renamed from: f */
    public final C2105t f8358f;

    /* renamed from: g */
    public int f8359g;

    /* renamed from: h */
    public boolean f8360h;

    /* renamed from: i */
    public float f8361i;

    public C2102q(C2105t c2105t) {
        super(3);
        this.f8359g = 1;
        this.f8358f = c2105t;
        this.f8357e = new C1006a(1);
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: a */
    public final void mo4649a() {
        ObjectAnimator objectAnimator = this.f8356d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: b */
    public final void mo4650b() {
        this.f8360h = true;
        this.f8359g = 1;
        Arrays.fill(this.f8348c, AbstractC0836a.m2499m(this.f8358f.f8299c[0], this.f8346a.f8343l));
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: e */
    public final void mo4653e() {
        if (this.f8356d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f8355j, 0.0f, 1.0f);
            this.f8356d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.f8356d.setInterpolator(null);
            this.f8356d.setRepeatCount(-1);
            this.f8356d.addListener(new C0047a(13, this));
        }
        this.f8360h = true;
        this.f8359g = 1;
        Arrays.fill(this.f8348c, AbstractC0836a.m2499m(this.f8358f.f8299c[0], this.f8346a.f8343l));
        this.f8356d.start();
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: d */
    public final void mo4652d() {
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: f */
    public final void mo4654f() {
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: c */
    public final void mo4651c(C2088c c2088c) {
    }
}
