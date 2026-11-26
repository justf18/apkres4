package p151t2;

import android.graphics.Paint;
import android.view.Display;
import android.view.View;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.i0 */
/* loaded from: classes.dex */
public abstract class AbstractC1893i0 {
    /* renamed from: a */
    public static int m4295a() {
        return View.generateViewId();
    }

    /* renamed from: b */
    public static Display m4296b(View view) {
        return view.getDisplay();
    }

    /* renamed from: c */
    public static int m4297c(View view) {
        return view.getLabelFor();
    }

    /* renamed from: d */
    public static int m4298d(View view) {
        return view.getLayoutDirection();
    }

    /* renamed from: e */
    public static int m4299e(View view) {
        return view.getPaddingEnd();
    }

    /* renamed from: f */
    public static int m4300f(View view) {
        return view.getPaddingStart();
    }

    /* renamed from: g */
    public static boolean m4301g(View view) {
        return view.isPaddingRelative();
    }

    /* renamed from: h */
    public static void m4302h(View view, int i7) {
        view.setLabelFor(i7);
    }

    /* renamed from: i */
    public static void m4303i(View view, Paint paint) {
        view.setLayerPaint(paint);
    }

    /* renamed from: j */
    public static void m4304j(View view, int i7) {
        view.setLayoutDirection(i7);
    }

    /* renamed from: k */
    public static void m4305k(View view, int i7, int i8, int i9, int i10) {
        view.setPaddingRelative(i7, i8, i9, i10);
    }
}
