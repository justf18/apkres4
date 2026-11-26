package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p174w4.AbstractC2089d;
import p174w4.AbstractC2099n;
import p174w4.C2095j;
import p174w4.C2100o;
import p174w4.C2101p;
import p174w4.C2102q;
import p174w4.C2104s;
import p174w4.C2105t;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class LinearProgressIndicator extends BaseProgressIndicator<C2105t> {
    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: a */
    public final AbstractC2089d mo1996a(Context context, AttributeSet attributeSet) {
        C2105t c2105t = new C2105t(context, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        AbstractC1769e0.m4082c(context, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        int[] iArr = AbstractC2085a.f8289x;
        AbstractC1769e0.m4083d(context, attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        c2105t.f8375g = typedArrayObtainStyledAttributes.getInt(0, 1);
        c2105t.f8376h = typedArrayObtainStyledAttributes.getInt(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        c2105t.mo4641a();
        c2105t.f8377i = c2105t.f8376h == 1;
        return c2105t;
    }

    public int getIndeterminateAnimationType() {
        return ((C2105t) this.f3673c).f8375g;
    }

    public int getIndicatorDirection() {
        return ((C2105t) this.f3673c).f8376h;
    }

    @Override // android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        AbstractC2089d abstractC2089d = this.f3673c;
        C2105t c2105t = (C2105t) abstractC2089d;
        boolean z7 = true;
        if (((C2105t) abstractC2089d).f8376h != 1) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if ((AbstractC1893i0.m4298d(this) != 1 || ((C2105t) abstractC2089d).f8376h != 2) && (AbstractC1893i0.m4298d(this) != 0 || ((C2105t) abstractC2089d).f8376h != 3)) {
                z7 = false;
            }
        }
        c2105t.f8377i = z7;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i7, int i8, int i9, int i10) {
        int paddingRight = i7 - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i8 - (getPaddingBottom() + getPaddingTop());
        C2100o indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        C2095j progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i7) {
        AbstractC2089d abstractC2089d = this.f3673c;
        if (((C2105t) abstractC2089d).f8375g == i7) {
            return;
        }
        if (m1997b() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        ((C2105t) abstractC2089d).f8375g = i7;
        ((C2105t) abstractC2089d).mo4641a();
        if (i7 == 0) {
            C2100o indeterminateDrawable = getIndeterminateDrawable();
            C2102q c2102q = new C2102q((C2105t) abstractC2089d);
            indeterminateDrawable.f8350o = c2102q;
            c2102q.f8346a = indeterminateDrawable;
        } else {
            C2100o indeterminateDrawable2 = getIndeterminateDrawable();
            C2104s c2104s = new C2104s(getContext(), (C2105t) abstractC2089d);
            indeterminateDrawable2.f8350o = c2104s;
            c2104s.f8346a = indeterminateDrawable2;
        }
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((C2105t) this.f3673c).mo4641a();
    }

    public void setIndicatorDirection(int i7) {
        AbstractC2089d abstractC2089d = this.f3673c;
        ((C2105t) abstractC2089d).f8376h = i7;
        C2105t c2105t = (C2105t) abstractC2089d;
        boolean z6 = true;
        if (i7 != 1) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if ((AbstractC1893i0.m4298d(this) != 1 || ((C2105t) abstractC2089d).f8376h != 2) && (AbstractC1893i0.m4298d(this) != 0 || i7 != 3)) {
                z6 = false;
            }
        }
        c2105t.f8377i = z6;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setProgressCompat(int i7, boolean z6) {
        AbstractC2089d abstractC2089d = this.f3673c;
        if (abstractC2089d != null && ((C2105t) abstractC2089d).f8375g == 0 && isIndeterminate()) {
            return;
        }
        super.setProgressCompat(i7, z6);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i7) {
        super.setTrackCornerRadius(i7);
        ((C2105t) this.f3673c).mo4641a();
        invalidate();
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i7) {
        AbstractC2099n c2104s;
        super(context, attributeSet, i7, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        Context context2 = getContext();
        C2105t c2105t = (C2105t) this.f3673c;
        C2101p c2101p = new C2101p(c2105t);
        if (c2105t.f8375g == 0) {
            c2104s = new C2102q(c2105t);
        } else {
            c2104s = new C2104s(context2, c2105t);
        }
        setIndeterminateDrawable(new C2100o(context2, c2105t, c2101p, c2104s));
        setProgressDrawable(new C2095j(getContext(), c2105t, new C2101p(c2105t)));
    }
}
