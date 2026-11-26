package p065i0;

import androidx.emoji2.text.C0241u;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p010b0.C0409a;
import p010b0.C0412d;
import p027d2.C0703g;
import p101m5.AbstractC1444j;
import p101m5.C1454t;
import p186y5.InterfaceC2210c;
import p186y5.InterfaceC2212e;
import p187z.C2223d;
import p187z.C2291z1;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.m */
/* loaded from: classes.dex */
public abstract class AbstractC0992m {

    /* renamed from: a */
    public static final C0241u f5564a = new C0241u(16);

    /* renamed from: b */
    public static final Object f5565b = new Object();

    /* renamed from: c */
    public static C0990k f5566c;

    /* renamed from: d */
    public static int f5567d;

    /* renamed from: e */
    public static final C0703g f5568e;

    /* renamed from: f */
    public static final C0409a f5569f;

    /* renamed from: g */
    public static Object f5570g;

    /* renamed from: h */
    public static Object f5571h;

    /* renamed from: i */
    public static final AtomicReference f5572i;

    /* renamed from: j */
    public static final AbstractC0986g f5573j;

    /* renamed from: k */
    public static final C2223d f5574k;

    /* JADX WARN: Type inference failed for: r3v2, types: [int[], java.lang.Cloneable] */
    static {
        C0990k c0990k = C0990k.f5556g;
        f5566c = c0990k;
        f5567d = 1;
        C0703g c0703g = new C0703g();
        c0703g.f4429c = new int[16];
        c0703g.f4430d = new int[16];
        ?? r32 = new int[16];
        int i7 = 0;
        while (i7 < 16) {
            int i8 = i7 + 1;
            r32[i7] = i8;
            i7 = i8;
        }
        c0703g.f4431e = r32;
        f5568e = c0703g;
        C0409a c0409a = new C0409a();
        c0409a.f2315b = new int[16];
        c0409a.f2316c = new C2291z1[16];
        f5569f = c0409a;
        C1454t c1454t = C1454t.f6719c;
        f5570g = c1454t;
        f5571h = c1454t;
        int i9 = f5567d;
        f5567d = i9 + 1;
        C0981b c0981b = new C0981b(i9, c0990k);
        f5566c = f5566c.m2763e(c0981b.f5545b);
        AtomicReference atomicReference = new AtomicReference(c0981b);
        f5572i = atomicReference;
        f5573j = (AbstractC0986g) atomicReference.get();
        f5574k = new C2223d(0);
    }

    /* renamed from: a */
    public static final void m2764a() {
        m2769f(C0991l.f5561d);
    }

    /* renamed from: b */
    public static final InterfaceC2210c m2765b(InterfaceC2210c interfaceC2210c, InterfaceC2210c interfaceC2210c2) {
        return (interfaceC2210c == null || interfaceC2210c2 == null || interfaceC2210c.equals(interfaceC2210c2)) ? interfaceC2210c == null ? interfaceC2210c2 : interfaceC2210c : new C0980a(interfaceC2210c, interfaceC2210c2, 3);
    }

