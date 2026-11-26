package p049g0;

import java.io.Serializable;
import java.util.ArrayList;
import p093l5.InterfaceC1378a;
import p186y5.InterfaceC2212e;
import p186y5.InterfaceC2213f;
import p187z.C2225d1;
import p187z.C2250m;
import p187z.InterfaceC2247l;
import p193z5.AbstractC2327i;
import p193z5.AbstractC2334p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g0.b */
/* loaded from: classes.dex */
public final class C0838b implements InterfaceC2212e, InterfaceC2213f, InterfaceC1378a {

    /* renamed from: c */
    public final int f5194c;

    /* renamed from: d */
    public final boolean f5195d;

    /* renamed from: e */
    public AbstractC2327i f5196e;

    /* renamed from: f */
    public C2225d1 f5197f;

    /* renamed from: g */
    public ArrayList f5198g;

    public C0838b(int i7, boolean z6, AbstractC2327i abstractC2327i) {
        this.f5194c = i7;
        this.f5195d = z6;
        this.f5196e = abstractC2327i;
    }

    /* renamed from: a */
    public final Object m2519a(Object obj, InterfaceC2247l interfaceC2247l, int i7) {
        C2250m c2250m = (C2250m) interfaceC2247l;
        c2250m.m4920C(this.f5194c);
        m2520b(c2250m);
        int iM2529a = c2250m.m4933b(this) ? AbstractC0843g.m2529a(2, 1) : AbstractC0843g.m2529a(1, 1);
        Object obj2 = this.f5196e;
        AbstractC2334p.m5110d(3, obj2);
        Object objMo2521c = ((InterfaceC2213f) obj2).mo2521c(obj, c2250m, Integer.valueOf(iM2529a | i7));
        C2225d1 c2225d1M4942k = c2250m.m4942k();
        if (c2225d1M4942k != null) {
            c2225d1M4942k.f9106d = new C0837a(i7, 0, this, obj);
        }
        return objMo2521c;
    }

    /* renamed from: b */
    public final void m2520b(InterfaceC2247l interfaceC2247l) {
        C2225d1 c2225d1M4945n;
        if (!this.f5195d || (c2225d1M4945n = ((C2250m) interfaceC2247l).m4945n()) == null) {
            return;
        }
        c2225d1M4945n.f9103a |= 1;
        if (AbstractC0843g.m2531c(this.f5197f, c2225d1M4945n)) {
            this.f5197f = c2225d1M4945n;
            return;
        }
        ArrayList arrayList = this.f5198g;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f5198g = arrayList2;
            arrayList2.add(c2225d1M4945n);
            return;
        }
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (AbstractC0843g.m2531c((C2225d1) arrayList.get(i7), c2225d1M4945n)) {
                arrayList.set(i7, c2225d1M4945n);
                return;
            }
        }
        arrayList.add(c2225d1M4945n);
    }

    @Override // p186y5.InterfaceC2213f
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo2521c(Object obj, Object obj2, Serializable serializable) {
        return m2519a(obj, (InterfaceC2247l) obj2, ((Number) serializable).intValue());
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        C2250m c2250m = (C2250m) ((InterfaceC2247l) obj);
        c2250m.m4920C(this.f5194c);
        m2520b(c2250m);
        int iM2529a = iIntValue | (c2250m.m4933b(this) ? AbstractC0843g.m2529a(2, 0) : AbstractC0843g.m2529a(1, 0));
        Object obj3 = this.f5196e;
        AbstractC2334p.m5110d(2, obj3);
        Object objInvoke = ((InterfaceC2212e) obj3).invoke(c2250m, Integer.valueOf(iM2529a));
        C2225d1 c2225d1M4942k = c2250m.m4942k();
        if (c2225d1M4942k != null) {
            AbstractC2334p.m5110d(2, this);
            c2225d1M4942k.f9106d = this;
        }
        return objInvoke;
    }
}
