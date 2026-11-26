package p151t2;

import android.view.View;
import android.view.WindowInsetsController;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.u0 */
/* loaded from: classes.dex */
public abstract class AbstractC1930u0 {
    /* renamed from: a */
    public static int m4440a(View view) {
        return view.getImportantForContentCapture();
    }

    /* renamed from: b */
    public static CharSequence m4441b(View view) {
        return view.getStateDescription();
    }

    /* renamed from: c */
    public static C1895i2 m4442c(View view) {
        WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        if (windowInsetsController != null) {
            return new C1895i2(windowInsetsController);
        }
        return null;
    }

    /* renamed from: d */
    public static boolean m4443d(View view) {
        return view.isImportantForContentCapture();
    }

    /* renamed from: e */
    public static void m4444e(View view, int i7) {
        view.setImportantForContentCapture(i7);
    }

    /* renamed from: f */
    public static void m4445f(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
