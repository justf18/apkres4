package p042f1;

import androidx.compose.p008ui.platform.C0172p0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000a.AbstractC0000a;
import p010b0.C0416h;
import p011b1.AbstractC0446o0;
import p011b1.AbstractC0459v;
import p011b1.C0453s;
import p081k0.AbstractC1173c;
import p101m5.AbstractC1445k;
import p101m5.AbstractC1446l;
import p101m5.C1454t;
import p112o0.C1535c;
import p112o0.C1536d;
import p179x4.AbstractC2167e;
import p186y5.InterfaceC2210c;
import p188z0.InterfaceC2293b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f1.j */
/* loaded from: classes.dex */
public final class C0810j {

    /* renamed from: a */
    public final AbstractC1173c f5085a;

    /* renamed from: b */
    public final boolean f5086b;

    /* renamed from: c */
    public final C0453s f5087c;

    /* renamed from: d */
    public final C0806f f5088d;

    /* renamed from: e */
    public boolean f5089e;

    /* renamed from: f */
    public C0810j f5090f;

    /* renamed from: g */
    public final int f5091g;

    public C0810j(AbstractC1173c abstractC1173c, boolean z6, C0453s c0453s, C0806f c0806f) {
        this.f5085a = abstractC1173c;
        this.f5086b = z6;
        this.f5087c = c0453s;
        this.f5088d = c0806f;
        this.f5091g = c0453s.f2478d;
    }

    /* renamed from: a */
    public final C0810j m2422a(AbstractC0804d abstractC0804d, InterfaceC2210c interfaceC2210c) {
        C0806f c0806f = new C0806f();
        c0806f.f5081d = false;
        c0806f.f5082e = false;
        interfaceC2210c.invoke(c0806f);
        C0810j c0810j = new C0810j(new C0809i(interfaceC2210c), false, new C0453s(this.f5091g + 2000000000, true), c0806f);
        c0810j.f5089e = true;
        c0810j.f5090f = this;
        return c0810j;
    }

