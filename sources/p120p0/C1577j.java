package p120p0;

import p112o0.AbstractC1533a;
import p112o0.C1537e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p0.j */
/* loaded from: classes.dex */
public final class C1577j extends AbstractC1579l {

    /* renamed from: e */
    public final C1537e f6968e;

    public C1577j(C1537e c1537e) {
        this.f6968e = c1537e;
        long j7 = c1537e.f6919h;
        long j8 = c1537e.f6916e;
        long j9 = c1537e.f6917f;
        float fM3655b = AbstractC1533a.m3655b(j7);
        long j10 = c1537e.f6918g;
        boolean z6 = false;
        boolean z7 = fM3655b == AbstractC1533a.m3655b(j10) && AbstractC1533a.m3655b(j10) == AbstractC1533a.m3655b(j9) && AbstractC1533a.m3655b(j9) == AbstractC1533a.m3655b(j8);
        if (AbstractC1533a.m3656c(j7) == AbstractC1533a.m3656c(j10) && AbstractC1533a.m3656c(j10) == AbstractC1533a.m3656c(j9) && AbstractC1533a.m3656c(j9) == AbstractC1533a.m3656c(j8)) {
            z6 = true;
        }
        if (z7 && z6) {
            return;
        }
        new C1570c().m3725a(c1537e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1577j) {
            return AbstractC2326h.m5095a(this.f6968e, ((C1577j) obj).f6968e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6968e.hashCode();
    }
}
