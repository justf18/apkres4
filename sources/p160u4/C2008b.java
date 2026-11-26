package p160u4;

import android.animation.ValueAnimator;
import com.google.android.material.navigation.NavigationBarItemView;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u4.b */
/* loaded from: classes.dex */
public final class C2008b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ float f8000a;

    /* renamed from: b */
    public final /* synthetic */ NavigationBarItemView f8001b;

    public C2008b(NavigationBarItemView navigationBarItemView, float f7) {
        this.f8001b = navigationBarItemView;
        this.f8000a = f7;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int[] iArr = NavigationBarItemView.f3577I;
        this.f8001b.m1986e(fFloatValue, this.f8000a);
    }
}
