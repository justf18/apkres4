package p182y1;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y1.l */
/* loaded from: classes.dex */
public final class C2190l {

    /* renamed from: a */
    public AbstractC2193o f9020a;

    /* renamed from: b */
    public ArrayList f9021b;

    /* renamed from: a */
    public static long m4863a(C2184f c2184f, long j7) {
        AbstractC2193o abstractC2193o = c2184f.f9008d;
        ArrayList arrayList = c2184f.f9015k;
        if (abstractC2193o instanceof C2188j) {
            return j7;
        }
        int size = arrayList.size();
        long jMin = j7;
        for (int i7 = 0; i7 < size; i7++) {
            InterfaceC2182d interfaceC2182d = (InterfaceC2182d) arrayList.get(i7);
            if (interfaceC2182d instanceof C2184f) {
                C2184f c2184f2 = (C2184f) interfaceC2182d;
                if (c2184f2.f9008d != abstractC2193o) {
                    jMin = Math.min(jMin, m4863a(c2184f2, c2184f2.f9010f + j7));
                }
            }
        }
        C2184f c2184f3 = abstractC2193o.f9038i;
        C2184f c2184f4 = abstractC2193o.f9037h;
        if (c2184f != c2184f3) {
            return jMin;
        }
        long jMo4836j = j7 - abstractC2193o.mo4836j();
        return Math.min(Math.min(jMin, m4863a(c2184f4, jMo4836j)), jMo4836j - c2184f4.f9010f);
    }

    /* renamed from: b */
    public static long m4864b(C2184f c2184f, long j7) {
        AbstractC2193o abstractC2193o = c2184f.f9008d;
        ArrayList arrayList = c2184f.f9015k;
        if (abstractC2193o instanceof C2188j) {
            return j7;
        }
        int size = arrayList.size();
        long jMax = j7;
        for (int i7 = 0; i7 < size; i7++) {
            InterfaceC2182d interfaceC2182d = (InterfaceC2182d) arrayList.get(i7);
            if (interfaceC2182d instanceof C2184f) {
                C2184f c2184f2 = (C2184f) interfaceC2182d;
                if (c2184f2.f9008d != abstractC2193o) {
                    jMax = Math.max(jMax, m4864b(c2184f2, c2184f2.f9010f + j7));
                }
            }
        }
        C2184f c2184f3 = abstractC2193o.f9037h;
        C2184f c2184f4 = abstractC2193o.f9038i;
        if (c2184f != c2184f3) {
            return jMax;
        }
        long jMo4836j = abstractC2193o.mo4836j() + j7;
        return Math.max(Math.max(jMax, m4864b(c2184f4, jMo4836j)), jMo4836j - c2184f4.f9010f);
    }
}
