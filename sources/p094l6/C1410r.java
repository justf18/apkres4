package p094l6;

import p071i6.C1034f;
import p071i6.InterfaceC1026c0;
import p102m6.C1480w;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.r */
/* loaded from: classes.dex */
public final class C1410r implements InterfaceC1026c0 {

    /* renamed from: c */
    public final C1480w f6668c;

    /* renamed from: d */
    public final long f6669d;

    /* renamed from: e */
    public final Object f6670e;

    /* renamed from: f */
    public final C1034f f6671f;

    public C1410r(C1480w c1480w, long j7, Object obj, C1034f c1034f) {
        this.f6668c = c1480w;
        this.f6669d = j7;
        this.f6670e = obj;
        this.f6671f = c1034f;
    }

    @Override // p071i6.InterfaceC1026c0
    /* renamed from: a */
    public final void mo2856a() {
        C1480w c1480w = this.f6668c;
        synchronized (c1480w) {
            if (this.f6669d < c1480w.m3570o()) {
                return;
            }
            Object[] objArr = c1480w.f6768g;
            AbstractC2326h.m5096b(objArr);
            long j7 = this.f6669d;
            if (objArr[((int) j7) & (objArr.length - 1)] != this) {
                return;
            }
            AbstractC1412t.m3399a(objArr, j7, AbstractC1412t.f6679a);
            c1480w.m3566j();
        }
    }
}
