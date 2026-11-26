package p187z;

import p126q.C1667n;
import p126q.C1668o;
import p186y5.InterfaceC2212e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.d1 */
/* loaded from: classes.dex */
public final class C2225d1 {

    /* renamed from: a */
    public int f9103a;

    /* renamed from: b */
    public C2265r f9104b;

    /* renamed from: c */
    public C2220c f9105c;

    /* renamed from: d */
    public InterfaceC2212e f9106d;

    /* renamed from: e */
    public int f9107e;

    /* renamed from: f */
    public C1667n f9108f;

    /* renamed from: g */
    public C1668o f9109g;

    public C2225d1(C2265r c2265r) {
        this.f9104b = c2265r;
    }

    /* renamed from: a */
    public final boolean m4887a() {
        C2220c c2220c;
        return (this.f9104b == null || (c2220c = this.f9105c) == null || c2220c.f9092a == Integer.MIN_VALUE) ? false : true;
    }

    /* renamed from: b */
    public final int m4888b(Object obj) {
        int iM5013n;
        C2265r c2265r = this.f9104b;
        if (c2265r == null || (iM5013n = c2265r.m5013n(this, obj)) == 0) {
            return 1;
        }
        return iM5013n;
    }

    /* renamed from: c */
    public final void m4889c(boolean z6) {
        if (z6) {
            this.f9103a |= 32;
        } else {
            this.f9103a &= -33;
        }
    }
}
