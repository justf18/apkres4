package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.sekolah.cbt.R;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p173w3.AbstractC2085a;
import p174w4.AbstractC2089d;
import p174w4.C2090e;
import p174w4.C2092g;
import p174w4.C2093h;
import p174w4.C2095j;
import p174w4.C2100o;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class CircularProgressIndicator extends BaseProgressIndicator<C2093h> {
    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: a */
    public final AbstractC2089d mo1996a(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        C2093h c2093h = new C2093h(context, attributeSet, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_inset_medium);
        AbstractC1769e0.m4082c(context, attributeSet, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        int[] iArr = AbstractC2085a.f8277l;
        AbstractC1769e0.m4083d(context, attributeSet, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        c2093h.f8322g = Math.max(AbstractC1593j.m3794x(context, typedArrayObtainStyledAttributes, 2, dimensionPixelSize), c2093h.f8297a * 2);
        c2093h.f8323h = AbstractC1593j.m3794x(context, typedArrayObtainStyledAttributes, 1, dimensionPixelSize2);
        c2093h.f8324i = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return c2093h;
    }

    public int getIndicatorDirection() {
        return ((C2093h) this.f3673c).f8324i;
    }

    public int getIndicatorInset() {
        return ((C2093h) this.f3673c).f8323h;
    }

    public int getIndicatorSize() {
        return ((C2093h) this.f3673c).f8322g;
    }

    public void setIndicatorDirection(int i7) {
        ((C2093h) this.f3673c).f8324i = i7;
        invalidate();
    }

    public void setIndicatorInset(int i7) {
        AbstractC2089d abstractC2089d = this.f3673c;
        if (((C2093h) abstractC2089d).f8323h != i7) {
            ((C2093h) abstractC2089d).f8323h = i7;
            invalidate();
        }
    }

    public void setIndicatorSize(int i7) {
        int iMax = Math.max(i7, getTrackThickness() * 2);
        AbstractC2089d abstractC2089d = this.f3673c;
        if (((C2093h) abstractC2089d).f8322g != iMax) {
            ((C2093h) abstractC2089d).f8322g = iMax;
            ((C2093h) abstractC2089d).getClass();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i7) {
        super.setTrackThickness(i7);
        ((C2093h) this.f3673c).getClass();
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        Context context2 = getContext();
        C2093h c2093h = (C2093h) this.f3673c;
        setIndeterminateDrawable(new C2100o(context2, c2093h, new C2090e(c2093h), new C2092g(c2093h)));
        setProgressDrawable(new C2095j(getContext(), c2093h, new C2090e(c2093h)));
    }
}
