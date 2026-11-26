package p158u2;

import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.time.Duration;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u2.l */
/* loaded from: classes.dex */
public abstract class AbstractC1992l {
    /* renamed from: a */
    public static void m4520a(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    /* renamed from: b */
    public static CharSequence m4521b(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    /* renamed from: c */
    public static long m4522c(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getMinDurationBetweenContentChanges().toMillis();
    }

    /* renamed from: d */
    public static boolean m4523d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.hasRequestInitialAccessibilityFocus();
    }

    /* renamed from: e */
    public static boolean m4524e(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    /* renamed from: f */
    public static void m4525f(AccessibilityNodeInfo accessibilityNodeInfo, boolean z6) {
        accessibilityNodeInfo.setAccessibilityDataSensitive(z6);
    }

    /* renamed from: g */
    public static void m4526g(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.setBoundsInWindow(rect);
    }

    /* renamed from: h */
    public static void m4527h(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setContainerTitle(charSequence);
    }

    /* renamed from: i */
    public static void m4528i(AccessibilityNodeInfo accessibilityNodeInfo, long j7) {
        accessibilityNodeInfo.setMinDurationBetweenContentChanges(Duration.ofMillis(j7));
    }

    /* renamed from: j */
    public static void m4529j(AccessibilityNodeInfo accessibilityNodeInfo, View view, boolean z6) {
        accessibilityNodeInfo.setQueryFromAppProcessEnabled(view, z6);
    }

    /* renamed from: k */
    public static void m4530k(AccessibilityNodeInfo accessibilityNodeInfo, boolean z6) {
        accessibilityNodeInfo.setRequestInitialAccessibilityFocus(z6);
    }
}
