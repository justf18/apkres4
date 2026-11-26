package p069i4;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import okhttp3.HttpUrl;
import p001a0.C0001a;
import p015b5.C0528i;
import p015b5.C0529j;
import p015b5.C0533n;
import p015b5.C0535p;
import p015b5.C0537r;
import p048g.AbstractC0836a;
import p098m2.AbstractC1428b;
import p098m2.AbstractC1429c;
import p138r4.AbstractC1769e0;
import p138r4.C1763b0;
import p138r4.InterfaceC1761a0;
import p178x3.C2160e;
import p179x4.C2166d;
import p185y4.AbstractC2207a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i4.e */
/* loaded from: classes.dex */
public final class C1012e extends C0529j implements Drawable.Callback, InterfaceC1761a0 {

    /* renamed from: I0 */
    public static final int[] f5624I0 = {R.attr.state_enabled};

    /* renamed from: J0 */
    public static final ShapeDrawable f5625J0 = new ShapeDrawable(new OvalShape());

    /* renamed from: A */
    public ColorStateList f5626A;

    /* renamed from: A0 */
    public PorterDuff.Mode f5627A0;

    /* renamed from: B */
    public ColorStateList f5628B;

    /* renamed from: B0 */
    public int[] f5629B0;

    /* renamed from: C */
    public float f5630C;

    /* renamed from: C0 */
    public ColorStateList f5631C0;

    /* renamed from: D */
    public float f5632D;

    /* renamed from: D0 */
    public WeakReference f5633D0;

    /* renamed from: E */
    public ColorStateList f5634E;

    /* renamed from: E0 */
    public TextUtils.TruncateAt f5635E0;

    /* renamed from: F */
    public float f5636F;

    /* renamed from: F0 */
    public boolean f5637F0;

    /* renamed from: G */
    public ColorStateList f5638G;

    /* renamed from: G0 */
    public int f5639G0;

    /* renamed from: H */
    public CharSequence f5640H;

    /* renamed from: H0 */
    public boolean f5641H0;

    /* renamed from: I */
    public boolean f5642I;

    /* renamed from: J */
    public Drawable f5643J;

    /* renamed from: K */
    public ColorStateList f5644K;

    /* renamed from: L */
    public float f5645L;

    /* renamed from: M */
    public boolean f5646M;

    /* renamed from: N */
    public boolean f5647N;

    /* renamed from: O */
    public Drawable f5648O;

    /* renamed from: P */
    public RippleDrawable f5649P;

    /* renamed from: Q */
    public ColorStateList f5650Q;

    /* renamed from: R */
    public float f5651R;

    /* renamed from: S */
    public SpannableStringBuilder f5652S;

    /* renamed from: T */
    public boolean f5653T;

    /* renamed from: U */
    public boolean f5654U;

    /* renamed from: V */
    public Drawable f5655V;

    /* renamed from: W */
    public ColorStateList f5656W;

    /* renamed from: X */
    public C2160e f5657X;

    /* renamed from: Y */
    public C2160e f5658Y;

    /* renamed from: Z */
    public float f5659Z;

    /* renamed from: a0 */
    public float f5660a0;

    /* renamed from: b0 */
    public float f5661b0;

    /* renamed from: c0 */
    public float f5662c0;

    /* renamed from: d0 */
    public float f5663d0;

    /* renamed from: e0 */
    public float f5664e0;

    /* renamed from: f0 */
    public float f5665f0;

    /* renamed from: g0 */
    public float f5666g0;

    /* renamed from: h0 */
    public final Context f5667h0;

    /* renamed from: i0 */
    public final Paint f5668i0;

    /* renamed from: j0 */
    public final Paint.FontMetrics f5669j0;

    /* renamed from: k0 */
    public final RectF f5670k0;

    /* renamed from: l0 */
    public final PointF f5671l0;

    /* renamed from: m0 */
    public final Path f5672m0;

    /* renamed from: n0 */
    public final C1763b0 f5673n0;

    /* renamed from: o0 */
    public int f5674o0;

