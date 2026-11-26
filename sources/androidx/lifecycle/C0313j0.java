package androidx.lifecycle;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.compose.p008ui.platform.C0140h0;
import java.util.Map;
import p048g.AbstractC0836a;
import p093l5.C1384g;
import p107n3.C1501d;
import p107n3.InterfaceC1500c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.j0 */
/* loaded from: classes.dex */
public final class C0313j0 implements InterfaceC1500c {

    /* renamed from: a */
    public final C1501d f1758a;

    /* renamed from: b */
    public boolean f1759b;

    /* renamed from: c */
    public Bundle f1760c;

    /* renamed from: d */
    public final C1384g f1761d;

    public C0313j0(C1501d c1501d, ComponentActivity componentActivity) {
        AbstractC2326h.m5099e("savedStateRegistry", c1501d);
        this.f1758a = c1501d;
        this.f1761d = AbstractC0836a.m2472S(new C0140h0(1, componentActivity));
    }

    @Override // p107n3.InterfaceC1500c
    /* renamed from: a */
    public final Bundle mo139a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1760c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((C0315k0) this.f1761d.getValue()).f1762d.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleMo139a = ((C0309h0) entry.getValue()).f1754e.mo139a();
            if (!AbstractC2326h.m5095a(bundleMo139a, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleMo139a);
            }
        }
        this.f1759b = false;
        return bundle;
    }
}
