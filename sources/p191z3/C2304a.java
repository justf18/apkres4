package p191z3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.sekolah.cbt.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import okhttp3.HttpUrl;
import p015b5.C0529j;
import p015b5.C0535p;
import p138r4.AbstractC1769e0;
import p138r4.C1763b0;
import p138r4.InterfaceC1761a0;
import p179x4.C2166d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z3.a */
/* loaded from: classes.dex */
public final class C2304a extends Drawable implements InterfaceC1761a0 {

    /* renamed from: c */
    public final WeakReference f9374c;

    /* renamed from: d */
    public final C0529j f9375d;

    /* renamed from: e */
    public final C1763b0 f9376e;

    /* renamed from: f */
    public final Rect f9377f;

    /* renamed from: g */
    public final C2306c f9378g;

    /* renamed from: h */
    public float f9379h;

    /* renamed from: i */
    public float f9380i;

    /* renamed from: j */
    public final int f9381j;

    /* renamed from: k */
    public float f9382k;

    /* renamed from: l */
    public float f9383l;

    /* renamed from: m */
    public float f9384m;

    /* renamed from: n */
    public WeakReference f9385n;

    /* renamed from: o */
    public WeakReference f9386o;

    public C2304a(Context context, C2305b c2305b) {
        C2166d c2166d;
        WeakReference weakReference = new WeakReference(context);
        this.f9374c = weakReference;
        AbstractC1769e0.m4084e(context, AbstractC1769e0.f7621b, "Theme.MaterialComponents");
        this.f9377f = new Rect();
        C1763b0 c1763b0 = new C1763b0(this);
        this.f9376e = c1763b0;
        Paint.Align align = Paint.Align.CENTER;
        TextPaint textPaint = c1763b0.f7540a;
        textPaint.setTextAlign(align);
        C2306c c2306c = new C2306c(context, c2305b);
        this.f9378g = c2306c;
        boolean zM5077f = m5077f();
        C2305b c2305b2 = c2306c.f9418b;
        C0529j c0529j = new C0529j(C0535p.m1770a(context, zM5077f ? c2305b2.f9399i.intValue() : c2305b2.f9397g.intValue(), m5077f() ? c2305b2.f9400j.intValue() : c2305b2.f9398h.intValue()).m1768a());
        this.f9375d = c0529j;
        m5079h();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && c1763b0.f7546g != (c2166d = new C2166d(context2, c2305b2.f9396f.intValue()))) {
            c1763b0.m4058c(c2166d, context2);
            textPaint.setColor(c2305b2.f9395e.intValue());
            invalidateSelf();
            m5081j();
            invalidateSelf();
        }
        int i7 = c2305b2.f9404n;
        if (i7 != -2) {
            this.f9381j = ((int) Math.pow(10.0d, i7 - 1.0d)) - 1;
        } else {
            this.f9381j = c2305b2.f9405o;
        }
        c1763b0.f7544e = true;
        m5081j();
        invalidateSelf();
        c1763b0.f7544e = true;
        m5079h();
        m5081j();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(c2305b2.f9394d.intValue());
        if (c0529j.f2921c.f2904c != colorStateListValueOf) {
            c0529j.m1758m(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(c2305b2.f9395e.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.f9385n;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.f9385n.get();
            WeakReference weakReference3 = this.f9386o;
            m5080i(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        m5081j();
        setVisible(c2305b2.f9412v.booleanValue(), false);
    }

    @Override // p138r4.InterfaceC1761a0
    /* renamed from: a */
    public final void mo1746a() {
        invalidateSelf();
    }

    /* renamed from: b */
    public final String m5073b() {
        C2306c c2306c = this.f9378g;
        C2305b c2305b = c2306c.f9418b;
        C2305b c2305b2 = c2306c.f9418b;
        String str = c2305b.f9402l;
        WeakReference weakReference = this.f9374c;
        if (str == null) {
            if (!m5078g()) {
                return null;
            }
            if (this.f9381j == -2 || m5076e() <= this.f9381j) {
                return NumberFormat.getInstance(c2305b2.f9406p).format(m5076e());
            }
            Context context = (Context) weakReference.get();
            return context == null ? HttpUrl.FRAGMENT_ENCODE_SET : String.format(c2305b2.f9406p, context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f9381j), "+");
        }
        int i7 = c2305b.f9404n;
        if (i7 == -2 || str == null || str.length() <= i7) {
            return str;
        }
        Context context2 = (Context) weakReference.get();
        if (context2 == null) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return String.format(context2.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i7 - 1), "…");
    }

    /* renamed from: c */
    public final CharSequence m5074c() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        C2306c c2306c = this.f9378g;
        C2305b c2305b = c2306c.f9418b;
        C2305b c2305b2 = c2306c.f9418b;
        if (c2305b.f9402l != null) {
            CharSequence charSequence = c2305b.f9407q;
            return charSequence != null ? charSequence : c2306c.f9418b.f9402l;
        }
        if (!m5078g()) {
            return c2305b2.f9408r;
        }
        if (c2305b2.f9409s == 0 || (context = (Context) this.f9374c.get()) == null) {
            return null;
        }
        if (this.f9381j != -2) {
            int iM5076e = m5076e();
            int i7 = this.f9381j;
            if (iM5076e > i7) {
                return context.getString(c2305b2.f9410t, Integer.valueOf(i7));
            }
        }
        return context.getResources().getQuantityString(c2305b2.f9409s, m5076e(), Integer.valueOf(m5076e()));
    }

