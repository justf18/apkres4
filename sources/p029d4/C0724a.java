package p029d4;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p015b5.C0529j;
import p030d5.AbstractC0731c;
import p078j5.C1134b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d4.a */
/* loaded from: classes.dex */
public final class C0724a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f4629a;

    /* renamed from: b */
    public final /* synthetic */ Object f4630b;

    public /* synthetic */ C0724a(int i7, Object obj) {
        this.f4629a = i7;
        this.f4630b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i7 = this.f4629a;
        int i8 = 0;
        Object obj = this.f4630b;
        switch (i7) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C0529j c0529j = ((BottomSheetBehavior) obj).f3230k;
                if (c0529j != null) {
                    c0529j.m1759n(fFloatValue);
                    break;
                }
                break;
            case 1:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                AbstractC0731c abstractC0731c = (AbstractC0731c) obj;
                ArrayList arrayList = abstractC0731c.f4691m;
                int size = arrayList.size();
                while (i8 < size) {
                    Object obj2 = arrayList.get(i8);
                    i8++;
                    C1134b c1134b = (C1134b) obj2;
                    c1134b.f5902O = 1.2f;
                    c1134b.f5900M = fFloatValue2;
                    c1134b.f5901N = fFloatValue2;
                    c1134b.f5903P = AbstractC2156a.m4804b(0.0f, 1.0f, 0.19f, 1.0f, fFloatValue2);
                    c1134b.invalidateSelf();
                }
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1889h0.m4280k(abstractC0731c);
                break;
            case 2:
                ((TabLayout) obj).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            case 3:
                ((TextInputLayout) obj).f3929w0.m4075p(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                ((View) obj).invalidate();
                break;
            case 5:
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) obj;
                textView.setScaleX(fFloatValue3);
                textView.setScaleY(fFloatValue3);
                break;
            default:
                ((CollapsingToolbarLayout) obj).setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}
