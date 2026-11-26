package p151t2;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.o0 */
/* loaded from: classes.dex */
public abstract class AbstractC1912o0 {
    /* renamed from: a */
    public static C1879e2 m4365a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        C1879e2 c1879e2M4254h = C1879e2.m4254h(null, rootWindowInsets);
        C1867b2 c1867b2 = c1879e2M4254h.f7805a;
        c1867b2.mo4233p(c1879e2M4254h);
        c1867b2.mo4214d(view.getRootView());
        return c1879e2M4254h;
    }

    /* renamed from: b */
    public static int m4366b(View view) {
        return view.getScrollIndicators();
    }

    /* renamed from: c */
    public static void m4367c(View view, int i7) {
        view.setScrollIndicators(i7);
    }

    /* renamed from: d */
    public static void m4368d(View view, int i7, int i8) {
        view.setScrollIndicators(i7, i8);
    }
}
