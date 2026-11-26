package p158u2;

import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u2.k */
/* loaded from: classes.dex */
public abstract class AbstractC1991k {
    /* renamed from: a */
    public static C1993m m4510a(boolean z6, int i7, int i8, int i9, int i10, boolean z7, String str, String str2) {
        return new C1993m(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z6).setColumnIndex(i7).setRowIndex(i8).setColumnSpan(i9).setRowSpan(i10).setSelected(z7).setRowTitle(str).setColumnTitle(str2).build());
    }

    /* renamed from: b */
    public static C1994n m4511b(AccessibilityNodeInfo accessibilityNodeInfo, int i7, int i8) {
        AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i7, i8);
        if (child != null) {
            return new C1994n((Object) child);
        }
        return null;
    }

    /* renamed from: c */
    public static String m4512c(Object obj) {
        return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
    }

    /* renamed from: d */
    public static String m4513d(Object obj) {
        return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
    }

    /* renamed from: e */
    public static AccessibilityNodeInfo.ExtraRenderingInfo m4514e(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExtraRenderingInfo();
    }

    /* renamed from: f */
    public static C1994n m4515f(AccessibilityNodeInfo accessibilityNodeInfo, int i7) {
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent(i7);
        if (parent != null) {
            return new C1994n((Object) parent);
        }
        return null;
    }

    /* renamed from: g */
    public static String m4516g(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    /* renamed from: h */
    public static boolean m4517h(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    /* renamed from: i */
    public static void m4518i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z6) {
        accessibilityNodeInfo.setTextSelectable(z6);
    }

    /* renamed from: j */
    public static void m4519j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        accessibilityNodeInfo.setUniqueId(str);
    }
}
