package p121p1;

import p101m5.AbstractC1445k;
import p112o0.AbstractC1538f;
import p126q.C1674u;
import p128q1.AbstractC1693b;
import p128q1.InterfaceC1692a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p1.b */
/* loaded from: classes.dex */
public interface InterfaceC1585b {
    /* renamed from: b */
    float mo1466b();

    /* renamed from: e */
    default float mo1588e(float f7) {
        return getDensity() * f7;
    }

    float getDensity();

    /* renamed from: h */
    default float mo1589h(long j7) {
        float fM3819c;
        float fMo1466b;
        if (!C1597n.m3821a(AbstractC1596m.m3818b(j7), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        C1674u c1674u = AbstractC1693b.f7301a;
        if (mo1466b() < AbstractC1693b.f7303c || ((Boolean) AbstractC1590g.f6994a.getValue()).booleanValue()) {
            fM3819c = AbstractC1596m.m3819c(j7);
            fMo1466b = mo1466b();
        } else {
            InterfaceC1692a interfaceC1692aM3966a = AbstractC1693b.m3966a(mo1466b());
            fM3819c = AbstractC1596m.m3819c(j7);
            if (interfaceC1692aM3966a != null) {
                return interfaceC1692aM3966a.mo3816a(fM3819c);
            }
            fMo1466b = mo1466b();
        }
        return fMo1466b * fM3819c;
    }

    /* renamed from: n */
    default long mo1590n(long j7) {
        long j8 = AbstractC1589f.f6992b;
        if (j7 == j8) {
            return AbstractC1538f.f6921b;
        }
        if (j7 == j8) {
            throw new IllegalStateException("DpSize is unspecified");
        }
        float fMo1588e = mo1588e(Float.intBitsToFloat((int) (j7 >> 32)));
        if (j7 != j8) {
            return AbstractC1445k.m3509h(fMo1588e, mo1588e(Float.intBitsToFloat((int) (j7 & 4294967295L))));
        }
        throw new IllegalStateException("DpSize is unspecified");
    }

    /* renamed from: o */
    default float mo1591o(long j7) {
        if (C1597n.m3821a(AbstractC1596m.m3818b(j7), 4294967296L)) {
            return mo1588e(mo1589h(j7));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }
}
