package p001a0;

import androidx.emoji2.text.C0241u;
import java.util.ArrayList;
import p012b2.C0482g0;
import p187z.C2267r1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.e */
/* loaded from: classes.dex */
public final class C0005e extends AbstractC0022v {

    /* renamed from: c */
    public static final C0005e f25c = new C0005e(0, 1, 1);

    @Override // p001a0.AbstractC0022v
    /* renamed from: a */
    public final void mo96a(C0023w c0023w, C0241u c0241u, C2267r1 c2267r1, C0482g0 c0482g0) {
        for (Object obj : (Object[]) c0023w.m102d(0)) {
            ((ArrayList) c0241u.f1450e).add(c0241u.f1451f);
            c0241u.f1451f = obj;
        }
    }

    @Override // p001a0.AbstractC0022v
    /* renamed from: c */
    public final String mo98c(int i7) {
        return i7 == 0 ? "nodes" : super.mo98c(i7);
    }
}
