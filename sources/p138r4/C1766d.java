package p138r4;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewGroup;
import androidx.activity.AbstractC0068h;
import java.util.WeakHashMap;
import p048g.AbstractC0836a;
import p068i3.C1006a;
import p101m5.AbstractC1445k;
import p136r2.AbstractC1742g;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p178x3.AbstractC2156a;
import p179x4.AbstractC2167e;
import p179x4.C2163a;
import p179x4.C2166d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.d */
/* loaded from: classes.dex */
public final class C1766d {

    /* renamed from: A */
    public Typeface f7549A;

    /* renamed from: B */
    public Typeface f7550B;

    /* renamed from: C */
    public Typeface f7551C;

    /* renamed from: D */
    public C2163a f7552D;

    /* renamed from: E */
    public C2163a f7553E;

    /* renamed from: G */
    public CharSequence f7555G;

    /* renamed from: H */
    public CharSequence f7556H;

    /* renamed from: I */
    public boolean f7557I;

    /* renamed from: K */
    public Bitmap f7559K;

    /* renamed from: L */
    public float f7560L;

    /* renamed from: M */
    public float f7561M;

    /* renamed from: N */
    public float f7562N;

    /* renamed from: O */
    public float f7563O;

    /* renamed from: P */
    public float f7564P;

    /* renamed from: Q */
    public int f7565Q;

    /* renamed from: R */
    public int[] f7566R;

    /* renamed from: S */
    public boolean f7567S;

    /* renamed from: T */
    public final TextPaint f7568T;

    /* renamed from: U */
    public final TextPaint f7569U;

    /* renamed from: V */
    public TimeInterpolator f7570V;

    /* renamed from: W */
    public TimeInterpolator f7571W;

    /* renamed from: X */
    public float f7572X;

    /* renamed from: Y */
    public float f7573Y;

    /* renamed from: Z */
    public float f7574Z;

    /* renamed from: a */
    public final ViewGroup f7575a;

    /* renamed from: a0 */
    public ColorStateList f7576a0;

    /* renamed from: b */
    public float f7577b;

    /* renamed from: b0 */
    public float f7578b0;

    /* renamed from: c */
    public boolean f7579c;

    /* renamed from: c0 */
    public float f7580c0;

    /* renamed from: d */
    public float f7581d;

    /* renamed from: d0 */
    public float f7582d0;

    /* renamed from: e */
    public float f7583e;

    /* renamed from: e0 */
    public ColorStateList f7584e0;

    /* renamed from: f */
    public int f7585f;

    /* renamed from: f0 */
    public float f7586f0;

    /* renamed from: g */
    public final Rect f7587g;

    /* renamed from: g0 */
    public float f7588g0;

    /* renamed from: h */
    public final Rect f7589h;

    /* renamed from: h0 */
    public float f7590h0;

    /* renamed from: i */
    public final RectF f7591i;

    /* renamed from: i0 */
    public StaticLayout f7592i0;

    /* renamed from: j0 */
    public float f7594j0;

    /* renamed from: k0 */
    public float f7596k0;

    /* renamed from: l0 */
    public float f7598l0;

    /* renamed from: m0 */
    public CharSequence f7600m0;

    /* renamed from: n */
    public ColorStateList f7601n;

    /* renamed from: o */
    public ColorStateList f7603o;

    /* renamed from: p */
    public int f7605p;

    /* renamed from: q */
    public float f7607q;

    /* renamed from: r */
    public float f7609r;

    /* renamed from: s */
    public float f7610s;

    /* renamed from: t */
    public float f7611t;

    /* renamed from: u */
    public float f7612u;

    /* renamed from: v */
    public float f7613v;

    /* renamed from: w */
    public Typeface f7614w;

    /* renamed from: x */
    public Typeface f7615x;

    /* renamed from: y */
    public Typeface f7616y;

    /* renamed from: z */
    public Typeface f7617z;

    /* renamed from: j */
    public int f7593j = 16;

    /* renamed from: k */
    public int f7595k = 16;

    /* renamed from: l */
    public float f7597l = 15.0f;

    /* renamed from: m */
    public float f7599m = 15.0f;

    /* renamed from: F */
    public TextUtils.TruncateAt f7554F = TextUtils.TruncateAt.END;

    /* renamed from: J */
    public boolean f7558J = true;

    /* renamed from: n0 */
    public int f7602n0 = 1;

    /* renamed from: o0 */
    public float f7604o0 = 0.0f;

