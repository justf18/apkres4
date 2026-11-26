package p188z0;

import androidx.compose.p008ui.platform.C0172p0;
import java.util.ArrayList;
import java.util.List;
import p000a.AbstractC0000a;
import p011b1.AbstractC0422c0;
import p011b1.AbstractC0459v;
import p011b1.C0420b0;
import p121p1.C1584a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z0.j */
/* loaded from: classes.dex */
public final class C2301j extends AbstractC0459v {

    /* renamed from: b */
    public static final C2301j f9372b = new C2301j();

    @Override // p011b1.AbstractC0459v
    /* renamed from: m */
    public final C0420b0 mo1545m(AbstractC0422c0 abstractC0422c0, List list, long j7) {
        if (list.isEmpty()) {
            return AbstractC0422c0.m1455G(C1584a.m3750d(j7), C1584a.m3749c(j7), abstractC0422c0, C2299h.f9368e);
        }
        if (list.size() == 1) {
            AbstractC2298g abstractC2298gMo1490a = ((InterfaceC2296e) list.get(0)).mo1490a(j7);
            return AbstractC0422c0.m1455G(AbstractC0000a.m33r(abstractC2298gMo1490a.f9362c, C1584a.m3750d(j7), C1584a.m3748b(j7)), AbstractC0000a.m33r(abstractC2298gMo1490a.f9363d, C1584a.m3749c(j7), C1584a.m3747a(j7)), abstractC0422c0, new C0172p0(20, abstractC2298gMo1490a));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.add(((InterfaceC2296e) list.get(i7)).mo1490a(j7));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i8 = 0; i8 < size2; i8++) {
            AbstractC2298g abstractC2298g = (AbstractC2298g) arrayList.get(i8);
            iMax = Math.max(abstractC2298g.f9362c, iMax);
            iMax2 = Math.max(abstractC2298g.f9363d, iMax2);
        }
        return AbstractC0422c0.m1455G(AbstractC0000a.m33r(iMax, C1584a.m3750d(j7), C1584a.m3748b(j7)), AbstractC0000a.m33r(iMax2, C1584a.m3749c(j7), C1584a.m3747a(j7)), abstractC0422c0, new C0172p0(21, arrayList));
    }
}
