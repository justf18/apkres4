package p054g5;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import p138r4.AbstractC1769e0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g5.e */
/* loaded from: classes.dex */
public final class C0872e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f5289a;

    /* renamed from: b */
    public final View f5290b;

    /* renamed from: c */
    public final View f5291c;

    /* renamed from: d */
    public final Object f5292d;

    public C0872e(ActionMenuView actionMenuView, ActionMenuView actionMenuView2) {
        this.f5289a = 1;
        this.f5290b = actionMenuView;
        this.f5291c = actionMenuView2;
        this.f5292d = new float[2];
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f5289a) {
            case 0:
                ((C0873f) this.f5292d).m2554c(this.f5290b, this.f5291c, valueAnimator.getAnimatedFraction());
                break;
            default:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float[] fArr = (float[]) this.f5292d;
                AbstractC1769e0.m4080a(fFloatValue, fArr);
                View view = this.f5290b;
                if (view != null) {
                    view.setAlpha(fArr[0]);
                }
                View view2 = this.f5291c;
                if (view2 != null) {
                    view2.setAlpha(fArr[1]);
                    break;
                }
                break;
        }
    }

    public C0872e(C0873f c0873f, View view, View view2) {
        this.f5289a = 0;
        this.f5292d = c0873f;
        this.f5290b = view;
        this.f5291c = view2;
    }
}
