package p188z0;

import p011b1.AbstractC0422c0;
import p101m5.AbstractC1445k;
import p121p1.AbstractC1591h;
import p121p1.EnumC1594k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z0.f */
/* loaded from: classes.dex */
public abstract class AbstractC2297f {
    /* renamed from: c */
    public static void m5067c(AbstractC0422c0 abstractC0422c0, long j7) {
        long j8 = abstractC0422c0.f9366g;
        int i7 = AbstractC1591h.f6996b;
        abstractC0422c0.mo1467v(AbstractC1445k.m3507f(((int) (j7 >> 32)) + ((int) (j8 >> 32)), ((int) (j7 & 4294967295L)) + ((int) (j8 & 4294967295L))), null);
    }

    /* renamed from: d */
    public static void m5068d(AbstractC2297f abstractC2297f, AbstractC2298g abstractC2298g) {
        int i7 = AbstractC2300i.f9371b;
        C2299h c2299h = C2299h.f9367d;
        abstractC2297f.getClass();
        long jM3507f = AbstractC1445k.m3507f(0, 0);
        if (abstractC2297f.mo5064a() == EnumC1594k.f7007c || abstractC2297f.mo5065b() == 0) {
            long j7 = abstractC2298g.f9366g;
            int i8 = AbstractC1591h.f6996b;
            abstractC2298g.mo1467v(AbstractC1445k.m3507f(((int) (jM3507f >> 32)) + ((int) (j7 >> 32)), ((int) (jM3507f & 4294967295L)) + ((int) (j7 & 4294967295L))), c2299h);
        } else {
            int iMo5065b = abstractC2297f.mo5065b() - abstractC2298g.f9362c;
            int i9 = AbstractC1591h.f6996b;
            long jM3507f2 = AbstractC1445k.m3507f(iMo5065b - ((int) (jM3507f >> 32)), (int) (jM3507f & 4294967295L));
            long j8 = abstractC2298g.f9366g;
            abstractC2298g.mo1467v(AbstractC1445k.m3507f(((int) (jM3507f2 >> 32)) + ((int) (j8 >> 32)), ((int) (jM3507f2 & 4294967295L)) + ((int) (j8 & 4294967295L))), c2299h);
        }
    }

    /* renamed from: a */
    public abstract EnumC1594k mo5064a();

    /* renamed from: b */
    public abstract int mo5065b();
}
