package com.google.android.material.circularreveal.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.android.material.card.MaterialCardView;
import p012b2.C0482g0;
import p077j4.C1131e;
import p077j4.InterfaceC1132f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class CircularRevealCardView extends MaterialCardView implements InterfaceC1132f {

    /* renamed from: q */
    public final C0482g0 f3366q;

    public CircularRevealCardView(Context context) {
        this(context, null);
    }

    @Override // p077j4.InterfaceC1132f
    /* renamed from: c */
    public final void mo1932c() {
        this.f3366q.getClass();
    }

    @Override // p077j4.InterfaceC1132f
    /* renamed from: d */
    public final void mo1933d(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        C0482g0 c0482g0 = this.f3366q;
        if (c0482g0 != null) {
            c0482g0.m1653c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // p077j4.InterfaceC1132f
    /* renamed from: e */
    public final void mo1934e() {
        this.f3366q.getClass();
    }

    @Override // p077j4.InterfaceC1132f
    /* renamed from: f */
    public final boolean mo1935f() {
        return super.isOpaque();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.f3366q.f2678f;
    }

    @Override // p077j4.InterfaceC1132f
    public int getCircularRevealScrimColor() {
        return ((Paint) this.f3366q.f2676d).getColor();
    }

    @Override // p077j4.InterfaceC1132f
    public C1131e getRevealInfo() {
        return this.f3366q.m1654d();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        C0482g0 c0482g0 = this.f3366q;
        return c0482g0 != null ? c0482g0.m1655e() : super.isOpaque();
    }

    @Override // p077j4.InterfaceC1132f
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f3366q.m1657g(drawable);
    }

    @Override // p077j4.InterfaceC1132f
    public void setCircularRevealScrimColor(int i7) {
        this.f3366q.m1658h(i7);
    }

    @Override // p077j4.InterfaceC1132f
    public void setRevealInfo(C1131e c1131e) {
        this.f3366q.m1659i(c1131e);
    }

    public CircularRevealCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3366q = new C0482g0(this);
    }
}