    /* renamed from: d */
    public final FrameLayout m5075d() {
        WeakReference weakReference = this.f9386o;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strM5073b;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f9375d.draw(canvas);
        if (!m5077f() || (strM5073b = m5073b()) == null) {
            return;
        }
        Rect rect = new Rect();
        C1763b0 c1763b0 = this.f9376e;
        c1763b0.f7540a.getTextBounds(strM5073b, 0, strM5073b.length(), rect);
        float fExactCenterY = this.f9380i - rect.exactCenterY();
        canvas.drawText(strM5073b, this.f9379h, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), c1763b0.f7540a);
    }

    /* renamed from: e */
    public final int m5076e() {
        int i7 = this.f9378g.f9418b.f9403m;
        if (i7 != -1) {
            return i7;
        }
        return 0;
    }

    /* renamed from: f */
    public final boolean m5077f() {
        return this.f9378g.f9418b.f9402l != null || m5078g();
    }

    /* renamed from: g */
    public final boolean m5078g() {
        C2305b c2305b = this.f9378g.f9418b;
        return c2305b.f9402l == null && c2305b.f9403m != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f9378g.f9418b.f9401k;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f9377f.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f9377f.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public final void m5079h() {
        Context context = (Context) this.f9374c.get();
        if (context == null) {
            return;
        }
        boolean zM5077f = m5077f();
        C2306c c2306c = this.f9378g;
        this.f9375d.setShapeAppearanceModel(C0535p.m1770a(context, zM5077f ? c2306c.f9418b.f9399i.intValue() : c2306c.f9418b.f9397g.intValue(), m5077f() ? c2306c.f9418b.f9400j.intValue() : c2306c.f9418b.f9398h.intValue()).m1768a());
        invalidateSelf();
    }

    /* renamed from: i */
    public final void m5080i(View view, FrameLayout frameLayout) {
        this.f9385n = new WeakReference(view);
        this.f9386o = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        m5081j();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0230  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m5081j() {
        /*
            Method dump skipped, instructions count: 703
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p191z3.C2304a.m5081j():void");
    }

    @Override // android.graphics.drawable.Drawable, p138r4.InterfaceC1761a0
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        C2306c c2306c = this.f9378g;
        c2306c.f9417a.f9401k = i7;
        c2306c.f9418b.f9401k = i7;
        this.f9376e.f7540a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
