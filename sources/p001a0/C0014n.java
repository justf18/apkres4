package p001a0;

import androidx.compose.p008ui.platform.C0140h0;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.C0241u;
import p010b0.C0416h;
import p011b1.C0453s;
import p012b2.C0482g0;
import p187z.C2267r1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.n */
/* loaded from: classes.dex */
public final class C0014n extends AbstractC0022v {

    /* renamed from: c */
    public static final C0014n f34c = new C0014n(3, 0, 2);

    @Override // p001a0.AbstractC0022v
    /* renamed from: a */
    public final void mo96a(C0023w c0023w, C0241u c0241u, C2267r1 c2267r1, C0482g0 c0482g0) {
        int iM101c = c0023w.m101c(0);
        int iM101c2 = c0023w.m101c(1);
        int iM101c3 = c0023w.m101c(2);
        C0453s c0453s = (C0453s) c0241u.f1451f;
        C0170o2 c0170o2 = c0453s.f2481g;
        if (iM101c == iM101c2) {
            return;
        }
        for (int i7 = 0; i7 < iM101c3; i7++) {
            int i8 = iM101c > iM101c2 ? iM101c + i7 : iM101c;
            int i9 = iM101c > iM101c2 ? iM101c2 + i7 : (iM101c2 + iM101c3) - 2;
            C0416h c0416h = (C0416h) c0170o2.f862d;
            C0140h0 c0140h0 = (C0140h0) c0170o2.f863e;
            Object objM1435j = c0416h.m1435j(i8);
            c0140h0.invoke();
            ((C0416h) c0170o2.f862d).m1426a(i9, (C0453s) objM1435j);
            c0140h0.invoke();
        }
        c0453s.m1552B();
        c0453s.m1576w();
        c0453s.m1574u();
    }

    @Override // p001a0.AbstractC0022v
    /* renamed from: b */
    public final String mo97b(int i7) {
        return i7 == 0 ? "from" : i7 == 1 ? "to" : i7 == 2 ? "count" : super.mo97b(i7);
    }
}
