package androidx.activity;

import android.window.OnBackInvokedCallback;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.x */
/* loaded from: classes.dex */
public final class C0094x {

    /* renamed from: a */
    public static final C0094x f191a = new C0094x();

    /* renamed from: a */
    public final OnBackInvokedCallback m180a(InterfaceC2210c interfaceC2210c, InterfaceC2210c interfaceC2210c2, InterfaceC2208a interfaceC2208a, InterfaceC2208a interfaceC2208a2) {
        AbstractC2326h.m5099e("onBackStarted", interfaceC2210c);
        AbstractC2326h.m5099e("onBackProgressed", interfaceC2210c2);
        AbstractC2326h.m5099e("onBackInvoked", interfaceC2208a);
        AbstractC2326h.m5099e("onBackCancelled", interfaceC2208a2);
        return new C0093w(interfaceC2210c, interfaceC2210c2, interfaceC2208a, interfaceC2208a2);
    }
}
