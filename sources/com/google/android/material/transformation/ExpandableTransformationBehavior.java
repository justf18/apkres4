package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import p005a4.C0047a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* renamed from: d */
    public AnimatorSet f3978d;

    public ExpandableTransformationBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: w */
    public void mo2074w(View view, View view2, boolean z6, boolean z7) {
        AnimatorSet animatorSet = this.f3978d;
        boolean z8 = animatorSet != null;
        if (z8) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetMo2075x = mo2075x(view, view2, z6, z8);
        this.f3978d = animatorSetMo2075x;
        animatorSetMo2075x.addListener(new C0047a(5, this));
        this.f3978d.start();
        if (z7) {
            return;
        }
        this.f3978d.end();
    }

    /* renamed from: x */
    public abstract AnimatorSet mo2075x(View view, View view2, boolean z6, boolean z7);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