    /* renamed from: p0 */
    public float f7606p0 = 1.0f;

    /* renamed from: q0 */
    public int f7608q0 = 1;

    public C1766d(ViewGroup viewGroup) {
        this.f7575a = viewGroup;
        TextPaint textPaint = new TextPaint(129);
        this.f7568T = textPaint;
        this.f7569U = new TextPaint(textPaint);
        this.f7589h = new Rect();
        this.f7587g = new Rect();
        this.f7591i = new RectF();
        float f7 = this.f7581d;
        this.f7583e = AbstractC0068h.m144d(1.0f, f7, 0.5f, f7);
        m4067h(viewGroup.getContext().getResources().getConfiguration());
    }

    /* renamed from: a */
    public static int m4060a(int i7, float f7, int i8) {
        float f8 = 1.0f - f7;
        return Color.argb(Math.round((Color.alpha(i8) * f7) + (Color.alpha(i7) * f8)), Math.round((Color.red(i8) * f7) + (Color.red(i7) * f8)), Math.round((Color.green(i8) * f7) + (Color.green(i7) * f8)), Math.round((Color.blue(i8) * f7) + (Color.blue(i7) * f8)));
    }

    /* renamed from: g */
    public static float m4061g(float f7, float f8, float f9, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f9 = timeInterpolator.getInterpolation(f9);
        }
        return AbstractC2156a.m4803a(f7, f8, f9);
    }

    /* renamed from: b */
    public final boolean m4062b(CharSequence charSequence) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        boolean z6 = AbstractC1893i0.m4298d(this.f7575a) == 1;
        if (this.f7558J) {
            return (z6 ? AbstractC1742g.f7451d : AbstractC1742g.f7450c).m2286d(charSequence, charSequence.length());
        }
        return z6;
    }

    /* renamed from: c */
    public final void m4063c(float f7, boolean z6) {
        float f8;
        float f9;
        Typeface typeface;
        boolean z7;
        Layout.Alignment alignment;
        if (this.f7555G == null) {
            return;
        }
        float fWidth = this.f7589h.width();
        float fWidth2 = this.f7587g.width();
        if (Math.abs(f7 - 1.0f) < 1.0E-5f) {
            f8 = this.f7599m;
            f9 = this.f7586f0;
            this.f7560L = 1.0f;
            typeface = this.f7614w;
        } else {
            float f10 = this.f7597l;
            float f11 = this.f7588g0;
            Typeface typeface2 = this.f7617z;
            if (Math.abs(f7 - 0.0f) < 1.0E-5f) {
                this.f7560L = 1.0f;
            } else {
                this.f7560L = m4061g(this.f7597l, this.f7599m, f7, this.f7571W) / this.f7597l;
            }
            float f12 = this.f7599m / this.f7597l;
            fWidth = (z6 || this.f7579c || fWidth2 * f12 <= fWidth) ? fWidth2 : Math.min(fWidth / f12, fWidth2);
            f8 = f10;
            f9 = f11;
            typeface = typeface2;
        }
        TextPaint textPaint = this.f7568T;
        if (fWidth > 0.0f) {
            boolean z8 = this.f7561M != f8;
            boolean z9 = this.f7590h0 != f9;
            boolean z10 = this.f7551C != typeface;
            StaticLayout staticLayout = this.f7592i0;
            boolean z11 = z8 || z9 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z10 || this.f7567S;
            this.f7561M = f8;
            this.f7590h0 = f9;
            this.f7551C = typeface;
            this.f7567S = false;
            textPaint.setLinearText(this.f7560L != 1.0f);
            z7 = z11;
        } else {
            z7 = false;
        }
        if (this.f7556H == null || z7) {
            textPaint.setTextSize(this.f7561M);
            textPaint.setTypeface(this.f7551C);
            textPaint.setLetterSpacing(this.f7590h0);
            boolean zM4062b = m4062b(this.f7555G);
            this.f7557I = zM4062b;
            int i7 = this.f7602n0;
            if (i7 <= 1 || (zM4062b && !this.f7579c)) {
                i7 = 1;
            }
            if (i7 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.f7593j, zM4062b ? 1 : 0) & 7;
                alignment = absoluteGravity != 1 ? absoluteGravity != 5 ? this.f7557I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.f7557I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
            }
            C1794z c1794z = new C1794z(this.f7555G, textPaint, (int) fWidth);
            c1794z.f7691l = this.f7554F;
            c1794z.f7690k = zM4062b;
            c1794z.f7684e = alignment;
            c1794z.f7689j = false;
            c1794z.f7685f = i7;
            float f13 = this.f7604o0;
            float f14 = this.f7606p0;
            c1794z.f7686g = f13;
            c1794z.f7687h = f14;
            c1794z.f7688i = this.f7608q0;
            StaticLayout staticLayoutM4100a = c1794z.m4100a();
            staticLayoutM4100a.getClass();
            this.f7592i0 = staticLayoutM4100a;
            this.f7556H = staticLayoutM4100a.getText();
        }
    }

    /* renamed from: d */
    public final void m4064d(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f7556H != null) {
            RectF rectF = this.f7591i;
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            float f7 = this.f7561M;
            TextPaint textPaint = this.f7568T;
            textPaint.setTextSize(f7);
            float f8 = this.f7612u;
            float f9 = this.f7613v;
            float f10 = this.f7560L;
            if (f10 != 1.0f && !this.f7579c) {
                canvas.scale(f10, f10, f8, f9);
            }
            if (this.f7602n0 <= 1 || ((this.f7557I && !this.f7579c) || (this.f7579c && this.f7577b <= this.f7583e))) {
                canvas.translate(f8, f9);
                this.f7592i0.draw(canvas);
            } else {
                float lineStart = this.f7612u - this.f7592i0.getLineStart(0);
                int alpha = textPaint.getAlpha();
                canvas.translate(lineStart, f9);
                if (!this.f7579c) {
                    textPaint.setAlpha((int) (this.f7598l0 * alpha));
                    if (Build.VERSION.SDK_INT >= 31) {
                        textPaint.setShadowLayer(this.f7562N, this.f7563O, this.f7564P, AbstractC0836a.m2499m(this.f7565Q, textPaint.getAlpha()));
                    }
                    this.f7592i0.draw(canvas);
                }
                if (!this.f7579c) {
                    textPaint.setAlpha((int) (this.f7596k0 * alpha));
                }
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 31) {
                    textPaint.setShadowLayer(this.f7562N, this.f7563O, this.f7564P, AbstractC0836a.m2499m(this.f7565Q, textPaint.getAlpha()));
                }
                int lineBaseline = this.f7592i0.getLineBaseline(0);
                CharSequence charSequence = this.f7600m0;
                float f11 = lineBaseline;
                canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f11, textPaint);
                if (i7 >= 31) {
                    textPaint.setShadowLayer(this.f7562N, this.f7563O, this.f7564P, this.f7565Q);
                }
                if (!this.f7579c) {
                    String strTrim = this.f7600m0.toString().trim();
                    if (strTrim.endsWith("…")) {
                        strTrim = strTrim.substring(0, strTrim.length() - 1);
                    }
                    String str = strTrim;
                    textPaint.setAlpha(alpha);
                    canvas.drawText(str, 0, Math.min(this.f7592i0.getLineEnd(0), str.length()), 0.0f, f11, (Paint) textPaint);
                }
                canvas = canvas;
            }
            canvas.restoreToCount(iSave);
        }
    }

    /* renamed from: e */
    public final float m4065e() {
        float f7 = this.f7599m;
        TextPaint textPaint = this.f7569U;
        textPaint.setTextSize(f7);
        textPaint.setTypeface(this.f7614w);
        textPaint.setLetterSpacing(this.f7586f0);
        return -textPaint.ascent();
    }

    /* renamed from: f */
    public final int m4066f(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f7566R;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* renamed from: h */
    public final void m4067h(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f7616y;
            if (typeface != null) {
                this.f7615x = AbstractC2167e.m4829f(configuration, typeface);
            }
            Typeface typeface2 = this.f7550B;
            if (typeface2 != null) {
                this.f7549A = AbstractC2167e.m4829f(configuration, typeface2);
            }
            Typeface typeface3 = this.f7615x;
            if (typeface3 == null) {
                typeface3 = this.f7616y;
            }
            this.f7614w = typeface3;
            Typeface typeface4 = this.f7549A;
            if (typeface4 == null) {
                typeface4 = this.f7550B;
            }
            this.f7617z = typeface4;
            m4068i(true);
        }
    }

    /* renamed from: i */
    public final void m4068i(boolean z6) {
        float fMeasureText;
        float f7;
        StaticLayout staticLayout;
        ViewGroup viewGroup = this.f7575a;
        if ((viewGroup.getHeight() <= 0 || viewGroup.getWidth() <= 0) && !z6) {
            return;
        }
        m4063c(1.0f, z6);
        CharSequence charSequence = this.f7556H;
        TextPaint textPaint = this.f7568T;
        if (charSequence != null && (staticLayout = this.f7592i0) != null) {
            this.f7600m0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.f7554F);
        }
        CharSequence charSequence2 = this.f7600m0;
        if (charSequence2 != null) {
            this.f7594j0 = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f7594j0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f7595k, this.f7557I ? 1 : 0);
        int i7 = absoluteGravity & 112;
        Rect rect = this.f7589h;
        if (i7 == 48) {
            this.f7609r = rect.top;
        } else if (i7 != 80) {
            this.f7609r = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f7609r = textPaint.ascent() + rect.bottom;
        }
        int i8 = absoluteGravity & 8388615;
        if (i8 == 1) {
            this.f7611t = rect.centerX() - (this.f7594j0 / 2.0f);
        } else if (i8 != 5) {
            this.f7611t = rect.left;
        } else {
            this.f7611t = rect.right - this.f7594j0;
        }
        m4063c(0.0f, z6);
        float height = this.f7592i0 != null ? r1.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f7592i0;
        if (staticLayout2 == null || this.f7602n0 <= 1) {
            CharSequence charSequence3 = this.f7556H;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f7592i0;
        this.f7605p = staticLayout3 != null ? staticLayout3.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f7593j, this.f7557I ? 1 : 0);
        int i9 = absoluteGravity2 & 112;
        Rect rect2 = this.f7587g;
        if (i9 == 48) {
            this.f7607q = rect2.top;
        } else if (i9 != 80) {
            this.f7607q = rect2.centerY() - (height / 2.0f);
        } else {
            this.f7607q = textPaint.descent() + (rect2.bottom - height);
        }
        int i10 = absoluteGravity2 & 8388615;
        if (i10 == 1) {
            this.f7610s = rect2.centerX() - (fMeasureText / 2.0f);
        } else if (i10 != 5) {
            this.f7610s = rect2.left;
        } else {
            this.f7610s = rect2.right - fMeasureText;
        }
        Bitmap bitmap = this.f7559K;
        if (bitmap != null) {
            bitmap.recycle();
            this.f7559K = null;
        }
        m4076q(this.f7577b);
        float f8 = this.f7577b;
        boolean z7 = this.f7579c;
        RectF rectF = this.f7591i;
        if (z7) {
            if (f8 < this.f7583e) {
                rect = rect2;
            }
            rectF.set(rect);
        } else {
            rectF.left = m4061g(rect2.left, rect.left, f8, this.f7570V);
            rectF.top = m4061g(this.f7607q, this.f7609r, f8, this.f7570V);
            rectF.right = m4061g(rect2.right, rect.right, f8, this.f7570V);
            rectF.bottom = m4061g(rect2.bottom, rect.bottom, f8, this.f7570V);
        }
        if (!this.f7579c) {
            this.f7612u = m4061g(this.f7610s, this.f7611t, f8, this.f7570V);
            this.f7613v = m4061g(this.f7607q, this.f7609r, f8, this.f7570V);
            m4076q(f8);
            f7 = f8;
        } else if (f8 < this.f7583e) {
            this.f7612u = this.f7610s;
            this.f7613v = this.f7607q;
            m4076q(0.0f);
            f7 = 0.0f;
        } else {
            this.f7612u = this.f7611t;
            this.f7613v = this.f7609r - Math.max(0, this.f7585f);
            m4076q(1.0f);
            f7 = 1.0f;
        }
        C1006a c1006a = AbstractC2156a.f8731b;
        this.f7596k0 = 1.0f - m4061g(0.0f, 1.0f, 1.0f - f8, c1006a);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4280k(viewGroup);
        this.f7598l0 = m4061g(1.0f, 0.0f, f8, c1006a);
        AbstractC1889h0.m4280k(viewGroup);
        ColorStateList colorStateList = this.f7603o;
        ColorStateList colorStateList2 = this.f7601n;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(m4060a(m4066f(colorStateList2), f7, m4066f(this.f7603o)));
        } else {
            textPaint.setColor(m4066f(colorStateList));
        }
        float f9 = this.f7586f0;
        float f10 = this.f7588g0;
        if (f9 != f10) {
            textPaint.setLetterSpacing(m4061g(f10, f9, f8, c1006a));
        } else {
            textPaint.setLetterSpacing(f9);
        }
        this.f7562N = AbstractC2156a.m4803a(this.f7578b0, this.f7572X, f8);
        this.f7563O = AbstractC2156a.m4803a(this.f7580c0, this.f7573Y, f8);
        this.f7564P = AbstractC2156a.m4803a(this.f7582d0, this.f7574Z, f8);
        int iM4060a = m4060a(m4066f(this.f7584e0), f8, m4066f(this.f7576a0));
        this.f7565Q = iM4060a;
        textPaint.setShadowLayer(this.f7562N, this.f7563O, this.f7564P, iM4060a);
        if (this.f7579c) {
            int alpha = textPaint.getAlpha();
            float f11 = this.f7583e;
            textPaint.setAlpha((int) ((f8 <= f11 ? AbstractC2156a.m4804b(1.0f, 0.0f, this.f7581d, f11, f8) : AbstractC2156a.m4804b(0.0f, 1.0f, f11, 1.0f, f8)) * alpha));
        }
        AbstractC1889h0.m4280k(viewGroup);
    }

    /* renamed from: j */
    public final void m4069j(ColorStateList colorStateList) {
        if (this.f7603o == colorStateList && this.f7601n == colorStateList) {
            return;
        }
        this.f7603o = colorStateList;
        this.f7601n = colorStateList;
        m4068i(false);
    }

    /* renamed from: k */
    public final void m4070k(int i7) {
        ViewGroup viewGroup = this.f7575a;
        C2166d c2166d = new C2166d(viewGroup.getContext(), i7);
        ColorStateList colorStateList = c2166d.f8763j;
        if (colorStateList != null) {
            this.f7603o = colorStateList;
        }
        float f7 = c2166d.f8764k;
        if (f7 != 0.0f) {
            this.f7599m = f7;
        }
        ColorStateList colorStateList2 = c2166d.f8754a;
        if (colorStateList2 != null) {
            this.f7576a0 = colorStateList2;
        }
        this.f7573Y = c2166d.f8758e;
        this.f7574Z = c2166d.f8759f;
        this.f7572X = c2166d.f8760g;
        this.f7586f0 = c2166d.f8762i;
        C2163a c2163a = this.f7553E;
        if (c2163a != null) {
            c2163a.f8747c = true;
        }
        C1764c c1764c = new C1764c(this, 0);
        c2166d.m4817a();
        this.f7553E = new C2163a(c1764c, c2166d.f8767n);
        c2166d.m4819c(viewGroup.getContext(), this.f7553E);
        m4068i(false);
    }

    /* renamed from: l */
    public final void m4071l(int i7) {
        if (this.f7595k != i7) {
            this.f7595k = i7;
            m4068i(false);
        }
    }

    /* renamed from: m */
    public final boolean m4072m(Typeface typeface) {
        C2163a c2163a = this.f7553E;
        if (c2163a != null) {
            c2163a.f8747c = true;
        }
        if (this.f7616y == typeface) {
            return false;
        }
        this.f7616y = typeface;
        Typeface typefaceM4829f = AbstractC2167e.m4829f(this.f7575a.getContext().getResources().getConfiguration(), typeface);
        this.f7615x = typefaceM4829f;
        if (typefaceM4829f == null) {
            typefaceM4829f = this.f7616y;
        }
        this.f7614w = typefaceM4829f;
        return true;
    }

    /* renamed from: n */
    public final void m4073n(int i7) {
        ViewGroup viewGroup = this.f7575a;
        C2166d c2166d = new C2166d(viewGroup.getContext(), i7);
        ColorStateList colorStateList = c2166d.f8763j;
        if (colorStateList != null) {
            this.f7601n = colorStateList;
        }
        float f7 = c2166d.f8764k;
        if (f7 != 0.0f) {
            this.f7597l = f7;
        }
        ColorStateList colorStateList2 = c2166d.f8754a;
        if (colorStateList2 != null) {
            this.f7584e0 = colorStateList2;
        }
        this.f7580c0 = c2166d.f8758e;
        this.f7582d0 = c2166d.f8759f;
        this.f7578b0 = c2166d.f8760g;
        this.f7588g0 = c2166d.f8762i;
        C2163a c2163a = this.f7552D;
        if (c2163a != null) {
            c2163a.f8747c = true;
        }
        C1764c c1764c = new C1764c(this, 1);
        c2166d.m4817a();
        this.f7552D = new C2163a(c1764c, c2166d.f8767n);
        c2166d.m4819c(viewGroup.getContext(), this.f7552D);
        m4068i(false);
    }

    /* renamed from: o */
    public final boolean m4074o(Typeface typeface) {
        C2163a c2163a = this.f7552D;
        if (c2163a != null) {
            c2163a.f8747c = true;
        }
        if (this.f7550B == typeface) {
            return false;
        }
        this.f7550B = typeface;
        Typeface typefaceM4829f = AbstractC2167e.m4829f(this.f7575a.getContext().getResources().getConfiguration(), typeface);
        this.f7549A = typefaceM4829f;
        if (typefaceM4829f == null) {
            typefaceM4829f = this.f7550B;
        }
        this.f7617z = typefaceM4829f;
        return true;
    }

    /* renamed from: p */
    public final void m4075p(float f7) {
        float f8;
        float fM3514m = AbstractC1445k.m3514m(f7, 0.0f, 1.0f);
        if (fM3514m != this.f7577b) {
            this.f7577b = fM3514m;
            boolean z6 = this.f7579c;
            Rect rect = this.f7589h;
            Rect rect2 = this.f7587g;
            RectF rectF = this.f7591i;
            if (z6) {
                if (fM3514m < this.f7583e) {
                    rect = rect2;
                }
                rectF.set(rect);
            } else {
                rectF.left = m4061g(rect2.left, rect.left, fM3514m, this.f7570V);
                rectF.top = m4061g(this.f7607q, this.f7609r, fM3514m, this.f7570V);
                rectF.right = m4061g(rect2.right, rect.right, fM3514m, this.f7570V);
                rectF.bottom = m4061g(rect2.bottom, rect.bottom, fM3514m, this.f7570V);
            }
            if (!this.f7579c) {
                this.f7612u = m4061g(this.f7610s, this.f7611t, fM3514m, this.f7570V);
                this.f7613v = m4061g(this.f7607q, this.f7609r, fM3514m, this.f7570V);
                m4076q(fM3514m);
                f8 = fM3514m;
            } else if (fM3514m < this.f7583e) {
                this.f7612u = this.f7610s;
                this.f7613v = this.f7607q;
                m4076q(0.0f);
                f8 = 0.0f;
            } else {
                this.f7612u = this.f7611t;
                this.f7613v = this.f7609r - Math.max(0, this.f7585f);
                m4076q(1.0f);
                f8 = 1.0f;
            }
            C1006a c1006a = AbstractC2156a.f8731b;
            this.f7596k0 = 1.0f - m4061g(0.0f, 1.0f, 1.0f - fM3514m, c1006a);
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            ViewGroup viewGroup = this.f7575a;
            AbstractC1889h0.m4280k(viewGroup);
            this.f7598l0 = m4061g(1.0f, 0.0f, fM3514m, c1006a);
            AbstractC1889h0.m4280k(viewGroup);
            ColorStateList colorStateList = this.f7603o;
            ColorStateList colorStateList2 = this.f7601n;
            TextPaint textPaint = this.f7568T;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(m4060a(m4066f(colorStateList2), f8, m4066f(this.f7603o)));
            } else {
                textPaint.setColor(m4066f(colorStateList));
            }
            float f9 = this.f7586f0;
            float f10 = this.f7588g0;
            if (f9 != f10) {
                textPaint.setLetterSpacing(m4061g(f10, f9, fM3514m, c1006a));
            } else {
                textPaint.setLetterSpacing(f9);
            }
            this.f7562N = AbstractC2156a.m4803a(this.f7578b0, this.f7572X, fM3514m);
            this.f7563O = AbstractC2156a.m4803a(this.f7580c0, this.f7573Y, fM3514m);
            this.f7564P = AbstractC2156a.m4803a(this.f7582d0, this.f7574Z, fM3514m);
            int iM4060a = m4060a(m4066f(this.f7584e0), fM3514m, m4066f(this.f7576a0));
            this.f7565Q = iM4060a;
            textPaint.setShadowLayer(this.f7562N, this.f7563O, this.f7564P, iM4060a);
            if (this.f7579c) {
                int alpha = textPaint.getAlpha();
                float f11 = this.f7583e;
                textPaint.setAlpha((int) ((fM3514m <= f11 ? AbstractC2156a.m4804b(1.0f, 0.0f, this.f7581d, f11, fM3514m) : AbstractC2156a.m4804b(0.0f, 1.0f, f11, 1.0f, fM3514m)) * alpha));
            }
            AbstractC1889h0.m4280k(viewGroup);
        }
    }

    /* renamed from: q */
    public final void m4076q(float f7) {
        m4063c(f7, false);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4280k(this.f7575a);
    }
}
