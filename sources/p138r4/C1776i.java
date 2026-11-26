package p138r4;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.compose.p008ui.platform.C0127e2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.i */
/* loaded from: classes.dex */
public final class C1776i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final C0127e2 f7632a;

    /* renamed from: b */
    public final View[] f7633b;

    public C1776i(C0127e2 c0127e2, View... viewArr) {
        this.f7632a = c0127e2;
        this.f7633b = viewArr;
    }

    /* renamed from: a */
    public static C1776i m4096a(View... viewArr) {
        return new C1776i(new C0127e2(7), viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (View view : this.f7633b) {
            switch (this.f7632a.f760a) {
                case 6:
                    view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                case 7:
                    view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                case 8:
                    Float f7 = (Float) valueAnimator.getAnimatedValue();
                    view.setScaleX(f7.floatValue());
                    view.setScaleY(f7.floatValue());
                    break;
                default:
                    view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
            }
        }
    }
}
