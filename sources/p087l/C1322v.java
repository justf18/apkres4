package p087l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.v */
/* loaded from: classes.dex */
public final class C1322v {

    /* renamed from: b */
    public static final PorterDuff.Mode f6450b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    public static C1322v f6451c;

    /* renamed from: a */
    public C1253g2 f6452a;

    /* renamed from: a */
    public static synchronized C1322v m3248a() {
        try {
            if (f6451c == null) {
                m3250d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6451c;
    }

    /* renamed from: c */
    public static synchronized PorterDuffColorFilter m3249c(int i7, PorterDuff.Mode mode) {
        return C1253g2.m3175e(i7, mode);
    }

    /* renamed from: d */
    public static synchronized void m3250d() {
        if (f6451c == null) {
            C1322v c1322v = new C1322v();
            f6451c = c1322v;
            c1322v.f6452a = C1253g2.m3174b();
            C1253g2 c1253g2 = f6451c.f6452a;
            C1318u c1318u = new C1318u();
            synchronized (c1253g2) {
                c1253g2.f6260e = c1318u;
            }
        }
    }

    /* renamed from: e */
    public static void m3251e(Drawable drawable, C1224a3 c1224a3, int[] iArr) {
        PorterDuff.Mode mode = C1253g2.f6253f;
        int[] state = drawable.getState();
        int[] iArr2 = AbstractC1257h1.f6268a;
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z6 = c1224a3.f6207d;
            if (!z6 && !c1224a3.f6206c) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilterM3175e = null;
            ColorStateList colorStateList = z6 ? c1224a3.f6204a : null;
            PorterDuff.Mode mode2 = c1224a3.f6206c ? c1224a3.f6205b : C1253g2.f6253f;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilterM3175e = C1253g2.m3175e(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilterM3175e);
        }
    }

    /* renamed from: b */
    public final synchronized Drawable m3252b(Context context, int i7) {
        return this.f6452a.m3177c(context, i7);
    }
}