    /* renamed from: b */
    public final void m2423b(C0453s c0453s, ArrayList arrayList) {
        C0416h c0416hM1569p = c0453s.m1569p();
        int i7 = c0416hM1569p.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1569p.f2329c;
            int i8 = 0;
            do {
                C0453s c0453s2 = (C0453s) objArr[i8];
                if (c0453s2.m1577x()) {
                    if (c0453s2.f2497w.m1501d(8)) {
                        arrayList.add(AbstractC0000a.m11b(c0453s2, this.f5086b));
                    } else {
                        m2423b(c0453s2, arrayList);
                    }
                }
                i8++;
            } while (i8 < i7);
        }
    }

    /* renamed from: c */
    public final AbstractC0446o0 m2424c() {
        if (!this.f5089e) {
            AbstractC0000a.m6L(this.f5087c);
            return AbstractC0459v.m1605n(this.f5085a, 8);
        }
        C0810j c0810jM2430i = m2430i();
        if (c0810jM2430i != null) {
            return c0810jM2430i.m2424c();
        }
        return null;
    }

    /* renamed from: d */
    public final void m2425d(ArrayList arrayList) {
        List listM2433l = m2433l(false);
        int size = listM2433l.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0810j c0810j = (C0810j) listM2433l.get(i7);
            if (c0810j.m2431j()) {
                arrayList.add(c0810j);
            } else if (!c0810j.f5088d.f5082e) {
                c0810j.m2425d(arrayList);
            }
        }
    }

    /* renamed from: e */
    public final C1536d m2426e() {
        AbstractC0446o0 abstractC0446o0M2424c = m2424c();
        if (abstractC0446o0M2424c != null) {
            if (!abstractC0446o0M2424c.mo1494V().f6090n) {
                abstractC0446o0M2424c = null;
            }
            if (abstractC0446o0M2424c != null) {
                return AbstractC2167e.m4825b(abstractC0446o0M2424c).mo1544r(abstractC0446o0M2424c, true);
            }
        }
        return C1536d.f6907e;
    }

    /* renamed from: f */
    public final C1536d m2427f() {
        AbstractC0446o0 abstractC0446o0M2424c = m2424c();
        if (abstractC0446o0M2424c != null) {
            if (!abstractC0446o0M2424c.mo1494V().f6090n) {
                abstractC0446o0M2424c = null;
            }
            if (abstractC0446o0M2424c != null) {
                InterfaceC2293b interfaceC2293bM4825b = AbstractC2167e.m4825b(abstractC0446o0M2424c);
                C1536d c1536dMo1544r = AbstractC2167e.m4825b(abstractC0446o0M2424c).mo1544r(abstractC0446o0M2424c, true);
                float fMo1543p = (int) (interfaceC2293bM4825b.mo1543p() >> 32);
                float fMo1543p2 = (int) (interfaceC2293bM4825b.mo1543p() & 4294967295L);
                float fM31q = AbstractC0000a.m31q(c1536dMo1544r.f6908a, 0.0f, fMo1543p);
                float fM31q2 = AbstractC0000a.m31q(c1536dMo1544r.f6909b, 0.0f, fMo1543p2);
                float fM31q3 = AbstractC0000a.m31q(c1536dMo1544r.f6910c, 0.0f, fMo1543p);
                float fM31q4 = AbstractC0000a.m31q(c1536dMo1544r.f6911d, 0.0f, fMo1543p2);
                if (fM31q != fM31q3 && fM31q2 != fM31q4) {
                    long jMo1529c = interfaceC2293bM4825b.mo1529c(AbstractC1445k.m3508g(fM31q, fM31q2));
                    long jMo1529c2 = interfaceC2293bM4825b.mo1529c(AbstractC1445k.m3508g(fM31q3, fM31q2));
                    long jMo1529c3 = interfaceC2293bM4825b.mo1529c(AbstractC1445k.m3508g(fM31q3, fM31q4));
                    long jMo1529c4 = interfaceC2293bM4825b.mo1529c(AbstractC1445k.m3508g(fM31q, fM31q4));
                    float fM3660b = C1535c.m3660b(jMo1529c);
                    float[] fArr = {C1535c.m3660b(jMo1529c2), C1535c.m3660b(jMo1529c4), C1535c.m3660b(jMo1529c3)};
                    for (int i7 = 0; i7 < 3; i7++) {
                        fM3660b = Math.min(fM3660b, fArr[i7]);
                    }
                    float fM3661c = C1535c.m3661c(jMo1529c);
                    float[] fArr2 = {C1535c.m3661c(jMo1529c2), C1535c.m3661c(jMo1529c4), C1535c.m3661c(jMo1529c3)};
                    for (int i8 = 0; i8 < 3; i8++) {
                        fM3661c = Math.min(fM3661c, fArr2[i8]);
                    }
                    float fM3660b2 = C1535c.m3660b(jMo1529c);
                    float[] fArr3 = {C1535c.m3660b(jMo1529c2), C1535c.m3660b(jMo1529c4), C1535c.m3660b(jMo1529c3)};
                    for (int i9 = 0; i9 < 3; i9++) {
                        fM3660b2 = Math.max(fM3660b2, fArr3[i9]);
                    }
                    float fM3661c2 = C1535c.m3661c(jMo1529c);
                    float[] fArr4 = {C1535c.m3661c(jMo1529c2), C1535c.m3661c(jMo1529c4), C1535c.m3661c(jMo1529c3)};
                    for (int i10 = 0; i10 < 3; i10++) {
                        fM3661c2 = Math.max(fM3661c2, fArr4[i10]);
                    }
                    return new C1536d(fM3660b, fM3661c, fM3660b2, fM3661c2);
                }
            }
        }
        return C1536d.f6907e;
    }

    /* renamed from: g */
    public final List m2428g(boolean z6, boolean z7) {
        if (!z6 && this.f5088d.f5082e) {
            return C1454t.f6719c;
        }
        if (!m2431j()) {
            return m2433l(z7);
        }
        ArrayList arrayList = new ArrayList();
        m2425d(arrayList);
        return arrayList;
    }

    /* renamed from: h */
    public final C0806f m2429h() {
        boolean zM2431j = m2431j();
        C0806f c0806f = this.f5088d;
        if (!zM2431j) {
            return c0806f;
        }
        C0806f c0806f2 = new C0806f();
        c0806f2.f5081d = c0806f.f5081d;
        c0806f2.f5082e = c0806f.f5082e;
        c0806f2.f5080c.putAll(c0806f.f5080c);
        m2432k(c0806f2);
        return c0806f2;
    }

    /* renamed from: i */
    public final C0810j m2430i() {
        C0453s c0453sM1566m;
        C0810j c0810j = this.f5090f;
        if (c0810j != null) {
            return c0810j;
        }
        C0453s c0453s = this.f5087c;
        boolean z6 = this.f5086b;
        if (z6) {
            c0453sM1566m = c0453s.m1566m();
            while (c0453sM1566m != null) {
                C0806f c0806fM1564k = c0453sM1566m.m1564k();
                if (c0806fM1564k != null && c0806fM1564k.f5081d) {
                    break;
                }
                c0453sM1566m = c0453sM1566m.m1566m();
            }
            c0453sM1566m = null;
        } else {
            c0453sM1566m = null;
        }
        if (c0453sM1566m == null) {
            C0453s c0453sM1566m2 = c0453s.m1566m();
            while (true) {
                if (c0453sM1566m2 == null) {
                    c0453sM1566m = null;
                    break;
                }
                if (c0453sM1566m2.f2497w.m1501d(8)) {
                    c0453sM1566m = c0453sM1566m2;
                    break;
                }
                c0453sM1566m2 = c0453sM1566m2.m1566m();
            }
        }
        if (c0453sM1566m == null) {
            return null;
        }
        return AbstractC0000a.m11b(c0453sM1566m, z6);
    }

    /* renamed from: j */
    public final boolean m2431j() {
        return this.f5086b && this.f5088d.f5081d;
    }

    /* renamed from: k */
    public final void m2432k(C0806f c0806f) {
        if (this.f5088d.f5082e) {
            return;
        }
        List listM2433l = m2433l(false);
        int size = listM2433l.size();
        for (int i7 = 0; i7 < size; i7++) {
            C0810j c0810j = (C0810j) listM2433l.get(i7);
            if (!c0810j.m2431j()) {
                C0806f c0806f2 = c0810j.f5088d;
                LinkedHashMap linkedHashMap = c0806f.f5080c;
                for (Map.Entry entry : c0806f2.f5080c.entrySet()) {
                    C0816p c0816p = (C0816p) entry.getKey();
                    Object value = entry.getValue();
                    Object obj = linkedHashMap.get(c0816p);
                    AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>", c0816p);
                    Object objInvoke = c0816p.f5133b.invoke(obj, value);
                    if (objInvoke != null) {
                        linkedHashMap.put(c0816p, objInvoke);
                    }
                }
                c0810j.m2432k(c0806f);
            }
        }
    }

    /* renamed from: l */
    public final List m2433l(boolean z6) {
        if (this.f5089e) {
            return C1454t.f6719c;
        }
        ArrayList arrayList = new ArrayList();
        m2423b(this.f5087c, arrayList);
        if (z6) {
            C0806f c0806f = this.f5088d;
            LinkedHashMap linkedHashMap = c0806f.f5080c;
            Object obj = linkedHashMap.get(C0813m.f5120q);
            if (obj == null) {
                obj = null;
            }
            C0816p c0816p = C0813m.f5104a;
            if (linkedHashMap.containsKey(c0816p) && !arrayList.isEmpty() && c0806f.f5081d) {
                Object obj2 = linkedHashMap.get(c0816p);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                String str = list != null ? (String) AbstractC1446l.m3532f0(list) : null;
                if (str != null) {
                    arrayList.add(0, m2422a(null, new C0172p0(6, str)));
                }
            }
        }
        return arrayList;
    }
}
