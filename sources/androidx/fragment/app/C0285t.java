package androidx.fragment.app;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.C0329r0;
import androidx.lifecycle.InterfaceC0331s0;
import androidx.lifecycle.InterfaceC0332t;
import p000a.AbstractC0000a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.t */
/* loaded from: classes.dex */
public final class C0285t extends AbstractC0000a implements InterfaceC0331s0, InterfaceC0332t, InterfaceC0266j0 {

    /* renamed from: k */
    public final FragmentActivity f1702k;

    /* renamed from: l */
    public final FragmentActivity f1703l;

    /* renamed from: m */
    public final Handler f1704m;

    /* renamed from: n */
    public final C0260g0 f1705n;

    /* renamed from: o */
    public final /* synthetic */ FragmentActivity f1706o;

    public C0285t(FragmentActivity fragmentActivity) {
        this.f1706o = fragmentActivity;
        Handler handler = new Handler();
        this.f1705n = new C0260g0();
        this.f1702k = fragmentActivity;
        this.f1703l = fragmentActivity;
        this.f1704m = handler;
    }

    @Override // androidx.fragment.app.InterfaceC0266j0
    /* renamed from: a */
    public final void mo903a(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        this.f1706o.onAttachFragment(abstractComponentCallbacksC0279q);
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: a0 */
    public final View mo58a0(int i7) {
        return this.f1706o.findViewById(i7);
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: b0 */
    public final boolean mo59b0() {
        Window window = this.f1706o.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // androidx.lifecycle.InterfaceC0332t
    public final AbstractC0322o getLifecycle() {
        return this.f1706o.mFragmentLifecycleRegistry;
    }

    @Override // androidx.lifecycle.InterfaceC0331s0
    public final C0329r0 getViewModelStore() {
        return this.f1706o.getViewModelStore();
    }
}
