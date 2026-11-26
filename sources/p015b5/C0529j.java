package p015b5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import java.util.BitSet;
import p001a0.C0001a;
import p006a5.C0050a;
import p048g.AbstractC0836a;
import p108n4.C1505a;
import p144s2.AbstractC1841b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.j */
/* loaded from: classes.dex */
public class C0529j extends Drawable implements InterfaceC0516a0 {

    /* renamed from: z */
    public static final Paint f2920z;

    /* renamed from: c */
    public C0528i f2921c;

    /* renamed from: d */
    public final AbstractC0544y[] f2922d;

    /* renamed from: e */
    public final AbstractC0544y[] f2923e;

    /* renamed from: f */
    public final BitSet f2924f;

    /* renamed from: g */
    public boolean f2925g;

    /* renamed from: h */
    public final Matrix f2926h;

    /* renamed from: i */
    public final Path f2927i;

    /* renamed from: j */
    public final Path f2928j;

    /* renamed from: k */
    public final RectF f2929k;

    /* renamed from: l */
    public final RectF f2930l;

    /* renamed from: m */
    public final Region f2931m;

    /* renamed from: n */
    public final Region f2932n;

    /* renamed from: o */
    public C0535p f2933o;

    /* renamed from: p */
    public final Paint f2934p;

    /* renamed from: q */
    public final Paint f2935q;

    /* renamed from: r */
    public final C0050a f2936r;

    /* renamed from: s */
    public final C0001a f2937s;

    /* renamed from: t */
    public final C0537r f2938t;

    /* renamed from: u */
    public PorterDuffColorFilter f2939u;

    /* renamed from: v */
    public PorterDuffColorFilter f2940v;

    /* renamed from: w */
    public int f2941w;

    /* renamed from: x */
    public final RectF f2942x;

    /* renamed from: y */
    public boolean f2943y;

