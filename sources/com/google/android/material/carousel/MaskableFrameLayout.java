package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.compose.p008ui.platform.C0127e2;
import p015b5.AbstractC0518b0;
import p015b5.C0522d0;
import p015b5.C0524e0;
import p015b5.C0535p;
import p015b5.InterfaceC0516a0;
import p053g4.InterfaceC0865j;
import p053g4.InterfaceC0867l;
import p101m5.AbstractC1445k;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MaskableFrameLayout extends FrameLayout implements InterfaceC0865j, InterfaceC0516a0 {

    /* renamed from: h */
    public static final /* synthetic */ int f3304h = 0;

    /* renamed from: c */
    public float f3305c;

    /* renamed from: d */
    public final RectF f3306d;

    /* renamed from: e */
    public C0535p f3307e;

    /* renamed from: f */
    public final AbstractC0518b0 f3308f;

    /* renamed from: g */
    public Boolean f3309g;

    public MaskableFrameLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m1921a() {
        if (this.f3305c != -1.0f) {
            float fM4804b = AbstractC2156a.m4804b(0.0f, getWidth() / 2.0f, 0.0f, 1.0f, this.f3305c);
            setMaskRectF(new RectF(fM4804b, 0.0f, getWidth() - fM4804b, getHeight()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AbstractC0518b0 abstractC0518b0 = this.f3308f;
        Path path = abstractC0518b0.f2892e;
        if (!abstractC0518b0.mo1736b() || path.isEmpty()) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        RectF rectF = this.f3306d;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public RectF getMaskRectF() {
        return this.f3306d;
    }

    @Deprecated
    public float getMaskXPercentage() {
        return this.f3305c;
    }

    public C0535p getShapeAppearanceModel() {
        return this.f3307e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.f3309g;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            AbstractC0518b0 abstractC0518b0 = this.f3308f;
            if (zBooleanValue != abstractC0518b0.f2888a) {
                abstractC0518b0.f2888a = zBooleanValue;
                abstractC0518b0.mo1735a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AbstractC0518b0 abstractC0518b0 = this.f3308f;
        this.f3309g = Boolean.valueOf(abstractC0518b0.f2888a);
        if (true != abstractC0518b0.f2888a) {
            abstractC0518b0.f2888a = true;
            abstractC0518b0.mo1735a(this);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        if (this.f3305c != -1.0f) {
            m1921a();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF = this.f3306d;
        if (rectF.isEmpty() || motionEvent.getAction() != 0 || rectF.contains(motionEvent.getX(), motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setForceCompatClipping(boolean z6) {
        AbstractC0518b0 abstractC0518b0 = this.f3308f;
        if (z6 != abstractC0518b0.f2888a) {
            abstractC0518b0.f2888a = z6;
            abstractC0518b0.mo1735a(this);
        }
    }

    @Override // p053g4.InterfaceC0865j
    public void setMaskRectF(RectF rectF) {
        RectF rectF2 = this.f3306d;
        rectF2.set(rectF);
        AbstractC0518b0 abstractC0518b0 = this.f3308f;
        abstractC0518b0.f2891d = rectF2;
        abstractC0518b0.m1737c();
        abstractC0518b0.mo1735a(this);
    }

    @Deprecated
    public void setMaskXPercentage(float f7) {
        float fM3514m = AbstractC1445k.m3514m(f7, 0.0f, 1.0f);
        if (this.f3305c != fM3514m) {
            this.f3305c = fM3514m;
            m1921a();
        }
    }

    @Override // p015b5.InterfaceC0516a0
    public void setShapeAppearanceModel(C0535p c0535p) {
        C0535p c0535pM1777h = c0535p.m1777h(new C0127e2(1));
        this.f3307e = c0535pM1777h;
        AbstractC0518b0 abstractC0518b0 = this.f3308f;
        abstractC0518b0.f2890c = c0535pM1777h;
        abstractC0518b0.m1737c();
        abstractC0518b0.mo1735a(this);
    }

    public MaskableFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaskableFrameLayout(Context context, AttributeSet attributeSet, int i7) {
        AbstractC0518b0 c0522d0;
        super(context, attributeSet, i7);
        this.f3305c = -1.0f;
        this.f3306d = new RectF();
        if (Build.VERSION.SDK_INT >= 33) {
            c0522d0 = new C0524e0(this);
        } else {
            c0522d0 = new C0522d0(this);
        }
        this.f3308f = c0522d0;
        this.f3309g = null;
        setShapeAppearanceModel(C0535p.m1773d(context, attributeSet, i7, 0).m1768a());
    }

    public void setOnMaskChangedListener(InterfaceC0867l interfaceC0867l) {
    }
}
