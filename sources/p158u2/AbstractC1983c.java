package p158u2;

import android.view.accessibility.AccessibilityManager;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u2.c */
/* loaded from: classes.dex */
public abstract class AbstractC1983c {
    /* renamed from: a */
    public static boolean m4495a(AccessibilityManager accessibilityManager, InterfaceC1984d interfaceC1984d) {
        return accessibilityManager.addTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC1985e(interfaceC1984d));
    }

    /* renamed from: b */
    public static boolean m4496b(AccessibilityManager accessibilityManager, InterfaceC1984d interfaceC1984d) {
        return accessibilityManager.removeTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC1985e(interfaceC1984d));
    }
}
