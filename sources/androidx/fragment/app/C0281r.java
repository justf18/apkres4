package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.EnumC0318m;
import p107n3.InterfaceC1500c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.r */
/* loaded from: classes.dex */
public final class C0281r implements InterfaceC1500c {

    /* renamed from: a */
    public final /* synthetic */ FragmentActivity f1689a;

    public C0281r(FragmentActivity fragmentActivity) {
        this.f1689a = fragmentActivity;
    }

    @Override // p107n3.InterfaceC1500c
    /* renamed from: a */
    public final Bundle mo139a() {
        Bundle bundle = new Bundle();
        FragmentActivity fragmentActivity = this.f1689a;
        fragmentActivity.markFragmentsCreated();
        fragmentActivity.mFragmentLifecycleRegistry.m1045e(EnumC0318m.ON_STOP);
        C0262h0 c0262h0M918K = fragmentActivity.mFragments.f1712a.f1705n.m918K();
        if (c0262h0M918K != null) {
            bundle.putParcelable("android:support:fragments", c0262h0M918K);
        }
        return bundle;
    }
}
