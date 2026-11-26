package androidx.activity;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.w */
/* loaded from: classes.dex */
public final class C0093w implements OnBackAnimationCallback {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC2210c f187a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC2210c f188b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC2208a f189c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC2208a f190d;

    public C0093w(InterfaceC2210c interfaceC2210c, InterfaceC2210c interfaceC2210c2, InterfaceC2208a interfaceC2208a, InterfaceC2208a interfaceC2208a2) {
        this.f187a = interfaceC2210c;
        this.f188b = interfaceC2210c2;
        this.f189c = interfaceC2208a;
        this.f190d = interfaceC2208a2;
    }

    public final void onBackCancelled() {
        this.f190d.invoke();
    }

    public final void onBackInvoked() {
        this.f189c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractC2326h.m5099e("backEvent", backEvent);
        this.f188b.invoke(new C0062b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractC2326h.m5099e("backEvent", backEvent);
        this.f187a.invoke(new C0062b(backEvent));
    }
}
