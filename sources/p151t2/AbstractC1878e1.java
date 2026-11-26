package p151t2;

import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.e1 */
/* loaded from: classes.dex */
public abstract class AbstractC1878e1 {
    /* renamed from: a */
    public static boolean m4246a(ViewParent viewParent, View view, float f7, float f8, boolean z6) {
        return viewParent.onNestedFling(view, f7, f8, z6);
    }

    /* renamed from: b */
    public static boolean m4247b(ViewParent viewParent, View view, float f7, float f8) {
        return viewParent.onNestedPreFling(view, f7, f8);
    }

    /* renamed from: c */
    public static void m4248c(ViewParent viewParent, View view, int i7, int i8, int[] iArr) {
        viewParent.onNestedPreScroll(view, i7, i8, iArr);
    }

    /* renamed from: d */
    public static void m4249d(ViewParent viewParent, View view, int i7, int i8, int i9, int i10) {
        viewParent.onNestedScroll(view, i7, i8, i9, i10);
    }

    /* renamed from: e */
    public static void m4250e(ViewParent viewParent, View view, View view2, int i7) {
        viewParent.onNestedScrollAccepted(view, view2, i7);
    }

    /* renamed from: f */
    public static boolean m4251f(ViewParent viewParent, View view, View view2, int i7) {
        return viewParent.onStartNestedScroll(view, view2, i7);
    }

    /* renamed from: g */
    public static void m4252g(ViewParent viewParent, View view) {
        viewParent.onStopNestedScroll(view);
    }
}
