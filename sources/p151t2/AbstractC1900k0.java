package p151t2;

import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.k0 */
/* loaded from: classes.dex */
public abstract class AbstractC1900k0 {
    /* renamed from: a */
    public static int m4314a(View view) {
        return view.getAccessibilityLiveRegion();
    }

    /* renamed from: b */
    public static boolean m4315b(View view) {
        return view.isAttachedToWindow();
    }

    /* renamed from: c */
    public static boolean m4316c(View view) {
        return view.isLaidOut();
    }

    /* renamed from: d */
    public static boolean m4317d(View view) {
        return view.isLayoutDirectionResolved();
    }

    /* renamed from: e */
    public static void m4318e(ViewParent viewParent, View view, View view2, int i7) {
        viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i7);
    }

    /* renamed from: f */
    public static void m4319f(View view, int i7) {
        view.setAccessibilityLiveRegion(i7);
    }

    /* renamed from: g */
    public static void m4320g(AccessibilityEvent accessibilityEvent, int i7) {
        accessibilityEvent.setContentChangeTypes(i7);
    }
}