    /* renamed from: c */
    public static final HashMap m2766c(C0982c c0982c, C0982c c0982c2, C0990k c0990k) {
        AbstractC0998s abstractC0998sM2779p;
        C0412d c0412dMo2748w = c0982c2.mo2748w();
        int iMo2754d = c0982c.mo2754d();
        if (c0412dMo2748w != null) {
            C0990k c0990kM2762d = c0982c2.mo2755e().m2763e(c0982c2.mo2754d()).m2762d(c0982c2.f5534j);
            Object[] objArr = c0412dMo2748w.f2322d;
            int i7 = c0412dMo2748w.f2321c;
            HashMap map = null;
            for (int i8 = 0; i8 < i7; i8++) {
                Object obj = objArr[i8];
                AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet", obj);
                AbstractC0997r abstractC0997r = (AbstractC0997r) obj;
                AbstractC0998s abstractC0998sMo2793b = abstractC0997r.mo2793b();
                AbstractC0998s abstractC0998sM2779p2 = m2779p(abstractC0998sMo2793b, iMo2754d, c0990k);
                if (abstractC0998sM2779p2 != null && (abstractC0998sM2779p = m2779p(abstractC0998sMo2793b, iMo2754d, c0990kM2762d)) != null && !abstractC0998sM2779p2.equals(abstractC0998sM2779p)) {
                    AbstractC0998s abstractC0998sM2779p3 = m2779p(abstractC0998sMo2793b, c0982c2.mo2754d(), c0982c2.mo2755e());
                    if (abstractC0998sM2779p3 == null) {
                        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
                    }
                    AbstractC0998s abstractC0998sMo2795d = abstractC0997r.mo2795d(abstractC0998sM2779p, abstractC0998sM2779p2, abstractC0998sM2779p3);
                    if (abstractC0998sMo2795d != null) {
                        if (map == null) {
                            map = new HashMap();
                        }
                        map.put(abstractC0998sM2779p2, abstractC0998sMo2795d);
                        map = map;
                    }
                }
            }
            return map;
        }
        return null;
    }

