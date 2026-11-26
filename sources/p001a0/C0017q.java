package p001a0;

import androidx.compose.p008ui.platform.C0140h0;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.C0241u;
import p010b0.C0416h;
import p011b1.C0453s;
import p012b2.C0482g0;
import p187z.AbstractC2233g0;
import p187z.C2267r1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a0.q */
/* loaded from: classes.dex */
public final class C0017q extends AbstractC0022v {

    /* renamed from: c */
    public static final C0017q f37c = new C0017q(2, 0, 2);

    @Override // p001a0.AbstractC0022v
    /* renamed from: a */
    public final void mo96a(C0023w c0023w, C0241u c0241u, C2267r1 c2267r1, C0482g0 c0482g0) {
        int iM101c = c0023w.m101c(0);
        int iM101c2 = c0023w.m101c(1);
        C0453s c0453s = (C0453s) c0241u.f1451f;
        c0453s.getClass();
        if (iM101c2 < 0) {
            throw new IllegalArgumentException(AbstractC2233g0.m4894a("count (", iM101c2, ") must be greater than 0").toString());
        }
        int i7 = (iM101c2 + iM101c) - 1;
        if (iM101c > i7) {
            return;
        }
        while (true) {
            C0170o2 c0170o2 = c0453s.f2481g;
            Object objM1435j = ((C0416h) c0170o2.f862d).m1435j(i7);
            ((C0140h0) c0170o2.f863e).invoke();
            c0453s.m1551A((C0453s) objM1435j);
            if (i7 == iM101c) {
                return;
            } else {
                i7--;
            }
        }
    }

    @Override // p001a0.AbstractC0022v
    /* renamed from: b */
    public final String mo97b(int i7) {
        return i7 == 0 ? "removeIndex" : i7 == 1 ? "count" : super.mo97b(i7);
    }
}
