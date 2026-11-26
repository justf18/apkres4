package p001a0;

import androidx.emoji2.text.C0241u;
import java.util.ArrayList;
import p012b2.C0482g0;
import p187z.AbstractC2253n;
import p187z.C2225d1;
import p187z.C2246k1;
import p187z.C2265r;
import p187z.C2267r1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.t */
/* loaded from: classes.dex */
public final class C0020t extends AbstractC0022v {

    /* renamed from: c */
    public static final C0020t f40c = new C0020t(1, 1);

    @Override // p001a0.AbstractC0022v
    /* renamed from: a */
    public final void mo96a(C0023w c0023w, C0241u c0241u, C2267r1 c2267r1, C0482g0 c0482g0) {
        Object objM102d = c0023w.m102d(0);
        int iM101c = c0023w.m101c(0);
        if (objM102d instanceof C2246k1) {
            ((ArrayList) c0482g0.f2675c).add(((C2246k1) objM102d).f9196a);
        }
        int i7 = c2267r1.f9316r;
        int iM5022A = c2267r1.m5022A(c2267r1.f9300b, c2267r1.m5041n(i7));
        int iM5033f = c2267r1.m5033f(c2267r1.f9300b, c2267r1.m5041n(i7 + 1));
        int i8 = iM5022A + iM101c;
        if (i8 < iM5022A || i8 >= iM5033f) {
            AbstractC2253n.m4974p(("Write to an invalid slot index " + iM101c + " for group " + i7).toString());
            throw null;
        }
        int iM5034g = c2267r1.m5034g(i8);
        Object[] objArr = c2267r1.f9301c;
        Object obj = objArr[iM5034g];
        objArr[iM5034g] = objM102d;
        if (obj instanceof C2246k1) {
            ((ArrayList) c0482g0.f2676d).add(((C2246k1) obj).f9196a);
        } else if (obj instanceof C2225d1) {
            C2225d1 c2225d1 = (C2225d1) obj;
            C2265r c2265r = c2225d1.f9104b;
            if (c2265r != null) {
                c2265r.m5018s();
            }
            c2225d1.f9104b = null;
            c2225d1.f9108f = null;
            c2225d1.f9109g = null;
        }
    }

    @Override // p001a0.AbstractC0022v
    /* renamed from: b */
    public final String mo97b(int i7) {
        return i7 == 0 ? "groupSlotIndex" : super.mo97b(i7);
    }

    @Override // p001a0.AbstractC0022v
    /* renamed from: c */
    public final String mo98c(int i7) {
        return i7 == 0 ? "value" : super.mo98c(i7);
    }
}
