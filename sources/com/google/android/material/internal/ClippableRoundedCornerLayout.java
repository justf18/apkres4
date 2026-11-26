package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ClippableRoundedCornerLayout extends FrameLayout {

    /* renamed from: c */
    public Path f3530c;

    /* renamed from: d */
    public float f3531d;

    public ClippableRoundedCornerLayout(Context context) {
        super(context);
    }

    /* renamed from: a */
    public final void m1972a(float f7, float f8, float f9, float f10, float f11) {
        RectF rectF = new RectF(f7, f8, f9, f10);
        if (this.f3530c == null) {
            this.f3530c = new Path();
        }
        this.f3531d = f11;
        this.f3530c.reset();
        this.f3530c.addRoundRect(rectF, f11, f11, Path.Direction.CW);
        this.f3530c.close();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f3530c == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.f3530c);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public float getCornerRadius() {
        return this.f3531d;
    }

    public ClippableRoundedCornerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ClippableRoundedCornerLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
