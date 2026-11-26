package p182y1;

import androidx.activity.AbstractC0068h;
import java.util.ArrayList;
import java.util.HashSet;
import p027d2.C0700d;
import p176x1.C2125e;
import p176x1.C2126f;
import p176x1.C2129i;
import p176x1.C2130j;
import p176x1.EnumC2124d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y1.e */
/* loaded from: classes.dex */
public final class C2183e {

    /* renamed from: a */
    public C2126f f8997a;

    /* renamed from: b */
    public boolean f8998b;

    /* renamed from: c */
    public boolean f8999c;

    /* renamed from: d */
    public C2126f f9000d;

    /* renamed from: e */
    public ArrayList f9001e;

    /* renamed from: f */
    public C0700d f9002f;

    /* renamed from: g */
    public C2180b f9003g;

    /* renamed from: h */
    public ArrayList f9004h;

    /* renamed from: a */
    public final void m4840a(C2184f c2184f, int i7, ArrayList arrayList, C2190l c2190l) {
        AbstractC2193o abstractC2193o = c2184f.f9008d;
        C2190l c2190l2 = abstractC2193o.f9032c;
        C2184f c2184f2 = abstractC2193o.f9038i;
        C2184f c2184f3 = abstractC2193o.f9037h;
        if (c2190l2 == null) {
            C2126f c2126f = this.f8997a;
            if (abstractC2193o == c2126f.f8569d || abstractC2193o == c2126f.f8571e) {
                return;
            }
            if (c2190l == null) {
                c2190l = new C2190l();
                c2190l.f9020a = null;
                c2190l.f9021b = new ArrayList();
                c2190l.f9020a = abstractC2193o;
                arrayList.add(c2190l);
            }
            abstractC2193o.f9032c = c2190l;
            c2190l.f9021b.add(abstractC2193o);
            ArrayList arrayList2 = c2184f3.f9015k;
            int size = arrayList2.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size) {
                Object obj = arrayList2.get(i9);
                i9++;
                InterfaceC2182d interfaceC2182d = (InterfaceC2182d) obj;
                if (interfaceC2182d instanceof C2184f) {
                    m4840a((C2184f) interfaceC2182d, i7, arrayList, c2190l);
                }
            }
            ArrayList arrayList3 = c2184f2.f9015k;
            int size2 = arrayList3.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList3.get(i10);
                i10++;
                InterfaceC2182d interfaceC2182d2 = (InterfaceC2182d) obj2;
                if (interfaceC2182d2 instanceof C2184f) {
                    m4840a((C2184f) interfaceC2182d2, i7, arrayList, c2190l);
                }
            }
            if (i7 == 1 && (abstractC2193o instanceof C2191m)) {
                ArrayList arrayList4 = ((C2191m) abstractC2193o).f9022k.f9015k;
                int size3 = arrayList4.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj3 = arrayList4.get(i11);
                    i11++;
                    InterfaceC2182d interfaceC2182d3 = (InterfaceC2182d) obj3;
                    if (interfaceC2182d3 instanceof C2184f) {
                        m4840a((C2184f) interfaceC2182d3, i7, arrayList, c2190l);
                    }
                }
            }
            ArrayList arrayList5 = c2184f3.f9016l;
            int size4 = arrayList5.size();
            int i12 = 0;
            while (i12 < size4) {
                Object obj4 = arrayList5.get(i12);
                i12++;
                m4840a((C2184f) obj4, i7, arrayList, c2190l);
            }
            ArrayList arrayList6 = c2184f2.f9016l;
            int size5 = arrayList6.size();
            int i13 = 0;
            while (i13 < size5) {
                Object obj5 = arrayList6.get(i13);
                i13++;
                m4840a((C2184f) obj5, i7, arrayList, c2190l);
            }
            if (i7 == 1 && (abstractC2193o instanceof C2191m)) {
                ArrayList arrayList7 = ((C2191m) abstractC2193o).f9022k.f9016l;
                int size6 = arrayList7.size();
                while (i8 < size6) {
                    Object obj6 = arrayList7.get(i8);
                    i8++;
                    m4840a((C2184f) obj6, i7, arrayList, c2190l);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c0 A[ADDED_TO_REGION] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4841b(p176x1.C2126f r27) {
        /*
            Method dump skipped, instructions count: 823
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p182y1.C2183e.m4841b(x1.f):void");
    }

    /* renamed from: c */
    public final void m4842c() {
        C2126f c2126f = this.f8997a;
        ArrayList arrayList = this.f9004h;
        ArrayList arrayList2 = this.f9001e;
        arrayList2.clear();
        C2126f c2126f2 = this.f9000d;
        c2126f2.f8569d.mo4835f();
        c2126f2.f8571e.mo4835f();
        arrayList2.add(c2126f2.f8569d);
        arrayList2.add(c2126f2.f8571e);
        ArrayList arrayList3 = c2126f2.f8625u0;
        int size = arrayList3.size();
        HashSet hashSet = null;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList3.get(i7);
            i7++;
            C2125e c2125e = (C2125e) obj;
            if (c2125e instanceof C2129i) {
                C2187i c2187i = new C2187i(c2125e);
                c2125e.f8569d.mo4835f();
                c2125e.f8571e.mo4835f();
                c2187i.f9035f = ((C2129i) c2125e).f8678y0;
                arrayList2.add(c2187i);
            } else {
                if (c2125e.m4725y()) {
                    if (c2125e.f8565b == null) {
                        c2125e.f8565b = new C2181c(c2125e, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c2125e.f8565b);
                } else {
                    arrayList2.add(c2125e.f8569d);
                }
                if (c2125e.m4726z()) {
                    if (c2125e.f8567c == null) {
                        c2125e.f8567c = new C2181c(c2125e, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c2125e.f8567c);
                } else {
                    arrayList2.add(c2125e.f8571e);
                }
                if (c2125e instanceof C2130j) {
                    arrayList2.add(new C2188j(c2125e));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        int size2 = arrayList2.size();
        int i8 = 0;
        while (i8 < size2) {
            Object obj2 = arrayList2.get(i8);
            i8++;
            ((AbstractC2193o) obj2).mo4835f();
        }
        int size3 = arrayList2.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj3 = arrayList2.get(i9);
            i9++;
            AbstractC2193o abstractC2193o = (AbstractC2193o) obj3;
            if (abstractC2193o.f9031b != c2126f2) {
                abstractC2193o.mo4833d();
            }
        }
        arrayList.clear();
        m4844e(c2126f.f8569d, 0, arrayList);
        m4844e(c2126f.f8571e, 1, arrayList);
        this.f8998b = false;
    }

    /* renamed from: d */
    public final int m4843d(C2126f c2126f, int i7) {
        ArrayList arrayList;
        int i8;
        long jMax;
        float f7;
        C2126f c2126f2 = c2126f;
        ArrayList arrayList2 = this.f9004h;
        int size = arrayList2.size();
        long j7 = 0;
        int i9 = 0;
        long jMax2 = 0;
        while (i9 < size) {
            AbstractC2193o abstractC2193o = ((C2190l) arrayList2.get(i9)).f9020a;
            if (!(abstractC2193o instanceof C2181c) ? !(i7 != 0 ? (abstractC2193o instanceof C2191m) : (abstractC2193o instanceof C2189k)) : ((C2181c) abstractC2193o).f9035f != i7) {
                C2184f c2184f = (i7 == 0 ? c2126f2.f8569d : c2126f2.f8571e).f9037h;
                C2184f c2184f2 = (i7 == 0 ? c2126f2.f8569d : c2126f2.f8571e).f9038i;
                C2184f c2184f3 = abstractC2193o.f9037h;
                C2184f c2184f4 = abstractC2193o.f9038i;
                boolean zContains = c2184f3.f9016l.contains(c2184f);
                boolean zContains2 = c2184f4.f9016l.contains(c2184f2);
                long jMo4836j = abstractC2193o.mo4836j();
                if (zContains && zContains2) {
                    long jM4864b = C2190l.m4864b(c2184f3, j7);
                    long jM4863a = C2190l.m4863a(c2184f4, j7);
                    long j8 = jM4864b - jMo4836j;
                    int i10 = c2184f4.f9010f;
                    arrayList = arrayList2;
                    i8 = size;
                    if (j8 >= (-i10)) {
                        j8 += i10;
                    }
                    long j9 = c2184f3.f9010f;
                    long j10 = ((-jM4863a) - jMo4836j) - j9;
                    if (j10 >= j9) {
                        j10 -= j9;
                    }
                    C2125e c2125e = abstractC2193o.f9031b;
                    if (i7 == 0) {
                        f7 = c2125e.f8574f0;
                    } else if (i7 == 1) {
                        f7 = c2125e.f8576g0;
                    } else {
                        c2125e.getClass();
                        f7 = -1.0f;
                    }
                    float f8 = f7 > 0.0f ? (long) ((j8 / (1.0f - f7)) + (j10 / f7)) : 0L;
                    jMax = (c2184f3.f9010f + ((((long) ((f8 * f7) + 0.5f)) + jMo4836j) + ((long) AbstractC0068h.m144d(1.0f, f7, f8, 0.5f)))) - c2184f4.f9010f;
                } else {
                    arrayList = arrayList2;
                    i8 = size;
                    jMax = zContains ? Math.max(C2190l.m4864b(c2184f3, c2184f3.f9010f), c2184f3.f9010f + jMo4836j) : zContains2 ? Math.max(-C2190l.m4863a(c2184f4, c2184f4.f9010f), (-c2184f4.f9010f) + jMo4836j) : (abstractC2193o.mo4836j() + c2184f3.f9010f) - c2184f4.f9010f;
                }
            } else {
                arrayList = arrayList2;
                i8 = size;
                jMax = j7;
            }
            jMax2 = Math.max(jMax2, jMax);
            i9++;
            c2126f2 = c2126f;
            arrayList2 = arrayList;
            size = i8;
            j7 = 0;
        }
        return (int) jMax2;
    }

    /* renamed from: e */
    public final void m4844e(AbstractC2193o abstractC2193o, int i7, ArrayList arrayList) {
        C2184f c2184f = abstractC2193o.f9037h;
        C2184f c2184f2 = abstractC2193o.f9038i;
        ArrayList arrayList2 = c2184f.f9015k;
        int size = arrayList2.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList2.get(i9);
            i9++;
            InterfaceC2182d interfaceC2182d = (InterfaceC2182d) obj;
            if (interfaceC2182d instanceof C2184f) {
                m4840a((C2184f) interfaceC2182d, i7, arrayList, null);
            } else if (interfaceC2182d instanceof AbstractC2193o) {
                m4840a(((AbstractC2193o) interfaceC2182d).f9037h, i7, arrayList, null);
            }
        }
        ArrayList arrayList3 = c2184f2.f9015k;
        int size2 = arrayList3.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList3.get(i10);
            i10++;
            InterfaceC2182d interfaceC2182d2 = (InterfaceC2182d) obj2;
            if (interfaceC2182d2 instanceof C2184f) {
                m4840a((C2184f) interfaceC2182d2, i7, arrayList, null);
            } else if (interfaceC2182d2 instanceof AbstractC2193o) {
                m4840a(((AbstractC2193o) interfaceC2182d2).f9038i, i7, arrayList, null);
            }
        }
        if (i7 == 1) {
            ArrayList arrayList4 = ((C2191m) abstractC2193o).f9022k.f9015k;
            int size3 = arrayList4.size();
            while (i8 < size3) {
                Object obj3 = arrayList4.get(i8);
                i8++;
                InterfaceC2182d interfaceC2182d3 = (InterfaceC2182d) obj3;
                if (interfaceC2182d3 instanceof C2184f) {
                    m4840a((C2184f) interfaceC2182d3, i7, arrayList, null);
                }
            }
        }
    }

    /* renamed from: f */
    public final void m4845f(C2125e c2125e, EnumC2124d enumC2124d, int i7, EnumC2124d enumC2124d2, int i8) {
        C2180b c2180b = this.f9003g;
        c2180b.f8985a = enumC2124d;
        c2180b.f8986b = enumC2124d2;
        c2180b.f8987c = i7;
        c2180b.f8988d = i8;
        this.f9002f.m2245b(c2125e, c2180b);
        c2125e.m4703P(c2180b.f8989e);
        c2125e.m4700M(c2180b.f8990f);
        c2125e.f8541E = c2180b.f8992h;
        c2125e.m4697J(c2180b.f8991g);
    }

    /* renamed from: g */
    public final void m4846g() {
        C2179a c2179a;
        C2183e c2183e = this;
        ArrayList arrayList = c2183e.f8997a.f8625u0;
        int size = arrayList.size();
        char c7 = 0;
        int i7 = 0;
        while (i7 < size) {
            int i8 = i7 + 1;
            C2125e c2125e = (C2125e) arrayList.get(i7);
            if (!c2125e.f8563a) {
                EnumC2124d[] enumC2124dArr = c2125e.f8557U;
                EnumC2124d enumC2124d = enumC2124dArr[c7];
                EnumC2124d enumC2124d2 = enumC2124dArr[1];
                int i9 = c2125e.f8597r;
                int i10 = c2125e.f8599s;
                EnumC2124d enumC2124d3 = EnumC2124d.f8534e;
                EnumC2124d enumC2124d4 = EnumC2124d.f8533d;
                char c8 = (enumC2124d == enumC2124d4 || (enumC2124d == enumC2124d3 && i9 == 1)) ? (char) 1 : c7;
                char c9 = (enumC2124d2 == enumC2124d4 || (enumC2124d2 == enumC2124d3 && i10 == 1)) ? (char) 1 : c7;
                C2185g c2185g = c2125e.f8569d.f9034e;
                boolean z6 = c2185g.f9014j;
                C2185g c2185g2 = c2125e.f8571e.f9034e;
                boolean z7 = c2185g2.f9014j;
                char c10 = c8;
                EnumC2124d enumC2124d5 = EnumC2124d.f8532c;
                if (z6 && z7) {
                    c2183e.m4845f(c2125e, enumC2124d5, c2185g.f9011g, enumC2124d5, c2185g2.f9011g);
                    c2125e.f8563a = true;
                } else if (z6 && c9 != 0) {
                    m4845f(c2125e, enumC2124d5, c2185g.f9011g, enumC2124d4, c2185g2.f9011g);
                    if (enumC2124d2 == enumC2124d3) {
                        c2125e.f8571e.f9034e.f9017m = c2125e.m4714l();
                    } else {
                        c2125e.f8571e.f9034e.mo4849d(c2125e.m4714l());
                        c2125e.f8563a = true;
                    }
                } else if (z7 && c10 != 0) {
                    m4845f(c2125e, enumC2124d4, c2185g.f9011g, enumC2124d5, c2185g2.f9011g);
                    if (enumC2124d == enumC2124d3) {
                        c2125e.f8569d.f9034e.f9017m = c2125e.m4718r();
                    } else {
                        c2125e.f8569d.f9034e.mo4849d(c2125e.m4718r());
                        c2125e.f8563a = true;
                    }
                }
                if (c2125e.f8563a && (c2179a = c2125e.f8571e.f9023l) != null) {
                    c2179a.mo4849d(c2125e.f8568c0);
                }
                c7 = 0;
                c2183e = this;
            }
            i7 = i8;
        }
    }
}
