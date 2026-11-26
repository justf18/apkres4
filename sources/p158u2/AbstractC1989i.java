package p158u2;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u2.i */
/* loaded from: classes.dex */
public abstract class AbstractC1989i {
    /* renamed from: a */
    public static C1993m m4504a(int i7, int i8, int i9, int i10, boolean z6) {
        return new C1993m(AccessibilityNodeInfo.CollectionItemInfo.obtain(i7, i8, i9, i10, z6));
    }

    /* renamed from: b */
    public static Object m4505b(int i7, float f7, float f8, float f9) {
        return AccessibilityNodeInfo.RangeInfo.obtain(i7, f7, f8, f9);
    }

    /* renamed from: c */
    public static Bundle m4506c(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExtras();
    }
}
