package p151t2;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeProvider;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.h0 */
/* loaded from: classes.dex */
public abstract class AbstractC1889h0 {
    /* renamed from: a */
    public static AccessibilityNodeProvider m4270a(View view) {
        return view.getAccessibilityNodeProvider();
    }

    /* renamed from: b */
    public static boolean m4271b(View view) {
        return view.getFitsSystemWindows();
    }

    /* renamed from: c */
    public static int m4272c(View view) {
        return view.getImportantForAccessibility();
    }

    /* renamed from: d */
    public static int m4273d(View view) {
        return view.getMinimumHeight();
    }

    /* renamed from: e */
    public static int m4274e(View view) {
        return view.getMinimumWidth();
    }

    /* renamed from: f */
    public static ViewParent m4275f(View view) {
        return view.getParentForAccessibility();
    }

    /* renamed from: g */
    public static int m4276g(View view) {
        return view.getWindowSystemUiVisibility();
    }

    /* renamed from: h */
    public static boolean m4277h(View view) {
        return view.hasOverlappingRendering();
    }

    /* renamed from: i */
    public static boolean m4278i(View view) {
        return view.hasTransientState();
    }

    /* renamed from: j */
    public static boolean m4279j(View view, int i7, Bundle bundle) {
        return view.performAccessibilityAction(i7, bundle);
    }

    /* renamed from: k */
    public static void m4280k(View view) {
        view.postInvalidateOnAnimation();
    }

    /* renamed from: l */
    public static void m4281l(View view, int i7, int i8, int i9, int i10) {
        view.postInvalidateOnAnimation(i7, i8, i9, i10);
    }

    /* renamed from: m */
    public static void m4282m(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* renamed from: n */
    public static void m4283n(View view, Runnable runnable, long j7) {
        view.postOnAnimationDelayed(runnable, j7);
    }

    /* renamed from: o */
    public static void m4284o(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    /* renamed from: p */
    public static void m4285p(View view) {
        view.requestFitSystemWindows();
    }

    /* renamed from: q */
    public static void m4286q(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    /* renamed from: r */
    public static void m4287r(View view, boolean z6) {
        view.setHasTransientState(z6);
    }

    /* renamed from: s */
    public static void m4288s(View view, int i7) {
        view.setImportantForAccessibility(i7);
    }
}
