package p045f4;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.card.MaterialCardView;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p015b5.C0523e;
import p015b5.C0529j;
import p015b5.C0532m;
import p015b5.C0533n;
import p015b5.C0535p;
import p098m2.AbstractC1428b;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f4.d */
/* loaded from: classes.dex */
public final class C0831d {

    /* renamed from: y */
    public static final double f5163y = Math.cos(Math.toRadians(45.0d));

    /* renamed from: z */
    public static final ColorDrawable f5164z;

    /* renamed from: a */
    public final MaterialCardView f5165a;

    /* renamed from: c */
    public final C0529j f5167c;

    /* renamed from: d */
    public final C0529j f5168d;

    /* renamed from: e */
    public int f5169e;

    /* renamed from: f */
    public int f5170f;

    /* renamed from: g */
    public int f5171g;

    /* renamed from: h */
    public int f5172h;

    /* renamed from: i */
    public Drawable f5173i;

    /* renamed from: j */
    public Drawable f5174j;

    /* renamed from: k */
    public ColorStateList f5175k;

    /* renamed from: l */
    public ColorStateList f5176l;

    /* renamed from: m */
    public C0535p f5177m;

    /* renamed from: n */
    public ColorStateList f5178n;

    /* renamed from: o */
    public RippleDrawable f5179o;

    /* renamed from: p */
    public LayerDrawable f5180p;

    /* renamed from: q */
    public C0529j f5181q;

    /* renamed from: s */
    public boolean f5183s;

    /* renamed from: t */
    public ValueAnimator f5184t;

    /* renamed from: u */
    public final TimeInterpolator f5185u;

    /* renamed from: v */
    public final int f5186v;

    /* renamed from: w */
    public final int f5187w;

    /* renamed from: b */
    public final Rect f5166b = new Rect();

    /* renamed from: r */
    public boolean f5182r = false;

    /* renamed from: x */
    public float f5188x = 0.0f;

