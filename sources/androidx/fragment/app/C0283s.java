package androidx.fragment.app;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import p009b.InterfaceC0408b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.s */
/* loaded from: classes.dex */
public final class C0283s implements InterfaceC0408b {

    /* renamed from: a */
    public final /* synthetic */ FragmentActivity f1693a;

    public C0283s(FragmentActivity fragmentActivity) {
        this.f1693a = fragmentActivity;
    }

    @Override // p009b.InterfaceC0408b
    /* renamed from: a */
    public final void mo140a(ComponentActivity componentActivity) {
        FragmentActivity fragmentActivity = this.f1693a;
        C0285t c0285t = fragmentActivity.mFragments.f1712a;
        c0285t.f1705n.m927b(c0285t, c0285t, null);
        Bundle bundleM3595a = fragmentActivity.getSavedStateRegistry().m3595a("android:support:fragments");
        if (bundleM3595a != null) {
            fragmentActivity.mFragments.f1712a.f1705n.m917J(bundleM3595a.getParcelable("android:support:fragments"));
        }
    }
}
