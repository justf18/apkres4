package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.n */
/* loaded from: classes.dex */
public final class C0379n implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ C0382o f2070a;

    public C0379n(C0382o c0382o) {
        this.f2070a = c0382o;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        C0382o c0382o = this.f2070a;
        c0382o.f2084c.setAlpha(iFloatValue);
        c0382o.f2085d.setAlpha(iFloatValue);
        c0382o.f2100s.invalidate();
    }
}
