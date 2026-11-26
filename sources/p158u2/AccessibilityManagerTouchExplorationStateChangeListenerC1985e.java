package p158u2;

import android.view.accessibility.AccessibilityManager;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u2.e */
/* loaded from: classes.dex */
public final class AccessibilityManagerTouchExplorationStateChangeListenerC1985e implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a */
    public final InterfaceC1984d f7975a;

    public AccessibilityManagerTouchExplorationStateChangeListenerC1985e(InterfaceC1984d interfaceC1984d) {
        this.f7975a = interfaceC1984d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AccessibilityManagerTouchExplorationStateChangeListenerC1985e) {
            return this.f7975a.equals(((AccessibilityManagerTouchExplorationStateChangeListenerC1985e) obj).f7975a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7975a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z6) {
        this.f7975a.onTouchExplorationStateChanged(z6);
    }
}
