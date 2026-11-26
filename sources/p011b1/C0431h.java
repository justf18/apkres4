package p011b1;

import java.util.LinkedHashMap;
import java.util.List;
import p010b0.C0413e;
import p010b0.C0416h;
import p093l5.C1386i;
import p101m5.C1455u;
import p121p1.AbstractC1593j;
import p188z0.AbstractC2292a;
import p188z0.AbstractC2298g;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.h */
/* loaded from: classes.dex */
public final class C0431h extends AbstractC0424d0 {
    @Override // p011b1.AbstractC0424d0
    /* renamed from: I */
    public final void mo1464I() {
        C0463x c0463x = this.f2358k.f2446k.f2498x.f2346o;
        AbstractC2326h.m5096b(c0463x);
        c0463x.m1611B();
    }

    @Override // p188z0.InterfaceC2296e
    /* renamed from: a */
    public final AbstractC2298g mo1490a(long j7) {
        List listM1430e;
        C1386i c1386i;
        LinkedHashMap linkedHashMap;
        m5072x(j7);
        AbstractC0446o0 abstractC0446o0 = this.f2358k;
        C0416h c0416hM1570q = abstractC0446o0.f2446k.m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                C0463x c0463x = ((C0453s) objArr[i8]).f2498x.f2346o;
                AbstractC2326h.m5096b(c0463x);
                c0463x.f2525k = 3;
                i8++;
            } while (i8 < i7);
        }
        C0453s c0453s = abstractC0446o0.f2446k;
        AbstractC0459v abstractC0459v = c0453s.f2491q;
        C0463x c0463x2 = c0453s.f2498x.f2346o;
        AbstractC2326h.m5096b(c0463x2);
        C0416h c0416h = c0463x2.f2532r;
        C0418a0 c0418a0 = c0463x2.f2536v;
        c0418a0.f2332a.m1563j();
        if (c0463x2.f2533s) {
            C0453s c0453s2 = c0418a0.f2332a;
            C0416h c0416hM1570q2 = c0453s2.m1570q();
            int i9 = c0416hM1570q2.f2331e;
            if (i9 > 0) {
                Object[] objArr2 = c0416hM1570q2.f2329c;
                int i10 = 0;
                do {
                    C0453s c0453s3 = (C0453s) objArr2[i10];
                    if (c0416h.f2331e <= i10) {
                        C0463x c0463x3 = c0453s3.f2498x.f2346o;
                        AbstractC2326h.m5096b(c0463x3);
                        c0416h.m1427b(c0463x3);
                    } else {
                        C0463x c0463x4 = c0453s3.f2498x.f2346o;
                        AbstractC2326h.m5096b(c0463x4);
                        Object[] objArr3 = c0416h.f2329c;
                        Object obj = objArr3[i10];
                        objArr3[i10] = c0463x4;
                    }
                    i10++;
                } while (i10 < i9);
            }
            c0416h.m1436k(((C0413e) c0453s2.m1563j()).f2323c.f2331e, c0416h.f2331e);
            c0463x2.f2533s = false;
            listM1430e = c0416h.m1430e();
        } else {
            listM1430e = c0416h.m1430e();
        }
        C0420b0 c0420b0Mo1545m = abstractC0459v.mo1545m(this, listM1430e, j7);
        if (c0420b0Mo1545m != null) {
            m5071w(AbstractC1593j.m3768d(c0420b0Mo1545m.f2350a, c0420b0Mo1545m.f2351b));
            c1386i = C1386i.f6605a;
        } else {
            c1386i = null;
        }
        if (c1386i == null) {
            m5071w(0L);
        }
        if (!AbstractC2326h.m5095a(this.f2362o, c0420b0Mo1545m) && c0420b0Mo1545m != null && (linkedHashMap = this.f2360m) != null && !linkedHashMap.isEmpty()) {
            LinkedHashMap linkedHashMap2 = this.f2360m;
            C1455u c1455u = C1455u.f6720c;
            if (!c1455u.equals(linkedHashMap2)) {
                C0463x c0463x5 = abstractC0446o0.f2446k.f2498x.f2346o;
                AbstractC2326h.m5096b(c0463x5);
                c0463x5.f2531q.m1585f();
                LinkedHashMap linkedHashMap3 = this.f2360m;
                if (linkedHashMap3 == null) {
                    linkedHashMap3 = new LinkedHashMap();
                    this.f2360m = linkedHashMap3;
                }
                linkedHashMap3.clear();
                linkedHashMap3.putAll(c1455u);
            }
        }
        this.f2362o = c0420b0Mo1545m;
        return this;
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: y */
    public final int mo1462y(AbstractC2292a abstractC2292a) {
        C0463x c0463x = this.f2358k.f2446k.f2498x.f2346o;
        AbstractC2326h.m5096b(c0463x);
        C0455t c0455t = c0463x.f2531q;
        C0418a0 c0418a0 = c0463x.f2536v;
        if (c0418a0.f2333b == 2) {
            c0455t.f2504d = true;
            if (c0455t.f2502b) {
                c0418a0.f2338g = true;
                c0418a0.f2339h = true;
            }
        } else {
            c0455t.f2505e = true;
        }
        C0431h c0431h = c0463x.mo1437g().f2395G;
        if (c0431h != null) {
            c0431h.f2355i = true;
        }
        c0463x.mo1439j();
        C0431h c0431h2 = c0463x.mo1437g().f2395G;
        if (c0431h2 != null) {
            c0431h2.f2355i = false;
        }
        Integer num = (Integer) c0455t.f2507g.get(abstractC2292a);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f2363p.put(abstractC2292a, Integer.valueOf(iIntValue));
        return iIntValue;
    }
}
