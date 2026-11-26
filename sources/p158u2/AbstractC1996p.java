package p158u2;

import android.view.accessibility.AccessibilityRecord;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u2.p */
/* loaded from: classes.dex */
public abstract class AbstractC1996p {
    /* renamed from: a */
    public static int m4547a(AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollX();
    }

    /* renamed from: b */
    public static int m4548b(AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollY();
    }

    /* renamed from: c */
    public static void m4549c(AccessibilityRecord accessibilityRecord, int i7) {
        accessibilityRecord.setMaxScrollX(i7);
    }

    /* renamed from: d */
    public static void m4550d(AccessibilityRecord accessibilityRecord, int i7) {
        accessibilityRecord.setMaxScrollY(i7);
    }
}
