package p087l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.sekolah.cbt.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p075j2.AbstractC1119b;
import p126q.AbstractC1664k;
import p126q.C1663j;
import p126q.C1674u;
import p134r.AbstractC1731a;
import p137r3.C1759o;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.g2 */
/* loaded from: classes.dex */
public final class C1253g2 {

    /* renamed from: g */
    public static C1253g2 f6254g;

    /* renamed from: a */
    public WeakHashMap f6256a;

    /* renamed from: b */
    public final WeakHashMap f6257b = new WeakHashMap(0);

    /* renamed from: c */
    public TypedValue f6258c;

    /* renamed from: d */
    public boolean f6259d;

    /* renamed from: e */
    public C1318u f6260e;

    /* renamed from: f */
    public static final PorterDuff.Mode f6253f = PorterDuff.Mode.SRC_IN;

    /* renamed from: h */
    public static final C1248f2 f6255h = new C1248f2(6);

    /* renamed from: b */
    public static synchronized C1253g2 m3174b() {
        try {
            if (f6254g == null) {
                f6254g = new C1253g2();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6254g;
    }

    /* renamed from: e */
    public static synchronized PorterDuffColorFilter m3175e(int i7, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        C1248f2 c1248f2 = f6255h;
        c1248f2.getClass();
        int i8 = (31 + i7) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) c1248f2.m1321f(Integer.valueOf(mode.hashCode() + i8));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i7, mode);
        }
        return porterDuffColorFilter;
    }

    /* renamed from: a */
    public final Drawable m3176a(Context context, int i7) throws Resources.NotFoundException {
        Drawable drawableNewDrawable;
        WeakReference weakReference;
        if (this.f6258c == null) {
            this.f6258c = new TypedValue();
        }
        TypedValue typedValue = this.f6258c;
        context.getResources().getValue(i7, typedValue, true);
        long j7 = (typedValue.assetCookie << 32) | typedValue.data;
        synchronized (this) {
            C1663j c1663j = (C1663j) this.f6257b.get(context);
            drawableNewDrawable = null;
            if (c1663j != null && (weakReference = (WeakReference) c1663j.m3887b(j7)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    int iM4023b = AbstractC1731a.m4023b(c1663j.f7196d, c1663j.f7198f, j7);
                    if (iM4023b >= 0) {
                        Object[] objArr = c1663j.f7197e;
                        Object obj = objArr[iM4023b];
                        Object obj2 = AbstractC1664k.f7199a;
                        if (obj != obj2) {
                            objArr[iM4023b] = obj2;
                            c1663j.f7195c = true;
                        }
                    }
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableM3241d = null;
        if (this.f6260e != null) {
            if (i7 == R.drawable.abc_cab_background_top_material) {
                layerDrawableM3241d = new LayerDrawable(new Drawable[]{m3177c(context, R.drawable.abc_cab_background_internal_bg), m3177c(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i7 == R.drawable.abc_ratingbar_material) {
                layerDrawableM3241d = C1318u.m3241d(this, context, R.dimen.abc_star_big);
            } else if (i7 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableM3241d = C1318u.m3241d(this, context, R.dimen.abc_star_medium);
            } else if (i7 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableM3241d = C1318u.m3241d(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableM3241d == null) {
            return layerDrawableM3241d;
        }
        layerDrawableM3241d.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableM3241d.getConstantState();
                if (constantState2 != null) {
                    C1663j c1663j2 = (C1663j) this.f6257b.get(context);
                    if (c1663j2 == null) {
                        c1663j2 = new C1663j((Object) null);
                        this.f6257b.put(context, c1663j2);
                    }
                    c1663j2.m3890e(j7, new WeakReference(constantState2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return layerDrawableM3241d;
    }

    /* renamed from: c */
    public final synchronized Drawable m3177c(Context context, int i7) {
        return m3178d(context, i7, false);
    }

    /* renamed from: d */
    public final synchronized Drawable m3178d(Context context, int i7, boolean z6) {
        Drawable drawableM3176a;
        try {
            if (!this.f6259d) {
                this.f6259d = true;
                Drawable drawableM3177c = m3177c(context, R.drawable.abc_vector_test);
                if (drawableM3177c == null || (!(drawableM3177c instanceof C1759o) && !"android.graphics.drawable.VectorDrawable".equals(drawableM3177c.getClass().getName()))) {
                    this.f6259d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableM3176a = m3176a(context, i7);
            if (drawableM3176a == null) {
                drawableM3176a = AbstractC1119b.m2974b(context, i7);
            }
            if (drawableM3176a != null) {
                drawableM3176a = m3180g(context, i7, z6, drawableM3176a);
            }
            if (drawableM3176a != null) {
                AbstractC1257h1.m3181a(drawableM3176a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableM3176a;
    }

    /* renamed from: f */
    public final synchronized ColorStateList m3179f(Context context, int i7) {
        ColorStateList colorStateList;
        C1674u c1674u;
        WeakHashMap weakHashMap = this.f6256a;
        ColorStateList colorStateListM3244e = null;
        colorStateList = (weakHashMap == null || (c1674u = (C1674u) weakHashMap.get(context)) == null) ? null : (ColorStateList) c1674u.m3943c(i7);
        if (colorStateList == null) {
            C1318u c1318u = this.f6260e;
            if (c1318u != null) {
                colorStateListM3244e = c1318u.m3244e(context, i7);
            }
            if (colorStateListM3244e != null) {
                if (this.f6256a == null) {
                    this.f6256a = new WeakHashMap();
                }
                C1674u c1674u2 = (C1674u) this.f6256a.get(context);
                if (c1674u2 == null) {
                    c1674u2 = new C1674u(0);
                    this.f6256a.put(context, c1674u2);
                }
                c1674u2.m3941a(i7, colorStateListM3244e);
            }
            colorStateList = colorStateListM3244e;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e4  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable m3180g(android.content.Context r10, int r11, boolean r12, android.graphics.drawable.Drawable r13) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p087l.C1253g2.m3180g(android.content.Context, int, boolean, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
