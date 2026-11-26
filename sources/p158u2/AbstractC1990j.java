package p158u2;

import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u2.j */
/* loaded from: classes.dex */
public abstract class AbstractC1990j {
    /* renamed from: a */
    public static Object m4507a(int i7, float f7, float f8, float f9) {
        return new AccessibilityNodeInfo.RangeInfo(i7, f7, f8, f9);
    }

    /* renamed from: b */
    public static CharSequence m4508b(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    /* renamed from: c */
    public static void m4509c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
