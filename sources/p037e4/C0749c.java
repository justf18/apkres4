package p037e4;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p015b5.C0529j;
import p015b5.C0535p;
import p015b5.InterfaceC0516a0;
import p048g.AbstractC0836a;
import p098m2.AbstractC1428b;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p185y4.AbstractC2207a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: e4.c */
/* loaded from: classes.dex */
public final class C0749c {

    /* renamed from: a */
    public final MaterialButton f4789a;

    /* renamed from: b */
    public C0535p f4790b;

    /* renamed from: c */
    public int f4791c;

    /* renamed from: d */
    public int f4792d;

    /* renamed from: e */
    public int f4793e;

    /* renamed from: f */
    public int f4794f;

    /* renamed from: g */
    public int f4795g;

    /* renamed from: h */
    public int f4796h;

    /* renamed from: i */
    public PorterDuff.Mode f4797i;

    /* renamed from: j */
    public ColorStateList f4798j;

    /* renamed from: k */
    public ColorStateList f4799k;

    /* renamed from: l */
    public ColorStateList f4800l;

    /* renamed from: m */
    public C0529j f4801m;

    /* renamed from: q */
    public boolean f4805q;

    /* renamed from: s */
    public RippleDrawable f4807s;

    /* renamed from: t */
    public int f4808t;

    /* renamed from: n */
    public boolean f4802n = false;

    /* renamed from: o */
    public boolean f4803o = false;

    /* renamed from: p */
    public boolean f4804p = false;

    /* renamed from: r */
    public boolean f4806r = true;

    public C0749c(MaterialButton materialButton, C0535p c0535p) {
        this.f4789a = materialButton;
        this.f4790b = c0535p;
    }

    /* renamed from: a */
    public final InterfaceC0516a0 m2316a() {
        RippleDrawable rippleDrawable = this.f4807s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f4807s.getNumberOfLayers() > 2 ? (InterfaceC0516a0) this.f4807s.getDrawable(2) : (InterfaceC0516a0) this.f4807s.getDrawable(1);
    }

    /* renamed from: b */
    public final C0529j m2317b(boolean z6) {
        RippleDrawable rippleDrawable = this.f4807s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (C0529j) ((LayerDrawable) ((InsetDrawable) this.f4807s.getDrawable(0)).getDrawable()).getDrawable(!z6 ? 1 : 0);
    }

    /* renamed from: c */
    public final void m2318c(C0535p c0535p) {
        this.f4790b = c0535p;
        if (m2317b(false) != null) {
            m2317b(false).setShapeAppearanceModel(c0535p);
        }
        if (m2317b(true) != null) {
            m2317b(true).setShapeAppearanceModel(c0535p);
        }
        if (m2316a() != null) {
            m2316a().setShapeAppearanceModel(c0535p);
        }
    }

    /* renamed from: d */
    public final void m2319d(int i7, int i8) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        MaterialButton materialButton = this.f4789a;
        int iM4300f = AbstractC1893i0.m4300f(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int iM4299e = AbstractC1893i0.m4299e(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        int i9 = this.f4793e;
        int i10 = this.f4794f;
        this.f4794f = i8;
        this.f4793e = i7;
        if (!this.f4803o) {
            m2320e();
        }
        AbstractC1893i0.m4305k(materialButton, iM4300f, (paddingTop + i7) - i9, iM4299e, (paddingBottom + i8) - i10);
    }

    /* renamed from: e */
    public final void m2320e() {
        C0529j c0529j = new C0529j(this.f4790b);
        MaterialButton materialButton = this.f4789a;
        c0529j.m1756k(materialButton.getContext());
        AbstractC1428b.m3424h(c0529j, this.f4798j);
        PorterDuff.Mode mode = this.f4797i;
        if (mode != null) {
            AbstractC1428b.m3425i(c0529j, mode);
        }
        float f7 = this.f4796h;
        ColorStateList colorStateList = this.f4799k;
        c0529j.m1764s(f7);
        c0529j.m1763r(colorStateList);
        C0529j c0529j2 = new C0529j(this.f4790b);
        c0529j2.setTint(0);
        float f8 = this.f4796h;
        int iM2460E = this.f4802n ? AbstractC0836a.m2460E(R.attr.colorSurface, materialButton) : 0;
        c0529j2.m1764s(f8);
        c0529j2.m1763r(ColorStateList.valueOf(iM2460E));
        C0529j c0529j3 = new C0529j(this.f4790b);
        this.f4801m = c0529j3;
        AbstractC1428b.m3423g(c0529j3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(AbstractC2207a.m4884c(this.f4800l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{c0529j2, c0529j}), this.f4791c, this.f4793e, this.f4792d, this.f4794f), this.f4801m);
        this.f4807s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        C0529j c0529jM2317b = m2317b(false);
        if (c0529jM2317b != null) {
            c0529jM2317b.m1757l(this.f4808t);
            c0529jM2317b.setState(materialButton.getDrawableState());
        }
    }

    /* renamed from: f */
    public final void m2321f() {
        C0529j c0529jM2317b = m2317b(false);
        C0529j c0529jM2317b2 = m2317b(true);
        if (c0529jM2317b != null) {
            float f7 = this.f4796h;
            ColorStateList colorStateList = this.f4799k;
            c0529jM2317b.m1764s(f7);
            c0529jM2317b.m1763r(colorStateList);
            if (c0529jM2317b2 != null) {
                float f8 = this.f4796h;
                int iM2460E = this.f4802n ? AbstractC0836a.m2460E(R.attr.colorSurface, this.f4789a) : 0;
                c0529jM2317b2.m1764s(f8);
                c0529jM2317b2.m1763r(ColorStateList.valueOf(iM2460E));
            }
        }
    }
}
