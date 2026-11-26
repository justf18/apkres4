package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import p085k5.C1201d;
import p121p1.AbstractC1593j;
import p178x3.C2161f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@Deprecated
/* loaded from: classes.dex */
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* renamed from: e */
    public final C2161f f3985e;

    /* renamed from: f */
    public final C2161f f3986f;

    public FabTransformationScrimBehavior() {
        this.f3985e = new C2161f(75L);
        this.f3986f = new C2161f(0L);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, p043f2.AbstractC0818b
    /* renamed from: f */
    public final boolean mo1822f(View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: v */
    public final boolean mo1834v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* renamed from: x */
    public final AnimatorSet mo2075x(View view, View view2, boolean z6, boolean z7) {
        ObjectAnimator objectAnimatorOfFloat;
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        C2161f c2161f = z6 ? this.f3985e : this.f3986f;
        if (z6) {
            if (!z7) {
                view2.setAlpha(0.0f);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 0.0f);
        }
        c2161f.m4815a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        AnimatorSet animatorSet = new AnimatorSet();
        AbstractC1593j.m3765Y(animatorSet, arrayList);
        animatorSet.addListener(new C1201d(view2, z6));
        return animatorSet;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3985e = new C2161f(75L);
        this.f3986f = new C2161f(0L);
    }
}