    static {
        Paint paint = new Paint(1);
        f2920z = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public C0529j() {
        this(new C0535p());
    }

    /* renamed from: a */
    public void mo1746a() {
        invalidateSelf();
    }

    /* renamed from: b */
    public final void m1747b(RectF rectF, Path path) {
        C0528i c0528i = this.f2921c;
        this.f2938t.m1778a(c0528i.f2902a, c0528i.f2910i, rectF, this.f2937s, path);
        if (this.f2921c.f2909h != 1.0f) {
            Matrix matrix = this.f2926h;
            matrix.reset();
            float f7 = this.f2921c.f2909h;
            matrix.setScale(f7, f7, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f2942x, true);
    }

    /* renamed from: c */
    public final int m1748c(int i7) {
        C0528i c0528i = this.f2921c;
        float f7 = c0528i.f2914m + 0.0f + c0528i.f2913l;
        C1505a c1505a = c0528i.f2903b;
        return c1505a != null ? c1505a.m3602a(i7, f7) : i7;
    }

    /* renamed from: d */
    public final void m1749d(Canvas canvas) {
        this.f2924f.cardinality();
        int i7 = this.f2921c.f2917p;
        Path path = this.f2927i;
        C0050a c0050a = this.f2936r;
        if (i7 != 0) {
            canvas.drawPath(path, c0050a.f103a);
        }
        for (int i8 = 0; i8 < 4; i8++) {
            AbstractC0544y abstractC0544y = this.f2922d[i8];
            int i9 = this.f2921c.f2916o;
            Matrix matrix = AbstractC0544y.f3001b;
            abstractC0544y.mo1780a(matrix, c0050a, i9, canvas);
            this.f2923e[i8].mo1780a(matrix, c0050a, this.f2921c.f2916o, canvas);
        }
        if (this.f2943y) {
            C0528i c0528i = this.f2921c;
            int iSin = (int) (Math.sin(Math.toRadians(c0528i.f2918q)) * c0528i.f2917p);
            int iM1753h = m1753h();
            canvas.translate(-iSin, -iM1753h);
            canvas.drawPath(path, f2920z);
            canvas.translate(iSin, iM1753h);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ba  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r19) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p015b5.C0529j.draw(android.graphics.Canvas):void");
    }

    /* renamed from: e */
    public final void m1750e(Canvas canvas, Paint paint, Path path, C0535p c0535p, RectF rectF) {
        if (!c0535p.m1775f(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fMo1734a = c0535p.f2965f.mo1734a(rectF) * this.f2921c.f2910i;
            canvas.drawRoundRect(rectF, fMo1734a, fMo1734a, paint);
        }
    }

    /* renamed from: f */
    public void mo1751f(Canvas canvas) {
        C0535p c0535p = this.f2933o;
        RectF rectFM1752g = m1752g();
        RectF rectF = this.f2930l;
        rectF.set(rectFM1752g);
        boolean zM1755j = m1755j();
        Paint paint = this.f2935q;
        float strokeWidth = zM1755j ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        m1750e(canvas, paint, this.f2928j, c0535p, rectF);
    }

    /* renamed from: g */
    public final RectF m1752g() {
        Rect bounds = getBounds();
        RectF rectF = this.f2929k;
        rectF.set(bounds);
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2921c.f2912k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f2921c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        C0528i c0528i = this.f2921c;
        if (c0528i.f2915n == 2) {
            return;
        }
        if (c0528i.f2902a.m1775f(m1752g())) {
            outline.setRoundRect(getBounds(), m1754i() * this.f2921c.f2910i);
        } else {
            RectF rectFM1752g = m1752g();
            Path path = this.f2927i;
            m1747b(rectFM1752g, path);
            AbstractC0836a.m2479a0(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f2921c.f2908g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f2931m;
        region.set(bounds);
        RectF rectFM1752g = m1752g();
        Path path = this.f2927i;
        m1747b(rectFM1752g, path);
        Region region2 = this.f2932n;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    /* renamed from: h */
    public final int m1753h() {
        C0528i c0528i = this.f2921c;
        return (int) (Math.cos(Math.toRadians(c0528i.f2918q)) * c0528i.f2917p);
    }

    /* renamed from: i */
    public final float m1754i() {
        return this.f2921c.f2902a.f2964e.mo1734a(m1752g());
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f2925g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f2921c.f2906e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f2921c.getClass();
        ColorStateList colorStateList2 = this.f2921c.f2905d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f2921c.f2904c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    /* renamed from: j */
    public final boolean m1755j() {
        Paint.Style style = this.f2921c.f2919r;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f2935q.getStrokeWidth() > 0.0f;
    }

    /* renamed from: k */
    public final void m1756k(Context context) {
        this.f2921c.f2903b = new C1505a(context);
        m1767v();
    }

    /* renamed from: l */
    public final void m1757l(float f7) {
        C0528i c0528i = this.f2921c;
        if (c0528i.f2914m != f7) {
            c0528i.f2914m = f7;
            m1767v();
        }
    }

    /* renamed from: m */
    public final void m1758m(ColorStateList colorStateList) {
        C0528i c0528i = this.f2921c;
        if (c0528i.f2904c != colorStateList) {
            c0528i.f2904c = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f2921c = new C0528i(this.f2921c);
        return this;
    }

    /* renamed from: n */
    public final void m1759n(float f7) {
        C0528i c0528i = this.f2921c;
        if (c0528i.f2910i != f7) {
            c0528i.f2910i = f7;
            this.f2925g = true;
            invalidateSelf();
        }
    }

    /* renamed from: o */
    public final void m1760o() {
        this.f2921c.f2919r = Paint.Style.FILL;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f2925g = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z6 = m1765t(iArr) || m1766u();
        if (z6) {
            invalidateSelf();
        }
        return z6;
    }

    /* renamed from: p */
    public final void m1761p() {
        this.f2936r.m126a(-12303292);
        this.f2921c.getClass();
        super.invalidateSelf();
    }

    /* renamed from: q */
    public final void m1762q(int i7) {
        C0528i c0528i = this.f2921c;
        if (c0528i.f2915n != i7) {
            c0528i.f2915n = i7;
            super.invalidateSelf();
        }
    }

    /* renamed from: r */
    public final void m1763r(ColorStateList colorStateList) {
        C0528i c0528i = this.f2921c;
        if (c0528i.f2905d != colorStateList) {
            c0528i.f2905d = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: s */
    public final void m1764s(float f7) {
        this.f2921c.f2911j = f7;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        C0528i c0528i = this.f2921c;
        if (c0528i.f2912k != i7) {
            c0528i.f2912k = i7;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2921c.getClass();
        super.invalidateSelf();
    }

    @Override // p015b5.InterfaceC0516a0
    public final void setShapeAppearanceModel(C0535p c0535p) {
        this.f2921c.f2902a = c0535p;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i7) {
        setTintList(ColorStateList.valueOf(i7));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f2921c.f2906e = colorStateList;
        m1766u();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        C0528i c0528i = this.f2921c;
        if (c0528i.f2907f != mode) {
            c0528i.f2907f = mode;
            m1766u();
            super.invalidateSelf();
        }
    }

    /* renamed from: t */
    public final boolean m1765t(int[] iArr) {
        boolean z6;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f2921c.f2904c == null || color2 == (colorForState2 = this.f2921c.f2904c.getColorForState(iArr, (color2 = (paint2 = this.f2934p).getColor())))) {
            z6 = false;
        } else {
            paint2.setColor(colorForState2);
            z6 = true;
        }
        if (this.f2921c.f2905d == null || color == (colorForState = this.f2921c.f2905d.getColorForState(iArr, (color = (paint = this.f2935q).getColor())))) {
            return z6;
        }
        paint.setColor(colorForState);
        return true;
    }

    /* renamed from: u */
    public final boolean m1766u() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f2939u;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f2940v;
        C0528i c0528i = this.f2921c;
        ColorStateList colorStateList = c0528i.f2906e;
        PorterDuff.Mode mode = c0528i.f2907f;
        if (colorStateList == null || mode == null) {
            int color = this.f2934p.getColor();
            int iM1748c = m1748c(color);
            this.f2941w = iM1748c;
            porterDuffColorFilter = iM1748c != color ? new PorterDuffColorFilter(iM1748c, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iM1748c2 = m1748c(colorStateList.getColorForState(getState(), 0));
            this.f2941w = iM1748c2;
            porterDuffColorFilter = new PorterDuffColorFilter(iM1748c2, mode);
        }
        this.f2939u = porterDuffColorFilter;
        this.f2921c.getClass();
        this.f2940v = null;
        this.f2921c.getClass();
        return (AbstractC1841b.m4190a(porterDuffColorFilter2, this.f2939u) && AbstractC1841b.m4190a(porterDuffColorFilter3, this.f2940v)) ? false : true;
    }

    /* renamed from: v */
    public final void m1767v() {
        C0528i c0528i = this.f2921c;
        float f7 = c0528i.f2914m + 0.0f;
        c0528i.f2916o = (int) Math.ceil(0.75f * f7);
        this.f2921c.f2917p = (int) Math.ceil(f7 * 0.25f);
        m1766u();
        super.invalidateSelf();
    }

    public C0529j(C0535p c0535p) {
        this(new C0528i(c0535p));
    }

    public C0529j(C0528i c0528i) {
        C0537r c0537r;
        this.f2922d = new AbstractC0544y[4];
        this.f2923e = new AbstractC0544y[4];
        this.f2924f = new BitSet(8);
        this.f2926h = new Matrix();
        this.f2927i = new Path();
        this.f2928j = new Path();
        this.f2929k = new RectF();
        this.f2930l = new RectF();
        this.f2931m = new Region();
        this.f2932n = new Region();
        Paint paint = new Paint(1);
        this.f2934p = paint;
        Paint paint2 = new Paint(1);
        this.f2935q = paint2;
        this.f2936r = new C0050a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            c0537r = AbstractC0536q.f2972a;
        } else {
            c0537r = new C0537r();
        }
        this.f2938t = c0537r;
        this.f2942x = new RectF();
        this.f2943y = true;
        this.f2921c = c0528i;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m1766u();
        m1765t(getState());
        this.f2937s = new C0001a(5, this);
    }

    public C0529j(Context context, AttributeSet attributeSet, int i7, int i8) {
        this(C0535p.m1773d(context, attributeSet, i7, i8).m1768a());
    }
}