    static {
        f5164z = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public C0831d(MaterialCardView materialCardView, AttributeSet attributeSet, int i7) {
        this.f5165a = materialCardView;
        C0529j c0529j = new C0529j(materialCardView.getContext(), attributeSet, i7, R.style.Widget_MaterialComponents_CardView);
        this.f5167c = c0529j;
        c0529j.m1756k(materialCardView.getContext());
        c0529j.m1761p();
        C0533n c0533nM1776g = c0529j.f2921c.f2902a.m1776g();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, AbstractC2085a.f8271h, i7, R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            c0533nM1776g.m1769b(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
        }
        this.f5168d = new C0529j();
        m2451h(c0533nM1776g.m1768a());
        this.f5185u = AbstractC1593j.m3772f0(materialCardView.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC2156a.f8730a);
        this.f5186v = AbstractC1593j.m3771e0(materialCardView.getContext(), R.attr.motionDurationShort2, 300);
        this.f5187w = AbstractC1593j.m3771e0(materialCardView.getContext(), R.attr.motionDurationShort1, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public static float m2444b(AbstractC0000a abstractC0000a, float f7) {
        if (abstractC0000a instanceof C0532m) {
            return (float) ((1.0d - f5163y) * f7);
        }
        if (abstractC0000a instanceof C0523e) {
            return f7 / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: a */
    public final float m2445a() {
        AbstractC0000a abstractC0000a = this.f5177m.f2960a;
        C0529j c0529j = this.f5167c;
        return Math.max(Math.max(m2444b(abstractC0000a, c0529j.m1754i()), m2444b(this.f5177m.f2961b, c0529j.f2921c.f2902a.f2965f.mo1734a(c0529j.m1752g()))), Math.max(m2444b(this.f5177m.f2962c, c0529j.f2921c.f2902a.f2966g.mo1734a(c0529j.m1752g())), m2444b(this.f5177m.f2963d, c0529j.f2921c.f2902a.f2967h.mo1734a(c0529j.m1752g()))));
    }

    /* renamed from: c */
    public final LayerDrawable m2446c() {
        if (this.f5179o == null) {
            this.f5181q = new C0529j(this.f5177m);
            this.f5179o = new RippleDrawable(this.f5175k, null, this.f5181q);
        }
        if (this.f5180p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f5179o, this.f5168d, this.f5174j});
            this.f5180p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.f5180p;
    }

    /* renamed from: d */
    public final C0830c m2447d(Drawable drawable) {
        int iCeil;
        int i7;
        if (this.f5165a.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((r0.getMaxCardElevation() * 1.5f) + (m2452i() ? m2445a() : 0.0f));
            iCeil = (int) Math.ceil(r0.getMaxCardElevation() + (m2452i() ? m2445a() : 0.0f));
            i7 = iCeil2;
        } else {
            iCeil = 0;
            i7 = 0;
        }
        return new C0830c(drawable, iCeil, i7, iCeil, i7);
    }

    /* renamed from: e */
    public final void m2448e(int i7, int i8) {
        int iCeil;
        int iCeil2;
        int i9;
        int i10;
        if (this.f5180p != null) {
            MaterialCardView materialCardView = this.f5165a;
            if (materialCardView.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((materialCardView.getMaxCardElevation() * 1.5f) + (m2452i() ? m2445a() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() + (m2452i() ? m2445a() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i11 = this.f5171g;
            int i12 = (i11 & 8388613) == 8388613 ? ((i7 - this.f5169e) - this.f5170f) - iCeil2 : this.f5169e;
            int i13 = (i11 & 80) == 80 ? this.f5169e : ((i8 - this.f5169e) - this.f5170f) - iCeil;
            int i14 = (i11 & 8388613) == 8388613 ? this.f5169e : ((i7 - this.f5169e) - this.f5170f) - iCeil2;
            int i15 = (i11 & 80) == 80 ? ((i8 - this.f5169e) - this.f5170f) - iCeil : this.f5169e;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1893i0.m4298d(materialCardView) == 1) {
                i10 = i14;
                i9 = i12;
            } else {
                i9 = i14;
                i10 = i12;
            }
            this.f5180p.setLayerInset(2, i10, i15, i9, i13);
        }
    }

    /* renamed from: f */
    public final void m2449f(boolean z6, boolean z7) {
        Drawable drawable = this.f5174j;
        if (drawable != null) {
            if (!z7) {
                drawable.setAlpha(z6 ? 255 : 0);
                this.f5188x = z6 ? 1.0f : 0.0f;
                return;
            }
            float f7 = z6 ? 1.0f : 0.0f;
            float f8 = z6 ? 1.0f - this.f5188x : this.f5188x;
            ValueAnimator valueAnimator = this.f5184t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f5184t = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f5188x, f7);
            this.f5184t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new C0829b(0, this));
            this.f5184t.setInterpolator(this.f5185u);
            this.f5184t.setDuration((long) ((z6 ? this.f5186v : this.f5187w) * f8));
            this.f5184t.start();
        }
    }

    /* renamed from: g */
    public final void m2450g(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f5174j = drawableMutate;
            AbstractC1428b.m3424h(drawableMutate, this.f5176l);
            m2449f(this.f5165a.f3288l, false);
        } else {
            this.f5174j = f5164z;
        }
        LayerDrawable layerDrawable = this.f5180p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.f5174j);
        }
    }

    /* renamed from: h */
    public final void m2451h(C0535p c0535p) {
        this.f5177m = c0535p;
        C0529j c0529j = this.f5167c;
        c0529j.setShapeAppearanceModel(c0535p);
        c0529j.f2943y = !c0529j.f2921c.f2902a.m1775f(c0529j.m1752g());
        C0529j c0529j2 = this.f5168d;
        if (c0529j2 != null) {
            c0529j2.setShapeAppearanceModel(c0535p);
        }
        C0529j c0529j3 = this.f5181q;
        if (c0529j3 != null) {
            c0529j3.setShapeAppearanceModel(c0535p);
        }
    }

    /* renamed from: i */
    public final boolean m2452i() {
        MaterialCardView materialCardView = this.f5165a;
        if (!materialCardView.getPreventCornerOverlap()) {
            return false;
        }
        C0529j c0529j = this.f5167c;
        return c0529j.f2921c.f2902a.m1775f(c0529j.m1752g()) && materialCardView.getUseCompatPadding();
    }

    /* renamed from: j */
    public final boolean m2453j() {
        View view = this.f5165a;
        if (view.isClickable()) {
            return true;
        }
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    /* renamed from: k */
    public final void m2454k() {
        Drawable drawable = this.f5173i;
        Drawable drawableM2446c = m2453j() ? m2446c() : this.f5168d;
        this.f5173i = drawableM2446c;
        if (drawable != drawableM2446c) {
            MaterialCardView materialCardView = this.f5165a;
            if (materialCardView.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable) materialCardView.getForeground()).setDrawable(drawableM2446c);
            } else {
                materialCardView.setForeground(m2447d(drawableM2446c));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2455l() {
        /*
            r6 = this;
            com.google.android.material.card.MaterialCardView r0 = r6.f5165a
            boolean r1 = r0.getPreventCornerOverlap()
            r2 = 0
            if (r1 == 0) goto L1a
            b5.j r1 = r6.f5167c
            b5.i r3 = r1.f2921c
            b5.p r3 = r3.f2902a
            android.graphics.RectF r1 = r1.m1752g()
            boolean r1 = r3.m1775f(r1)
            if (r1 != 0) goto L1a
            goto L20
        L1a:
            boolean r1 = r6.m2452i()
            if (r1 == 0) goto L25
        L20:
            float r1 = r6.m2445a()
            goto L26
        L25:
            r1 = r2
        L26:
            boolean r3 = r0.getPreventCornerOverlap()
            if (r3 == 0) goto L3e
            boolean r3 = r0.getUseCompatPadding()
            if (r3 == 0) goto L3e
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = p045f4.C0831d.f5163y
            double r2 = r2 - r4
            float r4 = r0.getCardViewRadius()
            double r4 = (double) r4
            double r2 = r2 * r4
            float r2 = (float) r2
        L3e:
            float r1 = r1 - r2
            int r1 = (int) r1
            android.graphics.Rect r2 = r6.f5166b
            int r3 = r2.left
            int r3 = r3 + r1
            int r4 = r2.top
            int r4 = r4 + r1
            int r5 = r2.right
            int r5 = r5 + r1
            int r2 = r2.bottom
            int r2 = r2 + r1
            r0.m1894g(r3, r4, r5, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p045f4.C0831d.m2455l():void");
    }

    /* renamed from: m */
    public final void m2456m() {
        boolean z6 = this.f5182r;
        MaterialCardView materialCardView = this.f5165a;
        if (!z6) {
            materialCardView.setBackgroundInternal(m2447d(this.f5167c));
        }
        materialCardView.setForeground(m2447d(this.f5173i));
    }
}
