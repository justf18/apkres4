package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.RunnableC0064d;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p015b5.C0529j;
import p015b5.C0531l;
import p015b5.C0533n;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.timepicker.e */
/* loaded from: classes.dex */
public abstract class AbstractC0610e extends ConstraintLayout {

    /* renamed from: u */
    public final RunnableC0064d f3971u;

    /* renamed from: v */
    public int f3972v;

    /* renamed from: w */
    public final C0529j f3973w;

    public AbstractC0610e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        C0529j c0529j = new C0529j();
        this.f3973w = c0529j;
        C0531l c0531l = new C0531l(0.5f);
        C0533n c0533nM1776g = c0529j.f2921c.f2902a.m1776g();
        c0533nM1776g.f2951e = c0531l;
        c0533nM1776g.f2952f = c0531l;
        c0533nM1776g.f2953g = c0531l;
        c0533nM1776g.f2954h = c0531l;
        c0529j.setShapeAppearanceModel(c0533nM1776g.m1768a());
        this.f3973w.m1758m(ColorStateList.valueOf(-1));
        C0529j c0529j2 = this.f3973w;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4286q(this, c0529j2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8247Q, R.attr.materialClockStyle, 0);
        this.f3972v = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f3971u = new RunnableC0064d(9, this);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i7, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            view.setId(AbstractC1893i0.m4295a());
        }
        Handler handler = getHandler();
        if (handler != null) {
            RunnableC0064d runnableC0064d = this.f3971u;
            handler.removeCallbacks(runnableC0064d);
            handler.post(runnableC0064d);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        mo2069p();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            RunnableC0064d runnableC0064d = this.f3971u;
            handler.removeCallbacks(runnableC0064d);
            handler.post(runnableC0064d);
        }
    }

    /* renamed from: p */
    public abstract void mo2069p();

    @Override // android.view.View
    public final void setBackgroundColor(int i7) {
        this.f3973w.m1758m(ColorStateList.valueOf(i7));
    }
}
