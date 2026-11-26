package p151t2;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.sekolah.cbt.R;
import p090l2.C1353c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.n0 */
/* loaded from: classes.dex */
public abstract class AbstractC1909n0 {
    /* renamed from: a */
    public static void m4338a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    /* renamed from: b */
    public static C1879e2 m4339b(View view, C1879e2 c1879e2, Rect rect) {
        WindowInsets windowInsetsM4260g = c1879e2.m4260g();
        if (windowInsetsM4260g != null) {
            return C1879e2.m4254h(view, view.computeSystemWindowInsets(windowInsetsM4260g, rect));
        }
        rect.setEmpty();
        return c1879e2;
    }

    /* renamed from: c */
    public static boolean m4340c(View view, float f7, float f8, boolean z6) {
        return view.dispatchNestedFling(f7, f8, z6);
    }

    /* renamed from: d */
    public static boolean m4341d(View view, float f7, float f8) {
        return view.dispatchNestedPreFling(f7, f8);
    }

    /* renamed from: e */
    public static boolean m4342e(View view, int i7, int i8, int[] iArr, int[] iArr2) {
        return view.dispatchNestedPreScroll(i7, i8, iArr, iArr2);
    }

    /* renamed from: f */
    public static boolean m4343f(View view, int i7, int i8, int i9, int i10, int[] iArr) {
        return view.dispatchNestedScroll(i7, i8, i9, i10, iArr);
    }

    /* renamed from: g */
    public static ColorStateList m4344g(View view) {
        return view.getBackgroundTintList();
    }

    /* renamed from: h */
    public static PorterDuff.Mode m4345h(View view) {
        return view.getBackgroundTintMode();
    }

    /* renamed from: i */
    public static float m4346i(View view) {
        return view.getElevation();
    }

    /* renamed from: j */
    public static C1879e2 m4347j(View view) throws IllegalAccessException, IllegalArgumentException {
        if (AbstractC1922r1.f7855d && view.isAttachedToWindow()) {
            try {
                Object obj = AbstractC1922r1.f7852a.get(view.getRootView());
                if (obj != null) {
                    Rect rect = (Rect) AbstractC1922r1.f7853b.get(obj);
                    Rect rect2 = (Rect) AbstractC1922r1.f7854c.get(obj);
                    if (rect != null && rect2 != null) {
                        int i7 = Build.VERSION.SDK_INT;
                        AbstractC1934v1 c1931u1 = i7 >= 30 ? new C1931u1() : i7 >= 29 ? new C1928t1() : new C1925s1();
                        c1931u1.mo4421e(C1353c.m3332b(rect.left, rect.top, rect.right, rect.bottom));
                        c1931u1.mo4422g(C1353c.m3332b(rect2.left, rect2.top, rect2.right, rect2.bottom));
                        C1879e2 c1879e2Mo4420b = c1931u1.mo4420b();
                        c1879e2Mo4420b.f7805a.mo4233p(c1879e2Mo4420b);
                        c1879e2Mo4420b.f7805a.mo4214d(view.getRootView());
                        return c1879e2Mo4420b;
                    }
                }
            } catch (IllegalAccessException e7) {
                e7.getMessage();
            }
        }
        return null;
    }

    /* renamed from: k */
    public static String m4348k(View view) {
        return view.getTransitionName();
    }

    /* renamed from: l */
    public static float m4349l(View view) {
        return view.getTranslationZ();
    }

    /* renamed from: m */
    public static float m4350m(View view) {
        return view.getZ();
    }

    /* renamed from: n */
    public static boolean m4351n(View view) {
        return view.hasNestedScrollingParent();
    }

    /* renamed from: o */
    public static boolean m4352o(View view) {
        return view.isImportantForAccessibility();
    }

    /* renamed from: p */
    public static boolean m4353p(View view) {
        return view.isNestedScrollingEnabled();
    }

    /* renamed from: q */
    public static void m4354q(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    /* renamed from: r */
    public static void m4355r(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    /* renamed from: s */
    public static void m4356s(View view, float f7) {
        view.setElevation(f7);
    }

    /* renamed from: t */
    public static void m4357t(View view, boolean z6) {
        view.setNestedScrollingEnabled(z6);
    }

    /* renamed from: u */
    public static void m4358u(View view, InterfaceC1935w interfaceC1935w) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, interfaceC1935w);
        }
        if (interfaceC1935w == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC1906m0(view, interfaceC1935w));
        }
    }

    /* renamed from: v */
    public static void m4359v(View view, String str) {
        view.setTransitionName(str);
    }

    /* renamed from: w */
    public static void m4360w(View view, float f7) {
        view.setTranslationZ(f7);
    }

    /* renamed from: x */
    public static void m4361x(View view, float f7) {
        view.setZ(f7);
    }

    /* renamed from: y */
    public static boolean m4362y(View view, int i7) {
        return view.startNestedScroll(i7);
    }

    /* renamed from: z */
    public static void m4363z(View view) {
        view.stopNestedScroll();
    }
}
