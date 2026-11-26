package androidx.activity;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.v */
/* loaded from: classes.dex */
public final class C0092v {

    /* renamed from: a */
    public static final C0092v f186a = new C0092v();

    /* renamed from: a */
    public final OnBackInvokedCallback m177a(InterfaceC2208a interfaceC2208a) {
        AbstractC2326h.m5099e("onBackInvoked", interfaceC2208a);
        return new C0091u(0, interfaceC2208a);
    }

    /* renamed from: b */
    public final void m178b(Object obj, int i7, Object obj2) {
        AbstractC2326h.m5099e("dispatcher", obj);
        AbstractC2326h.m5099e("callback", obj2);
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i7, (OnBackInvokedCallback) obj2);
    }

    /* renamed from: c */
    public final void m179c(Object obj, Object obj2) {
        AbstractC2326h.m5099e("dispatcher", obj);
        AbstractC2326h.m5099e("callback", obj2);
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
