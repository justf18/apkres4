package p187z;

import androidx.compose.p008ui.platform.C0140h0;
import java.util.ArrayList;
import p048g.AbstractC0836a;
import p071i6.C1034f;
import p074j1.C1106f;
import p121p1.AbstractC1593j;
import p124p5.InterfaceC1637g;
import p124p5.InterfaceC1638h;
import p124p5.InterfaceC1639i;
import p132q5.EnumC1729a;
import p139r5.AbstractC1797c;
import p186y5.InterfaceC2210c;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;
import p193z5.C2331m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.f */
/* loaded from: classes.dex */
public final class C2229f implements InterfaceC2254n0 {

    /* renamed from: c */
    public final C0140h0 f9120c;

    /* renamed from: e */
    public Throwable f9122e;

    /* renamed from: d */
    public final Object f9121d = new Object();

    /* renamed from: f */
    public ArrayList f9123f = new ArrayList();

    /* renamed from: g */
    public ArrayList f9124g = new ArrayList();

    public C2229f(C0140h0 c0140h0) {
        this.f9120c = c0140h0;
    }

    /* renamed from: a */
    public final void m4893a(long j7) {
        Object objM2506t;
        synchronized (this.f9121d) {
            try {
                ArrayList arrayList = this.f9123f;
                this.f9123f = this.f9124g;
                this.f9124g = arrayList;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    C2226e c2226e = (C2226e) arrayList.get(i7);
                    C1034f c1034f = c2226e.f9111b;
                    try {
                        objM2506t = c2226e.f9110a.invoke(Long.valueOf(j7));
                    } catch (Throwable th) {
                        objM2506t = AbstractC0836a.m2506t(th);
                    }
                    c1034f.mo2562g(objM2506t);
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: e */
    public final InterfaceC1639i mo357e(InterfaceC1638h interfaceC1638h) {
        return AbstractC1593j.m3762T(this, interfaceC1638h);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: l */
    public final InterfaceC1637g mo358l(InterfaceC1638h interfaceC1638h) {
        return AbstractC1593j.m3791u(this, interfaceC1638h);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: p */
    public final Object mo359p(Object obj, InterfaceC2212e interfaceC2212e) {
        return interfaceC2212e.invoke(obj, this);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: q */
    public final InterfaceC1639i mo360q(InterfaceC1639i interfaceC1639i) {
        return AbstractC1593j.m3766Z(this, interfaceC1639i);
    }

    @Override // p187z.InterfaceC2254n0
    /* renamed from: y */
    public final Object mo361y(InterfaceC2210c interfaceC2210c, AbstractC1797c abstractC1797c) {
        C1034f c1034f = new C1034f(1, AbstractC1593j.m3757O(abstractC1797c));
        c1034f.m2873r();
        C2331m c2331m = new C2331m();
        synchronized (this.f9121d) {
            Throwable th = this.f9122e;
            if (th != null) {
                c1034f.mo2562g(AbstractC0836a.m2506t(th));
            } else {
                c2331m.f9483c = new C2226e(c1034f, interfaceC2210c);
                boolean zIsEmpty = this.f9123f.isEmpty();
                ArrayList arrayList = this.f9123f;
                Object obj = c2331m.f9483c;
                if (obj == null) {
                    AbstractC2326h.m5102h("awaiter");
                    throw null;
                }
                arrayList.add((C2226e) obj);
                c1034f.m2875t(new C1106f(3, this, c2331m));
                if (zIsEmpty) {
                    try {
                        this.f9120c.invoke();
                    } catch (Throwable th2) {
                        synchronized (this.f9121d) {
                            try {
                                if (this.f9122e == null) {
                                    this.f9122e = th2;
                                    ArrayList arrayList2 = this.f9123f;
                                    int size = arrayList2.size();
                                    for (int i7 = 0; i7 < size; i7++) {
                                        ((C2226e) arrayList2.get(i7)).f9111b.mo2562g(AbstractC0836a.m2506t(th2));
                                    }
                                    this.f9123f.clear();
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        Object objM2872q = c1034f.m2872q();
        EnumC1729a enumC1729a = EnumC1729a.f7419c;
        return objM2872q;
    }
}
