package p107n3;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.C0335v;
import androidx.lifecycle.EnumC0320n;
import androidx.savedstate.Recreator;
import java.util.Map;
import p103n.C1484d;
import p103n.C1486f;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n3.e */
/* loaded from: classes.dex */
public final class C1502e {

    /* renamed from: a */
    public final InterfaceC1503f f6825a;

    /* renamed from: b */
    public final C1501d f6826b = new C1501d();

    /* renamed from: c */
    public boolean f6827c;

    public C1502e(InterfaceC1503f interfaceC1503f) {
        this.f6825a = interfaceC1503f;
    }

    /* renamed from: a */
    public final void m3599a() {
        InterfaceC1503f interfaceC1503f = this.f6825a;
        AbstractC0322o lifecycle = interfaceC1503f.getLifecycle();
        if (((C0335v) lifecycle).f1794c != EnumC0320n.f1772d) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.mo1038a(new Recreator(interfaceC1503f));
        C1501d c1501d = this.f6826b;
        c1501d.getClass();
        if (c1501d.f6820b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.mo1038a(new C1498a(0, c1501d));
        c1501d.f6820b = true;
        this.f6827c = true;
    }

    /* renamed from: b */
    public final void m3600b(Bundle bundle) {
        if (!this.f6827c) {
            m3599a();
        }
        C0335v c0335v = (C0335v) this.f6825a.getLifecycle();
        if (c0335v.f1794c.compareTo(EnumC0320n.f1774f) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + c0335v.f1794c).toString());
        }
        C1501d c1501d = this.f6826b;
        if (!c1501d.f6820b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (c1501d.f6822d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        c1501d.f6821c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        c1501d.f6822d = true;
    }

    /* renamed from: c */
    public final void m3601c(Bundle bundle) {
        AbstractC2326h.m5099e("outBundle", bundle);
        C1501d c1501d = this.f6826b;
        c1501d.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = c1501d.f6821c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C1486f c1486f = c1501d.f6819a;
        c1486f.getClass();
        C1484d c1484d = new C1484d(c1486f);
        c1486f.f6786e.put(c1484d, Boolean.FALSE);
        while (c1484d.hasNext()) {
            Map.Entry entry = (Map.Entry) c1484d.next();
            bundle2.putBundle((String) entry.getKey(), ((InterfaceC1500c) entry.getValue()).mo139a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
