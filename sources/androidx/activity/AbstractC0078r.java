package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.r */
/* loaded from: classes.dex */
public abstract class AbstractC0078r {
    private final CopyOnWriteArrayList<InterfaceC0063c> cancellables = new CopyOnWriteArrayList<>();
    private InterfaceC2208a enabledChangedCallback;
    private boolean isEnabled;

    public AbstractC0078r(boolean z6) {
        this.isEnabled = z6;
    }

    public final void addCancellable(InterfaceC0063c interfaceC0063c) {
        AbstractC2326h.m5099e("cancellable", interfaceC0063c);
        this.cancellables.add(interfaceC0063c);
    }

    public final InterfaceC2208a getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    public abstract void handleOnBackPressed();

    public void handleOnBackProgressed(C0062b c0062b) {
        AbstractC2326h.m5099e("backEvent", c0062b);
    }

    public void handleOnBackStarted(C0062b c0062b) {
        AbstractC2326h.m5099e("backEvent", c0062b);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void remove() {
        Iterator<T> it = this.cancellables.iterator();
        while (it.hasNext()) {
            ((InterfaceC0063c) it.next()).cancel();
        }
    }

    public final void removeCancellable(InterfaceC0063c interfaceC0063c) {
        AbstractC2326h.m5099e("cancellable", interfaceC0063c);
        this.cancellables.remove(interfaceC0063c);
    }

    public final void setEnabled(boolean z6) {
        this.isEnabled = z6;
        InterfaceC2208a interfaceC2208a = this.enabledChangedCallback;
        if (interfaceC2208a != null) {
            interfaceC2208a.invoke();
        }
    }

    public final void setEnabledChangedCallback$activity_release(InterfaceC2208a interfaceC2208a) {
        this.enabledChangedCallback = interfaceC2208a;
    }

    public void handleOnBackCancelled() {
    }
}