    /* renamed from: p0 */
    public int f5675p0;

    /* renamed from: q0 */
    public int f5676q0;

    /* renamed from: r0 */
    public int f5677r0;

    /* renamed from: s0 */
    public int f5678s0;

    /* renamed from: t0 */
    public int f5679t0;

    /* renamed from: u0 */
    public boolean f5680u0;

    /* renamed from: v0 */
    public int f5681v0;

    /* renamed from: w0 */
    public int f5682w0;

    /* renamed from: x0 */
    public ColorFilter f5683x0;

    /* renamed from: y0 */
    public PorterDuffColorFilter f5684y0;

    /* renamed from: z0 */
    public ColorStateList f5685z0;

    public C1012e(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_Chip_Action);
        this.f5632D = -1.0f;
        this.f5668i0 = new Paint(1);
        this.f5669j0 = new Paint.FontMetrics();
        this.f5670k0 = new RectF();
        this.f5671l0 = new PointF();
        this.f5672m0 = new Path();
        this.f5682w0 = 255;
        this.f5627A0 = PorterDuff.Mode.SRC_IN;
        this.f5633D0 = new WeakReference(null);
        m1756k(context);
        this.f5667h0 = context;
        C1763b0 c1763b0 = new C1763b0(this);
        this.f5673n0 = c1763b0;
        this.f5640H = HttpUrl.FRAGMENT_ENCODE_SET;
        c1763b0.f7540a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f5624I0;
        setState(iArr);
        if (!Arrays.equals(this.f5629B0, iArr)) {
            this.f5629B0 = iArr;
            if (m2835b0()) {
                m2812E(getState(), iArr);
            }
        }
        this.f5637F0 = true;
        f5625J0.setTint(-1);
    }

    /* renamed from: B */
    public static boolean m2807B(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: C */
    public static boolean m2808C(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: c0 */
    public static void m2809c0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* renamed from: A */
    public final float m2810A() {
        return this.f5641H0 ? m1754i() : this.f5632D;
    }

    /* renamed from: D */
    public final void m2811D() {
        InterfaceC1011d interfaceC1011d = (InterfaceC1011d) this.f5633D0.get();
        if (interfaceC1011d != null) {
            Chip chip = (Chip) interfaceC1011d;
            chip.m1925c(chip.f3349s);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m2812E(int[] r12, int[] r13) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p069i4.C1012e.m2812E(int[], int[]):boolean");
    }

    /* renamed from: F */
    public final void m2813F(boolean z6) {
        if (this.f5653T != z6) {
            this.f5653T = z6;
            float fM2838y = m2838y();
            if (!z6 && this.f5680u0) {
                this.f5680u0 = false;
            }
            float fM2838y2 = m2838y();
            invalidateSelf();
            if (fM2838y != fM2838y2) {
                m2811D();
            }
        }
    }

    /* renamed from: G */
    public final void m2814G(Drawable drawable) {
        if (this.f5655V != drawable) {
            float fM2838y = m2838y();
            this.f5655V = drawable;
            float fM2838y2 = m2838y();
            m2809c0(this.f5655V);
            m2836w(this.f5655V);
            invalidateSelf();
            if (fM2838y != fM2838y2) {
                m2811D();
            }
        }
    }

    /* renamed from: H */
    public final void m2815H(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f5656W != colorStateList) {
            this.f5656W = colorStateList;
            if (this.f5654U && (drawable = this.f5655V) != null && this.f5653T) {
                AbstractC1428b.m3424h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: I */
    public final void m2816I(boolean z6) {
        if (this.f5654U != z6) {
            boolean zM2833Z = m2833Z();
            this.f5654U = z6;
            boolean zM2833Z2 = m2833Z();
            if (zM2833Z != zM2833Z2) {
                if (zM2833Z2) {
                    m2836w(this.f5655V);
                } else {
                    m2809c0(this.f5655V);
                }
                invalidateSelf();
                m2811D();
            }
        }
    }

    /* renamed from: J */
    public final void m2817J(float f7) {
        if (this.f5632D != f7) {
            this.f5632D = f7;
            C0533n c0533nM1776g = this.f2921c.f2902a.m1776g();
            c0533nM1776g.m1769b(f7);
            setShapeAppearanceModel(c0533nM1776g.m1768a());
        }
    }

    /* renamed from: K */
    public final void m2818K(Drawable drawable) {
        Drawable drawable2 = this.f5643J;
        Drawable drawableM2493h0 = drawable2 != null ? AbstractC0836a.m2493h0(drawable2) : null;
        if (drawableM2493h0 != drawable) {
            float fM2838y = m2838y();
            this.f5643J = drawable != null ? drawable.mutate() : null;
            float fM2838y2 = m2838y();
            m2809c0(drawableM2493h0);
            if (m2834a0()) {
                m2836w(this.f5643J);
            }
            invalidateSelf();
            if (fM2838y != fM2838y2) {
                m2811D();
            }
        }
    }

    /* renamed from: L */
    public final void m2819L(float f7) {
        if (this.f5645L != f7) {
            float fM2838y = m2838y();
            this.f5645L = f7;
            float fM2838y2 = m2838y();
            invalidateSelf();
            if (fM2838y != fM2838y2) {
                m2811D();
            }
        }
    }

    /* renamed from: M */
    public final void m2820M(ColorStateList colorStateList) {
        this.f5646M = true;
        if (this.f5644K != colorStateList) {
            this.f5644K = colorStateList;
            if (m2834a0()) {
                AbstractC1428b.m3424h(this.f5643J, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: N */
    public final void m2821N(boolean z6) {
        if (this.f5642I != z6) {
            boolean zM2834a0 = m2834a0();
            this.f5642I = z6;
            boolean zM2834a02 = m2834a0();
            if (zM2834a0 != zM2834a02) {
                if (zM2834a02) {
                    m2836w(this.f5643J);
                } else {
                    m2809c0(this.f5643J);
                }
                invalidateSelf();
                m2811D();
            }
        }
    }

    /* renamed from: O */
    public final void m2822O(ColorStateList colorStateList) {
        if (this.f5634E != colorStateList) {
            this.f5634E = colorStateList;
            if (this.f5641H0) {
                m1763r(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: P */
    public final void m2823P(float f7) {
        if (this.f5636F != f7) {
            this.f5636F = f7;
            this.f5668i0.setStrokeWidth(f7);
            if (this.f5641H0) {
                m1764s(f7);
            }
            invalidateSelf();
        }
    }

    /* renamed from: Q */
    public final void m2824Q(Drawable drawable) {
        Drawable drawable2 = this.f5648O;
        Drawable drawableM2493h0 = drawable2 != null ? AbstractC0836a.m2493h0(drawable2) : null;
        if (drawableM2493h0 != drawable) {
            float fM2839z = m2839z();
            this.f5648O = drawable != null ? drawable.mutate() : null;
            this.f5649P = new RippleDrawable(AbstractC2207a.m4884c(this.f5638G), this.f5648O, f5625J0);
            float fM2839z2 = m2839z();
            m2809c0(drawableM2493h0);
            if (m2835b0()) {
                m2836w(this.f5648O);
            }
            invalidateSelf();
            if (fM2839z != fM2839z2) {
                m2811D();
            }
        }
    }

    /* renamed from: R */
    public final void m2825R(float f7) {
        if (this.f5665f0 != f7) {
            this.f5665f0 = f7;
            invalidateSelf();
            if (m2835b0()) {
                m2811D();
            }
        }
    }

    /* renamed from: S */
    public final void m2826S(float f7) {
        if (this.f5651R != f7) {
            this.f5651R = f7;
            invalidateSelf();
            if (m2835b0()) {
                m2811D();
            }
        }
    }

    /* renamed from: T */
    public final void m2827T(float f7) {
        if (this.f5664e0 != f7) {
            this.f5664e0 = f7;
            invalidateSelf();
            if (m2835b0()) {
                m2811D();
            }
        }
    }

    /* renamed from: U */
    public final void m2828U(ColorStateList colorStateList) {
        if (this.f5650Q != colorStateList) {
            this.f5650Q = colorStateList;
            if (m2835b0()) {
                AbstractC1428b.m3424h(this.f5648O, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: V */
    public final void m2829V(boolean z6) {
        if (this.f5647N != z6) {
            boolean zM2835b0 = m2835b0();
            this.f5647N = z6;
            boolean zM2835b02 = m2835b0();
            if (zM2835b0 != zM2835b02) {
                if (zM2835b02) {
                    m2836w(this.f5648O);
                } else {
                    m2809c0(this.f5648O);
                }
                invalidateSelf();
                m2811D();
            }
        }
    }

    /* renamed from: W */
    public final void m2830W(float f7) {
        if (this.f5661b0 != f7) {
            float fM2838y = m2838y();
            this.f5661b0 = f7;
            float fM2838y2 = m2838y();
            invalidateSelf();
            if (fM2838y != fM2838y2) {
                m2811D();
            }
        }
    }

    /* renamed from: X */
    public final void m2831X(float f7) {
        if (this.f5660a0 != f7) {
            float fM2838y = m2838y();
            this.f5660a0 = f7;
            float fM2838y2 = m2838y();
            invalidateSelf();
            if (fM2838y != fM2838y2) {
                m2811D();
            }
        }
    }

    /* renamed from: Y */
    public final void m2832Y(ColorStateList colorStateList) {
        if (this.f5638G != colorStateList) {
            this.f5638G = colorStateList;
            this.f5631C0 = null;
            onStateChange(getState());
        }
    }

    /* renamed from: Z */
    public final boolean m2833Z() {
        return this.f5654U && this.f5655V != null && this.f5680u0;
    }

    @Override // p015b5.C0529j, p138r4.InterfaceC1761a0
    /* renamed from: a */
    public final void mo1746a() {
        m2811D();
        invalidateSelf();
    }

    /* renamed from: a0 */
    public final boolean m2834a0() {
        return this.f5642I && this.f5643J != null;
    }

    /* renamed from: b0 */
    public final boolean m2835b0() {
        return this.f5647N && this.f5648O != null;
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i7;
        Canvas canvas2;
        int iSaveLayerAlpha;
        int i8;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i7 = this.f5682w0) == 0) {
            return;
        }
        if (i7 < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i7);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z6 = this.f5641H0;
        Paint paint = this.f5668i0;
        RectF rectF = this.f5670k0;
        if (!z6) {
            paint.setColor(this.f5674o0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, m2810A(), m2810A(), paint);
        }
        if (!this.f5641H0) {
            paint.setColor(this.f5675p0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f5683x0;
            if (colorFilter == null) {
                colorFilter = this.f5684y0;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, m2810A(), m2810A(), paint);
        }
        if (this.f5641H0) {
            super.draw(canvas);
        }
        if (this.f5636F > 0.0f && !this.f5641H0) {
            paint.setColor(this.f5677r0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f5641H0) {
                ColorFilter colorFilter2 = this.f5683x0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f5684y0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f7 = bounds.left;
            float f8 = this.f5636F / 2.0f;
            rectF.set(f7 + f8, bounds.top + f8, bounds.right - f8, bounds.bottom - f8);
            float f9 = this.f5632D - (this.f5636F / 2.0f);
            canvas2.drawRoundRect(rectF, f9, f9, paint);
        }
        paint.setColor(this.f5678s0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.f5641H0) {
            RectF rectF2 = new RectF(bounds);
            C0528i c0528i = this.f2921c;
            C0535p c0535p = c0528i.f2902a;
            float f10 = c0528i.f2910i;
            C0001a c0001a = this.f2937s;
            C0537r c0537r = this.f2938t;
            Path path = this.f5672m0;
            c0537r.m1778a(c0535p, f10, rectF2, c0001a, path);
            m1750e(canvas2, paint, path, this.f2921c.f2902a, m1752g());
        } else {
            canvas2.drawRoundRect(rectF, m2810A(), m2810A(), paint);
        }
        if (m2834a0()) {
            m2837x(bounds, rectF);
            float f11 = rectF.left;
            float f12 = rectF.top;
            canvas2.translate(f11, f12);
            this.f5643J.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f5643J.draw(canvas2);
            canvas2.translate(-f11, -f12);
        }
        if (m2833Z()) {
            m2837x(bounds, rectF);
            float f13 = rectF.left;
            float f14 = rectF.top;
            canvas2.translate(f13, f14);
            this.f5655V.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f5655V.draw(canvas2);
            canvas2.translate(-f13, -f14);
        }
        if (this.f5637F0 && this.f5640H != null) {
            PointF pointF = this.f5671l0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f5640H;
            C1763b0 c1763b0 = this.f5673n0;
            if (charSequence != null) {
                float fM2838y = m2838y() + this.f5659Z + this.f5662c0;
                if (AbstractC1429c.m3426a(this) == 0) {
                    pointF.x = bounds.left + fM2838y;
                } else {
                    pointF.x = bounds.right - fM2838y;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = c1763b0.f7540a;
                Paint.FontMetrics fontMetrics = this.f5669j0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.f5640H != null) {
                float fM2838y2 = m2838y() + this.f5659Z + this.f5662c0;
                float fM2839z = m2839z() + this.f5666g0 + this.f5663d0;
                if (AbstractC1429c.m3426a(this) == 0) {
                    rectF.left = bounds.left + fM2838y2;
                    rectF.right = bounds.right - fM2839z;
                } else {
                    rectF.left = bounds.left + fM2839z;
                    rectF.right = bounds.right - fM2838y2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            C2166d c2166d = c1763b0.f7546g;
            TextPaint textPaint2 = c1763b0.f7540a;
            if (c2166d != null) {
                textPaint2.drawableState = getState();
                c1763b0.f7546g.m4821e(this.f5667h0, textPaint2, c1763b0.f7541b);
            }
            textPaint2.setTextAlign(align);
            boolean z7 = Math.round(c1763b0.m4056a(this.f5640H.toString())) > Math.round(rectF.width());
            if (z7) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i8 = iSave;
            } else {
                i8 = 0;
            }
            CharSequence charSequenceEllipsize = this.f5640H;
            if (z7 && this.f5635E0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.f5635E0);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z7) {
                canvas2.restoreToCount(i8);
            }
        }
        if (m2835b0()) {
            rectF.setEmpty();
            if (m2835b0()) {
                float f15 = this.f5666g0 + this.f5665f0;
                if (AbstractC1429c.m3426a(this) == 0) {
                    float f16 = bounds.right - f15;
                    rectF.right = f16;
                    rectF.left = f16 - this.f5651R;
                } else {
                    float f17 = bounds.left + f15;
                    rectF.left = f17;
                    rectF.right = f17 + this.f5651R;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f18 = this.f5651R;
                float f19 = fExactCenterY - (f18 / 2.0f);
                rectF.top = f19;
                rectF.bottom = f19 + f18;
            }
            float f20 = rectF.left;
            float f21 = rectF.top;
            canvas2.translate(f20, f21);
            this.f5648O.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f5649P.setBounds(this.f5648O.getBounds());
            this.f5649P.jumpToCurrentState();
            this.f5649P.draw(canvas2);
            canvas2.translate(-f20, -f21);
        }
        if (this.f5682w0 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f5682w0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f5683x0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f5630C;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(m2839z() + this.f5673n0.m4056a(this.f5640H.toString()) + m2838y() + this.f5659Z + this.f5662c0 + this.f5663d0 + this.f5666g0), this.f5639G0);
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.f5641H0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f5630C, this.f5632D);
        } else {
            outline.setRoundRect(bounds, this.f5632D);
            outline2 = outline;
        }
        outline2.setAlpha(this.f5682w0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (m2807B(this.f5626A) || m2807B(this.f5628B) || m2807B(this.f5634E)) {
            return true;
        }
        C2166d c2166d = this.f5673n0.f7546g;
        if (c2166d == null || (colorStateList = c2166d.f8763j) == null || !colorStateList.isStateful()) {
            return (this.f5654U && this.f5655V != null && this.f5653T) || m2808C(this.f5643J) || m2808C(this.f5655V) || m2807B(this.f5685z0);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i7) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i7);
        if (m2834a0()) {
            zOnLayoutDirectionChanged |= AbstractC1429c.m3427b(this.f5643J, i7);
        }
        if (m2833Z()) {
            zOnLayoutDirectionChanged |= AbstractC1429c.m3427b(this.f5655V, i7);
        }
        if (m2835b0()) {
            zOnLayoutDirectionChanged |= AbstractC1429c.m3427b(this.f5648O, i7);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i7) {
        boolean zOnLevelChange = super.onLevelChange(i7);
        if (m2834a0()) {
            zOnLevelChange |= this.f5643J.setLevel(i7);
        }
        if (m2833Z()) {
            zOnLevelChange |= this.f5655V.setLevel(i7);
        }
        if (m2835b0()) {
            zOnLevelChange |= this.f5648O.setLevel(i7);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.f5641H0) {
            super.onStateChange(iArr);
        }
        return m2812E(iArr, this.f5629B0);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j7) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j7);
        }
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        if (this.f5682w0 != i7) {
            this.f5682w0 = i7;
            invalidateSelf();
        }
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f5683x0 != colorFilter) {
            this.f5683x0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f5685z0 != colorStateList) {
            this.f5685z0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f5627A0 != mode) {
            this.f5627A0 = mode;
            ColorStateList colorStateList = this.f5685z0;
            this.f5684y0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z6, boolean z7) {
        boolean visible = super.setVisible(z6, z7);
        if (m2834a0()) {
            visible |= this.f5643J.setVisible(z6, z7);
        }
        if (m2833Z()) {
            visible |= this.f5655V.setVisible(z6, z7);
        }
        if (m2835b0()) {
            visible |= this.f5648O.setVisible(z6, z7);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* renamed from: w */
    public final void m2836w(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        AbstractC1429c.m3427b(drawable, AbstractC1429c.m3426a(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f5648O) {
            if (drawable.isStateful()) {
                drawable.setState(this.f5629B0);
            }
            AbstractC1428b.m3424h(drawable, this.f5650Q);
            return;
        }
        Drawable drawable2 = this.f5643J;
        if (drawable == drawable2 && this.f5646M) {
            AbstractC1428b.m3424h(drawable2, this.f5644K);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* renamed from: x */
    public final void m2837x(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m2834a0() || m2833Z()) {
            float f7 = this.f5659Z + this.f5660a0;
            Drawable drawable = this.f5680u0 ? this.f5655V : this.f5643J;
            float intrinsicWidth = this.f5645L;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (AbstractC1429c.m3426a(this) == 0) {
                float f8 = rect.left + f7;
                rectF.left = f8;
                rectF.right = f8 + intrinsicWidth;
            } else {
                float f9 = rect.right - f7;
                rectF.right = f9;
                rectF.left = f9 - intrinsicWidth;
            }
            Drawable drawable2 = this.f5680u0 ? this.f5655V : this.f5643J;
            float fCeil = this.f5645L;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(AbstractC1769e0.m4086g(this.f5667h0, 24));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    /* renamed from: y */
    public final float m2838y() {
        if (!m2834a0() && !m2833Z()) {
            return 0.0f;
        }
        float f7 = this.f5660a0;
        Drawable drawable = this.f5680u0 ? this.f5655V : this.f5643J;
        float intrinsicWidth = this.f5645L;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f7 + this.f5661b0;
    }

    /* renamed from: z */
    public final float m2839z() {
        if (m2835b0()) {
            return this.f5664e0 + this.f5651R + this.f5665f0;
        }
        return 0.0f;
    }
}
