package com.google.android.material.transformation;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import androidx.compose.p008ui.platform.C0170o2;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import p043f2.C0821e;
import p178x3.AbstractC2156a;
import p178x3.C2160e;
import p178x3.C2161f;
import p178x3.C2162g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: e */
    public final Rect f3979e;

    /* renamed from: f */
    public final RectF f3980f;

    /* renamed from: g */
    public final RectF f3981g;

    /* renamed from: h */
    public final int[] f3982h;

    /* renamed from: i */
    public float f3983i;

    /* renamed from: j */
    public float f3984j;

    public FabTransformationBehavior() {
        this.f3979e = new Rect();
        this.f3980f = new RectF();
        this.f3981g = new RectF();
        this.f3982h = new int[2];
    }

    /* renamed from: B */
    public static float m2076B(C0170o2 c0170o2, C2161f c2161f, float f7) {
        long j7 = c2161f.f8740a;
        long j8 = c2161f.f8741b;
        C2161f c2161fM4812f = ((C2160e) c0170o2.f862d).m4812f("expansion");
        return AbstractC2156a.m4803a(f7, 0.0f, c2161f.m4816b().getInterpolation((((c2161fM4812f.f8740a + c2161fM4812f.f8741b) + 17) - j7) / j8));
    }

    /* renamed from: y */
    public static Pair m2077y(float f7, float f8, boolean z6, C0170o2 c0170o2) {
        C2161f c2161fM4812f;
        C2161f c2161fM4812f2;
        if (f7 == 0.0f || f8 == 0.0f) {
            c2161fM4812f = ((C2160e) c0170o2.f862d).m4812f("translationXLinear");
            c2161fM4812f2 = ((C2160e) c0170o2.f862d).m4812f("translationYLinear");
        } else if ((!z6 || f8 >= 0.0f) && (z6 || f8 <= 0.0f)) {
            c2161fM4812f = ((C2160e) c0170o2.f862d).m4812f("translationXCurveDownwards");
            c2161fM4812f2 = ((C2160e) c0170o2.f862d).m4812f("translationYCurveDownwards");
        } else {
            c2161fM4812f = ((C2160e) c0170o2.f862d).m4812f("translationXCurveUpwards");
            c2161fM4812f2 = ((C2160e) c0170o2.f862d).m4812f("translationYCurveUpwards");
        }
        return new Pair(c2161fM4812f, c2161fM4812f2);
    }

    /* renamed from: A */
    public final float m2078A(View view, View view2, C2162g c2162g) {
        RectF rectF = this.f3980f;
        m2079C(view, rectF);
        rectF.offset(this.f3983i, this.f3984j);
        RectF rectF2 = this.f3981g;
        m2079C(view2, rectF2);
        c2162g.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    /* renamed from: C */
    public final void m2079C(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f3982h);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* renamed from: D */
    public abstract C0170o2 mo2080D(Context context, boolean z6);

    @Override // com.google.android.material.transformation.ExpandableBehavior, p043f2.AbstractC0818b
    /* renamed from: f */
    public final boolean mo1822f(View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: g */
    public final void mo1874g(C0821e c0821e) {
        if (c0821e.f5143h == 0) {
            c0821e.f5143h = 80;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0364  */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.animation.AnimatorSet mo2075x(android.view.View r28, android.view.View r29, boolean r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 974
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.transformation.FabTransformationBehavior.mo2075x(android.view.View, android.view.View, boolean, boolean):android.animation.AnimatorSet");
    }

    /* renamed from: z */
    public final float m2081z(View view, View view2, C2162g c2162g) {
        RectF rectF = this.f3980f;
        m2079C(view, rectF);
        rectF.offset(this.f3983i, this.f3984j);
        RectF rectF2 = this.f3981g;
        m2079C(view2, rectF2);
        c2162g.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3979e = new Rect();
        this.f3980f = new RectF();
        this.f3981g = new RectF();
        this.f3982h = new int[2];
    }
}