    /* renamed from: d */
    public static final void m2767d(AbstractC0986g abstractC0986g) {
        int i7;
        if (f5566c.m2761c(abstractC0986g.mo2754d())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(abstractC0986g.mo2754d());
        sb.append(", disposed=");
        sb.append(abstractC0986g.f5546c);
        sb.append(", applied=");
        C0982c c0982c = abstractC0986g instanceof C0982c ? (C0982c) abstractC0986g : null;
        sb.append(c0982c != null ? Boolean.valueOf(c0982c.f5537m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (f5565b) {
            C0703g c0703g = f5568e;
            i7 = c0703g.f4427a > 0 ? ((int[]) c0703g.f4429c)[0] : -1;
        }
        sb.append(i7);
        throw new IllegalStateException(sb.toString().toString());
    }

    /* renamed from: e */
    public static final C0990k m2768e(C0990k c0990k, int i7, int i8) {
        while (i7 < i8) {
            c0990k = c0990k.m2763e(i7);
            i7++;
        }
        return c0990k;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    /* renamed from: f */
    public static final Object m2769f(InterfaceC2210c interfaceC2210c) {
        Object obj;
        C0412d c0412d;
        Object objM2782s;
        AbstractC0986g abstractC0986g = f5573j;
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot", abstractC0986g);
        synchronized (f5565b) {
            try {
                obj = f5572i.get();
                c0412d = ((C0981b) obj).f5532h;
                if (c0412d != null) {
                    f5574k.addAndGet(1);
                }
                objM2782s = m2782s((AbstractC0986g) obj, interfaceC2210c);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c0412d != null) {
            try {
                ?? r42 = f5570g;
                int size = r42.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((InterfaceC2212e) r42.get(i7)).invoke(c0412d, obj);
                }
            } finally {
                f5574k.addAndGet(-1);
            }
        }
        synchronized (f5565b) {
            m2770g();
            if (c0412d != null) {
                Object[] objArr = c0412d.f2322d;
                int i8 = c0412d.f2321c;
                for (int i9 = 0; i9 < i8; i9++) {
                    Object obj2 = objArr[i9];
                    AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet", obj2);
                    m2778o((AbstractC0997r) obj2);
                }
            }
        }
        return objM2782s;
    }

    /* renamed from: g */
    public static final void m2770g() {
        C0409a c0409a = f5569f;
        int i7 = c0409a.f2314a;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (i8 >= i7) {
                break;
            }
            C2291z1 c2291z1 = ((C2291z1[]) c0409a.f2316c)[i8];
            Object obj = c2291z1 != null ? c2291z1.get() : null;
            if (obj != null && m2777n((AbstractC0997r) obj)) {
                if (i9 != i8) {
                    ((C2291z1[]) c0409a.f2316c)[i9] = c2291z1;
                    int[] iArr = (int[]) c0409a.f2315b;
                    iArr[i9] = iArr[i8];
                }
                i9++;
            }
            i8++;
        }
        for (int i10 = i9; i10 < i7; i10++) {
            ((C2291z1[]) c0409a.f2316c)[i10] = null;
            ((int[]) c0409a.f2315b)[i10] = 0;
        }
        if (i9 != i7) {
            c0409a.f2314a = i9;
        }
    }

    /* renamed from: h */
    public static final AbstractC0986g m2771h(AbstractC0986g abstractC0986g, InterfaceC2210c interfaceC2210c, boolean z6) {
        boolean z7 = abstractC0986g instanceof C0982c;
        if (z7 || abstractC0986g == null) {
            return new C0999t(z7 ? (C0982c) abstractC0986g : null, interfaceC2210c, null, false, z6);
        }
        return new C1000u(abstractC0986g, interfaceC2210c, z6);
    }

    /* renamed from: i */
    public static final AbstractC0998s m2772i(AbstractC0998s abstractC0998s) {
        AbstractC0998s abstractC0998sM2779p;
        AbstractC0986g abstractC0986gM2773j = m2773j();
        AbstractC0998s abstractC0998sM2779p2 = m2779p(abstractC0998s, abstractC0986gM2773j.mo2754d(), abstractC0986gM2773j.mo2755e());
        if (abstractC0998sM2779p2 != null) {
            return abstractC0998sM2779p2;
        }
        synchronized (f5565b) {
            AbstractC0986g abstractC0986gM2773j2 = m2773j();
            abstractC0998sM2779p = m2779p(abstractC0998s, abstractC0986gM2773j2.mo2754d(), abstractC0986gM2773j2.mo2755e());
        }
        if (abstractC0998sM2779p != null) {
            return abstractC0998sM2779p;
        }
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* renamed from: j */
    public static final AbstractC0986g m2773j() {
        AbstractC0986g abstractC0986g = (AbstractC0986g) f5564a.m884v();
        return abstractC0986g == null ? (AbstractC0986g) f5572i.get() : abstractC0986g;
    }

    /* renamed from: k */
    public static final InterfaceC2210c m2774k(InterfaceC2210c interfaceC2210c, InterfaceC2210c interfaceC2210c2, boolean z6) {
        if (!z6) {
            interfaceC2210c2 = null;
        }
        return (interfaceC2210c == null || interfaceC2210c2 == null || interfaceC2210c.equals(interfaceC2210c2)) ? interfaceC2210c == null ? interfaceC2210c2 : interfaceC2210c : new C0980a(interfaceC2210c, interfaceC2210c2, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0053, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0057 A[SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final p065i0.AbstractC0998s m2775l(p065i0.AbstractC0998s r12, p065i0.AbstractC0997r r13) {
        /*
            i0.s r0 = r13.mo2793b()
            int r1 = p065i0.AbstractC0992m.f5567d
            d2.g r2 = p065i0.AbstractC0992m.f5568e
            int r3 = r2.f4427a
            r4 = 0
            if (r3 <= 0) goto L13
            java.lang.Object r1 = r2.f4429c
            int[] r1 = (int[]) r1
            r1 = r1[r4]
        L13:
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r5 = r3
        L17:
            if (r0 == 0) goto L5a
            int r6 = r0.f5599a
            if (r6 != 0) goto L1e
            goto L53
        L1e:
            if (r6 == 0) goto L57
            if (r6 > r1) goto L57
            int r6 = r6 + 0
            r7 = 0
            r9 = 1
            r11 = 64
            if (r6 < 0) goto L38
            if (r6 >= r11) goto L38
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L36
        L34:
            r6 = r2
            goto L47
        L36:
            r6 = r4
            goto L47
        L38:
            if (r6 < r11) goto L36
            r11 = 128(0x80, float:1.8E-43)
            if (r6 >= r11) goto L36
            int r6 = r6 + (-64)
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L36
            goto L34
        L47:
            if (r6 != 0) goto L57
            if (r5 != 0) goto L4d
            r5 = r0
            goto L57
        L4d:
            int r1 = r0.f5599a
            int r2 = r5.f5599a
            if (r1 >= r2) goto L55
        L53:
            r3 = r0
            goto L5a
        L55:
            r3 = r5
            goto L5a
        L57:
            i0.s r0 = r0.f5600b
            goto L17
        L5a:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto L62
            r3.f5599a = r0
            return r3
        L62:
            i0.s r12 = r12.mo2799b()
            r12.f5599a = r0
            i0.s r0 = r13.mo2793b()
            r12.f5600b = r0
            r13.mo2796e(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p065i0.AbstractC0992m.m2775l(i0.s, i0.r):i0.s");
    }

    /* renamed from: m */
    public static final AbstractC0998s m2776m(AbstractC0998s abstractC0998s, AbstractC0997r abstractC0997r, AbstractC0986g abstractC0986g, AbstractC0998s abstractC0998s2) {
        AbstractC0998s abstractC0998sM2775l;
        if (abstractC0986g.mo2741g()) {
            abstractC0986g.mo2744n(abstractC0997r);
        }
        int iMo2754d = abstractC0986g.mo2754d();
        if (abstractC0998s2.f5599a == iMo2754d) {
            return abstractC0998s2;
        }
        synchronized (f5565b) {
            abstractC0998sM2775l = m2775l(abstractC0998s, abstractC0997r);
        }
        abstractC0998sM2775l.f5599a = iMo2754d;
        abstractC0986g.mo2744n(abstractC0997r);
        return abstractC0998sM2775l;
    }

    /* renamed from: n */
    public static final boolean m2777n(AbstractC0997r abstractC0997r) {
        AbstractC0998s abstractC0998s;
        int i7 = f5567d;
        C0703g c0703g = f5568e;
        if (c0703g.f4427a > 0) {
            i7 = ((int[]) c0703g.f4429c)[0];
        }
        AbstractC0998s abstractC0998s2 = null;
        AbstractC0998s abstractC0998sMo2793b = null;
        int i8 = 0;
        for (AbstractC0998s abstractC0998sMo2793b2 = abstractC0997r.mo2793b(); abstractC0998sMo2793b2 != null; abstractC0998sMo2793b2 = abstractC0998sMo2793b2.f5600b) {
            int i9 = abstractC0998sMo2793b2.f5599a;
            if (i9 != 0) {
                if (i9 >= i7) {
                    i8++;
                } else if (abstractC0998s2 == null) {
                    i8++;
                    abstractC0998s2 = abstractC0998sMo2793b2;
                } else {
                    if (i9 < abstractC0998s2.f5599a) {
                        abstractC0998s = abstractC0998s2;
                        abstractC0998s2 = abstractC0998sMo2793b2;
                    } else {
                        abstractC0998s = abstractC0998sMo2793b2;
                    }
                    if (abstractC0998sMo2793b == null) {
                        abstractC0998sMo2793b = abstractC0997r.mo2793b();
                        AbstractC0998s abstractC0998s3 = abstractC0998sMo2793b;
                        while (true) {
                            if (abstractC0998sMo2793b == null) {
                                abstractC0998sMo2793b = abstractC0998s3;
                                break;
                            }
                            int i10 = abstractC0998sMo2793b.f5599a;
                            if (i10 >= i7) {
                                break;
                            }
                            if (abstractC0998s3.f5599a < i10) {
                                abstractC0998s3 = abstractC0998sMo2793b;
                            }
                            abstractC0998sMo2793b = abstractC0998sMo2793b.f5600b;
                        }
                    }
                    abstractC0998s2.f5599a = 0;
                    abstractC0998s2.mo2798a(abstractC0998sMo2793b);
                    abstractC0998s2 = abstractC0998s;
                }
            }
        }
        return i8 > 1;
    }

    /* renamed from: o */
    public static final void m2778o(AbstractC0997r abstractC0997r) {
        if (m2777n(abstractC0997r)) {
            C0409a c0409a = f5569f;
            int i7 = c0409a.f2314a;
            int iIdentityHashCode = System.identityHashCode(abstractC0997r);
            int i8 = -1;
            if (i7 > 0) {
                int i9 = c0409a.f2314a - 1;
                int i10 = 0;
                while (true) {
                    if (i10 > i9) {
                        i8 = -(i10 + 1);
                        break;
                    }
                    int i11 = (i10 + i9) >>> 1;
                    int i12 = ((int[]) c0409a.f2315b)[i11];
                    if (i12 < iIdentityHashCode) {
                        i10 = i11 + 1;
                    } else if (i12 > iIdentityHashCode) {
                        i9 = i11 - 1;
                    } else {
                        C2291z1 c2291z1 = ((C2291z1[]) c0409a.f2316c)[i11];
                        if (abstractC0997r == (c2291z1 != null ? c2291z1.get() : null)) {
                            i8 = i11;
                        } else {
                            for (int i13 = i11 - 1; -1 < i13 && ((int[]) c0409a.f2315b)[i13] == iIdentityHashCode; i13--) {
                                C2291z1 c2291z12 = ((C2291z1[]) c0409a.f2316c)[i13];
                                if ((c2291z12 != null ? c2291z12.get() : null) == abstractC0997r) {
                                    i8 = i13;
                                    break;
                                }
                            }
                            i11++;
                            int i14 = c0409a.f2314a;
                            while (true) {
                                if (i11 >= i14) {
                                    i8 = -(c0409a.f2314a + 1);
                                    break;
                                } else {
                                    if (((int[]) c0409a.f2315b)[i11] != iIdentityHashCode) {
                                        i8 = -(i11 + 1);
                                        break;
                                    }
                                    C2291z1 c2291z13 = ((C2291z1[]) c0409a.f2316c)[i11];
                                    if ((c2291z13 != null ? c2291z13.get() : null) == abstractC0997r) {
                                        break;
                                    } else {
                                        i11++;
                                    }
                                }
                            }
                            i8 = i11;
                        }
                    }
                }
                if (i8 >= 0) {
                    return;
                }
            }
            int i15 = -(i8 + 1);
            C2291z1[] c2291z1Arr = (C2291z1[]) c0409a.f2316c;
            int length = c2291z1Arr.length;
            if (i7 == length) {
                int i16 = length * 2;
                C2291z1[] c2291z1Arr2 = new C2291z1[i16];
                int[] iArr = new int[i16];
                int i17 = i15 + 1;
                AbstractC1444j.m3473Y(c2291z1Arr, c2291z1Arr2, i17, i15, i7);
                AbstractC1444j.m3475a0((C2291z1[]) c0409a.f2316c, c2291z1Arr2, 0, i15, 6);
                AbstractC1444j.m3472X(i17, i15, i7, (int[]) c0409a.f2315b, iArr);
                AbstractC1444j.m3474Z(i15, 6, (int[]) c0409a.f2315b, iArr);
                c0409a.f2316c = c2291z1Arr2;
                c0409a.f2315b = iArr;
            } else {
                int i18 = i15 + 1;
                AbstractC1444j.m3473Y(c2291z1Arr, c2291z1Arr, i18, i15, i7);
                int[] iArr2 = (int[]) c0409a.f2315b;
                AbstractC1444j.m3472X(i18, i15, i7, iArr2, iArr2);
            }
            ((C2291z1[]) c0409a.f2316c)[i15] = new C2291z1(abstractC0997r);
            ((int[]) c0409a.f2315b)[i15] = iIdentityHashCode;
            c0409a.f2314a++;
        }
    }

    /* renamed from: p */
    public static final AbstractC0998s m2779p(AbstractC0998s abstractC0998s, int i7, C0990k c0990k) {
        AbstractC0998s abstractC0998s2 = null;
        while (abstractC0998s != null) {
            int i8 = abstractC0998s.f5599a;
            if (i8 != 0 && i8 <= i7 && !c0990k.m2761c(i8) && (abstractC0998s2 == null || abstractC0998s2.f5599a < abstractC0998s.f5599a)) {
                abstractC0998s2 = abstractC0998s;
            }
            abstractC0998s = abstractC0998s.f5600b;
        }
        if (abstractC0998s2 != null) {
            return abstractC0998s2;
        }
        return null;
    }

    /* renamed from: q */
    public static final AbstractC0998s m2780q(AbstractC0998s abstractC0998s, AbstractC0997r abstractC0997r) {
        AbstractC0998s abstractC0998sM2779p;
        AbstractC0986g abstractC0986gM2773j = m2773j();
        InterfaceC2210c interfaceC2210cMo2740f = abstractC0986gM2773j.mo2740f();
        if (interfaceC2210cMo2740f != null) {
            interfaceC2210cMo2740f.invoke(abstractC0997r);
        }
        AbstractC0998s abstractC0998sM2779p2 = m2779p(abstractC0998s, abstractC0986gM2773j.mo2754d(), abstractC0986gM2773j.mo2755e());
        if (abstractC0998sM2779p2 != null) {
            return abstractC0998sM2779p2;
        }
        synchronized (f5565b) {
            AbstractC0986g abstractC0986gM2773j2 = m2773j();
            AbstractC0998s abstractC0998sMo2793b = abstractC0997r.mo2793b();
            AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9", abstractC0998sMo2793b);
            abstractC0998sM2779p = m2779p(abstractC0998sMo2793b, abstractC0986gM2773j2.mo2754d(), abstractC0986gM2773j2.mo2755e());
            if (abstractC0998sM2779p == null) {
                throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
            }
        }
        return abstractC0998sM2779p;
    }

    /* renamed from: r */
    public static final void m2781r(int i7) {
        int i8;
        C0703g c0703g = f5568e;
        int i9 = ((int[]) c0703g.f4431e)[i7];
        c0703g.m2250d(i9, c0703g.f4427a - 1);
        c0703g.f4427a--;
        int[] iArr = (int[]) c0703g.f4429c;
        int i10 = iArr[i9];
        int i11 = i9;
        while (i11 > 0) {
            int i12 = ((i11 + 1) >> 1) - 1;
            if (iArr[i12] <= i10) {
                break;
            }
            c0703g.m2250d(i12, i11);
            i11 = i12;
        }
        int[] iArr2 = (int[]) c0703g.f4429c;
        int i13 = c0703g.f4427a >> 1;
        while (i9 < i13) {
            int i14 = (i9 + 1) << 1;
            int i15 = i14 - 1;
            if (i14 < c0703g.f4427a && (i8 = iArr2[i14]) < iArr2[i15]) {
                if (i8 >= iArr2[i9]) {
                    break;
                }
                c0703g.m2250d(i14, i9);
                i9 = i14;
            } else {
                if (iArr2[i15] >= iArr2[i9]) {
                    break;
                }
                c0703g.m2250d(i15, i9);
                i9 = i15;
            }
        }
        ((int[]) c0703g.f4431e)[i7] = c0703g.f4428b;
        c0703g.f4428b = i7;
    }

    /* renamed from: s */
    public static final Object m2782s(AbstractC0986g abstractC0986g, InterfaceC2210c interfaceC2210c) {
        Object objInvoke = interfaceC2210c.invoke(f5566c.m2760b(abstractC0986g.mo2754d()));
        synchronized (f5565b) {
            int i7 = f5567d;
            f5567d = i7 + 1;
            C0990k c0990kM2760b = f5566c.m2760b(abstractC0986g.mo2754d());
            f5566c = c0990kM2760b;
            f5572i.set(new C0981b(i7, c0990kM2760b));
            abstractC0986g.mo2733c();
            f5566c = f5566c.m2763e(i7);
        }
        return objInvoke;
    }
}
