package p188z0;

import p000a.AbstractC0000a;
import p101m5.AbstractC1445k;
import p121p1.AbstractC1591h;
import p121p1.AbstractC1593j;
import p121p1.C1584a;
import p186y5.InterfaceC2210c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z0.g */
/* loaded from: classes.dex */
public abstract class AbstractC2298g {

    /* renamed from: c */
    public int f9362c;

    /* renamed from: d */
    public int f9363d;

    /* renamed from: e */
    public long f9364e = AbstractC1593j.m3768d(0, 0);

    /* renamed from: f */
    public long f9365f = AbstractC2300i.f9370a;

    /* renamed from: g */
    public long f9366g = AbstractC1591h.f6995a;

    /* renamed from: t */
    public final int m5069t() {
        return (int) (this.f9364e >> 32);
    }

    /* renamed from: u */
    public final void m5070u() {
        this.f9362c = AbstractC0000a.m33r((int) (this.f9364e >> 32), C1584a.m3750d(this.f9365f), C1584a.m3748b(this.f9365f));
        int iM33r = AbstractC0000a.m33r((int) (this.f9364e & 4294967295L), C1584a.m3749c(this.f9365f), C1584a.m3747a(this.f9365f));
        this.f9363d = iM33r;
        int i7 = this.f9362c;
        long j7 = this.f9364e;
        this.f9366g = AbstractC1445k.m3507f((i7 - ((int) (j7 >> 32))) / 2, (iM33r - ((int) (j7 & 4294967295L))) / 2);
    }

    /* renamed from: v */
    public abstract void mo1467v(long j7, InterfaceC2210c interfaceC2210c);

    /* renamed from: w */
    public final void m5071w(long j7) {
        if (this.f9364e == j7) {
            return;
        }
        this.f9364e = j7;
        m5070u();
    }

    /* renamed from: x */
    public final void m5072x(long j7) {
        if (this.f9365f == j7) {
            return;
        }
        this.f9365f = j7;
        m5070u();
    }
}
