package p045f4;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import p001a0.C0001a;
import p040f.C0786n0;
import p056h.C0888a;
import p062h5.C0950j;
import p090l2.AbstractC1351a;
import p138r4.C1770f;
import p160u4.AbstractC2007a;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f4.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C0829b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f5161a;

    /* renamed from: b */
    public final /* synthetic */ Object f5162b;

    public /* synthetic */ C0829b(int i7, Object obj) {
        this.f5161a = i7;
        this.f5162b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f5161a) {
            case 0:
                C0831d c0831d = (C0831d) this.f5162b;
                c0831d.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c0831d.f5174j.setAlpha((int) (255.0f * fFloatValue));
                c0831d.f5188x = fFloatValue;
                break;
            case 1:
                C0950j c0950j = (C0950j) this.f5162b;
                c0950j.getClass();
                c0950j.f5457d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                ((View) ((C0786n0) ((C0001a) this.f5162b).f9d).f4934d.getParent()).invalidate();
                break;
            case 3:
                ((ClippableRoundedCornerLayout) this.f5162b).m1972a(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                ((DrawerLayout) this.f5162b).setScrimColor(AbstractC1351a.m3329e(-1728053248, AbstractC2156a.m4805c(AbstractC2007a.f7999a, valueAnimator.getAnimatedFraction(), 0)));
                break;
            case 5:
                C0888a c0888a = (C0888a) this.f5162b;
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (c0888a.f5325i != fFloatValue2) {
                    c0888a.f5325i = fFloatValue2;
                    c0888a.invalidateSelf();
                    break;
                }
                break;
            default:
                ((C1770f) this.f5162b).m4095a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }

    public /* synthetic */ C0829b(C0001a c0001a, View view) {
        this.f5161a = 2;
        this.f5162b = c0001a;
    }
}
