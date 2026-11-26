package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p134r.C1732b;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p151t2.C1879e2;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* renamed from: c */
    public Drawable f3554c;

    /* renamed from: d */
    public Rect f3555d;

    /* renamed from: e */
    public final Rect f3556e;

    /* renamed from: f */
    public boolean f3557f;

    /* renamed from: g */
    public boolean f3558g;

    /* renamed from: h */
    public boolean f3559h;

    /* renamed from: i */
    public boolean f3560i;

    public ScrimInsetsFrameLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f3555d == null || this.f3554c == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        boolean z6 = this.f3557f;
        Rect rect = this.f3556e;
        if (z6) {
            rect.set(0, 0, width, this.f3555d.top);
            this.f3554c.setBounds(rect);
            this.f3554c.draw(canvas);
        }
        if (this.f3558g) {
            rect.set(0, height - this.f3555d.bottom, width, height);
            this.f3554c.setBounds(rect);
            this.f3554c.draw(canvas);
        }
        if (this.f3559h) {
            Rect rect2 = this.f3555d;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f3554c.setBounds(rect);
            this.f3554c.draw(canvas);
        }
        if (this.f3560i) {
            Rect rect3 = this.f3555d;
            rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
            this.f3554c.setBounds(rect);
            this.f3554c.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f3554c;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f3554c;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z6) {
        this.f3558g = z6;
    }

    public void setDrawLeftInsetForeground(boolean z6) {
        this.f3559h = z6;
    }

    public void setDrawRightInsetForeground(boolean z6) {
        this.f3560i = z6;
    }

    public void setDrawTopInsetForeground(boolean z6) {
        this.f3557f = z6;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f3554c = drawable;
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3556e = new Rect();
        this.f3557f = true;
        this.f3558g = true;
        this.f3559h = true;
        this.f3560i = true;
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context, attributeSet, AbstractC2085a.f8249S, i7, R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f3554c = typedArrayM4092m.getDrawable(0);
        typedArrayM4092m.recycle();
        setWillNotDraw(true);
        C1732b c1732b = new C1732b(3, this);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1909n0.m4358u(this, c1732b);
    }

    /* renamed from: e */
    public void mo1973e(C1879e2 c1879e2) {
    }
}
