package p102m6;

import androidx.emoji2.text.C0239s;
import java.util.Arrays;
import p071i6.C1029d0;
import p071i6.C1034f;
import p093l5.C1386i;
import p094l6.AbstractC1412t;
import p094l6.C1410r;
import p094l6.C1411s;
import p094l6.C1413u;
import p094l6.InterfaceC1391b0;
import p094l6.InterfaceC1396e;
import p094l6.InterfaceC1398f;
import p121p1.AbstractC1593j;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;
import p132q5.EnumC1729a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m6.w */
/* loaded from: classes.dex */
public final class C1480w extends AbstractC1459b implements InterfaceC1391b0, InterfaceC1396e, InterfaceC1398f, InterfaceC1471n {

    /* renamed from: g */
    public Object[] f6768g;

    /* renamed from: h */
    public long f6769h;

    /* renamed from: i */
    public long f6770i;

    /* renamed from: j */
    public int f6771j;

    /* renamed from: k */
    public int f6772k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x007a, B:34:0x0082, B:38:0x0095, B:41:0x009c, B:42:0x00a2, B:43:0x00a3, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v1, types: [m6.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [m6.w] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [l6.f] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [m6.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [l6.u] */
    /* JADX WARN: Type inference failed for: r9v8, types: [l6.u] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00b1 -> B:16:0x0034). Please report as a decompilation issue!!! */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m3564k(p102m6.C1480w r8, p094l6.InterfaceC1398f r9, p124p5.InterfaceC1634d r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof p094l6.C1411s
            if (r0 == 0) goto L13
            r0 = r10
            l6.s r0 = (p094l6.C1411s) r0
            int r1 = r0.f6678l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6678l = r1
            goto L18
        L13:
            l6.s r0 = new l6.s
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f6676j
            q5.a r1 = p132q5.EnumC1729a.f7419c
            int r2 = r0.f6678l
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            i6.q0 r8 = r0.f6675i
            l6.u r9 = r0.f6674h
            l6.f r2 = r0.f6673g
            m6.w r5 = r0.f6672f
            p048g.AbstractC0836a.m2485d0(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L77
        L38:
            r8 = move-exception
            goto Lb7
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            i6.q0 r8 = r0.f6675i
            l6.u r9 = r0.f6674h
            l6.f r2 = r0.f6673g
            m6.w r5 = r0.f6672f
            p048g.AbstractC0836a.m2485d0(r10)     // Catch: java.lang.Throwable -> L38
            goto L7a
        L4f:
            l6.u r9 = r0.f6674h
            l6.f r8 = r0.f6673g
            m6.w r2 = r0.f6672f
            p048g.AbstractC0836a.m2485d0(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb7
        L5e:
            p048g.AbstractC0836a.m2485d0(r10)
            m6.d r10 = r8.m3554a()
            l6.u r10 = (p094l6.C1413u) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            p5.i r2 = r0.f7694d     // Catch: java.lang.Throwable -> Lb4
            p193z5.AbstractC2326h.m5096b(r2)     // Catch: java.lang.Throwable -> Lb4
            i6.r r5 = p071i6.C1066r.f5748d     // Catch: java.lang.Throwable -> Lb4
            p5.g r2 = r2.mo358l(r5)     // Catch: java.lang.Throwable -> Lb4
            i6.q0 r2 = (p071i6.InterfaceC1065q0) r2     // Catch: java.lang.Throwable -> Lb4
        L77:
            r5 = r8
            r8 = r2
            r2 = r10
        L7a:
            java.lang.Object r10 = r5.m3576u(r9)     // Catch: java.lang.Throwable -> L38
            androidx.emoji2.text.s r6 = p094l6.AbstractC1412t.f6679a     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L93
            r0.f6672f = r5     // Catch: java.lang.Throwable -> L38
            r0.f6673g = r2     // Catch: java.lang.Throwable -> L38
            r0.f6674h = r9     // Catch: java.lang.Throwable -> L38
            r0.f6675i = r8     // Catch: java.lang.Throwable -> L38
            r0.f6678l = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.m3565h(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L7a
            goto Lb3
        L93:
            if (r8 == 0) goto La3
            boolean r6 = r8.mo2902b()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L9c
            goto La3
        L9c:
            i6.y0 r8 = (p071i6.C1081y0) r8     // Catch: java.lang.Throwable -> L38
            java.util.concurrent.CancellationException r8 = r8.m2953x()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        La3:
            r0.f6672f = r5     // Catch: java.lang.Throwable -> L38
            r0.f6673g = r2     // Catch: java.lang.Throwable -> L38
            r0.f6674h = r9     // Catch: java.lang.Throwable -> L38
            r0.f6675i = r8     // Catch: java.lang.Throwable -> L38
            r0.f6678l = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.mo662b(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
        Lb3:
            return
        Lb4:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb7:
            r5.m3555e(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p102m6.C1480w.m3564k(m6.w, l6.f, p5.d):void");
    }

    @Override // p094l6.InterfaceC1398f
    /* renamed from: b */
    public final Object mo662b(Object obj, InterfaceC1634d interfaceC1634d) throws Throwable {
        Throwable th;
        C1410r c1410r;
        if (m3573r(obj)) {
            return C1386i.f6605a;
        }
        C1034f c1034f = new C1034f(1, AbstractC1593j.m3757O(interfaceC1634d));
        c1034f.m2873r();
        InterfaceC1634d[] interfaceC1634dArrM3569n = AbstractC1460c.f6727a;
        synchronized (this) {
            try {
                if (m3574s(obj)) {
                    try {
                        c1034f.mo2562g(C1386i.f6605a);
                        interfaceC1634dArrM3569n = m3569n(interfaceC1634dArrM3569n);
                        c1410r = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        C1410r c1410r2 = new C1410r(this, m3570o() + this.f6771j + this.f6772k, obj, c1034f);
                        m3568m(c1410r2);
                        this.f6772k++;
                        c1410r = c1410r2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (c1410r != null) {
                    c1034f.m2875t(new C1029d0(0, c1410r));
                }
                for (InterfaceC1634d interfaceC1634d2 : interfaceC1634dArrM3569n) {
                    if (interfaceC1634d2 != null) {
                        interfaceC1634d2.mo2562g(C1386i.f6605a);
                    }
                }
                Object objM2872q = c1034f.m2872q();
                EnumC1729a enumC1729a = EnumC1729a.f7419c;
                if (objM2872q != enumC1729a) {
                    objM2872q = C1386i.f6605a;
                }
                return objM2872q == enumC1729a ? objM2872q : C1386i.f6605a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // p102m6.AbstractC1459b
    /* renamed from: c */
    public final AbstractC1461d mo3393c() {
        C1413u c1413u = new C1413u();
        c1413u.f6682a = -1L;
        return c1413u;
    }

    @Override // p102m6.AbstractC1459b
    /* renamed from: d */
    public final AbstractC1461d[] mo3394d() {
        return new C1413u[2];
    }

    @Override // p102m6.InterfaceC1471n
    /* renamed from: g */
    public final InterfaceC1396e mo3395g(InterfaceC1639i interfaceC1639i, int i7, int i8) {
        return ((i7 == 0 || i7 == -3) && i8 == 1) ? this : new C1464g(this, interfaceC1639i, i7, i8);
    }

    @Override // p094l6.InterfaceC1391b0
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f6768g;
            AbstractC2326h.m5096b(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f6769h + ((int) ((m3570o() + this.f6771j) - this.f6769h))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    /* renamed from: h */
    public final Object m3565h(C1413u c1413u, C1411s c1411s) {
        C1034f c1034f = new C1034f(1, AbstractC1593j.m3757O(c1411s));
        c1034f.m2873r();
        synchronized (this) {
            try {
                if (m3575t(c1413u) < 0) {
                    c1413u.f6683b = c1034f;
                } else {
                    c1034f.mo2562g(C1386i.f6605a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objM2872q = c1034f.m2872q();
        return objM2872q == EnumC1729a.f7419c ? objM2872q : C1386i.f6605a;
    }

    @Override // p094l6.InterfaceC1396e
    /* renamed from: i */
    public final Object mo81i(InterfaceC1398f interfaceC1398f, InterfaceC1634d interfaceC1634d) throws Throwable {
        m3564k(this, interfaceC1398f, interfaceC1634d);
        return EnumC1729a.f7419c;
    }

    /* renamed from: j */
    public final void m3566j() {
        Object[] objArr = this.f6768g;
        AbstractC2326h.m5096b(objArr);
        while (this.f6772k > 0) {
            long jM3570o = m3570o();
            int i7 = this.f6771j;
            int i8 = this.f6772k;
            if (objArr[((int) ((jM3570o + (i7 + i8)) - 1)) & (objArr.length - 1)] != AbstractC1412t.f6679a) {
                return;
            }
            this.f6772k = i8 - 1;
            AbstractC1412t.m3399a(objArr, m3570o() + this.f6771j + this.f6772k, null);
        }
    }

    /* renamed from: l */
    public final void m3567l() {
        AbstractC1461d[] abstractC1461dArr;
        Object[] objArr = this.f6768g;
        AbstractC2326h.m5096b(objArr);
        AbstractC1412t.m3399a(objArr, m3570o(), null);
        this.f6771j--;
        long jM3570o = m3570o() + 1;
        if (this.f6769h < jM3570o) {
            this.f6769h = jM3570o;
        }
        if (this.f6770i < jM3570o) {
            if (this.f6724d != 0 && (abstractC1461dArr = this.f6723c) != null) {
                for (AbstractC1461d abstractC1461d : abstractC1461dArr) {
                    if (abstractC1461d != null) {
                        C1413u c1413u = (C1413u) abstractC1461d;
                        long j7 = c1413u.f6682a;
                        if (j7 >= 0 && j7 < jM3570o) {
                            c1413u.f6682a = jM3570o;
                        }
                    }
                }
            }
            this.f6770i = jM3570o;
        }
    }

    /* renamed from: m */
    public final void m3568m(Object obj) {
        int i7 = this.f6771j + this.f6772k;
        Object[] objArrM3571p = this.f6768g;
        if (objArrM3571p == null) {
            objArrM3571p = m3571p(null, 0, 2);
        } else if (i7 >= objArrM3571p.length) {
            objArrM3571p = m3571p(objArrM3571p, i7, objArrM3571p.length * 2);
        }
        AbstractC1412t.m3399a(objArrM3571p, m3570o() + i7, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: n */
    public final InterfaceC1634d[] m3569n(InterfaceC1634d[] interfaceC1634dArr) {
        AbstractC1461d[] abstractC1461dArr;
        C1413u c1413u;
        C1034f c1034f;
        int length = interfaceC1634dArr.length;
        if (this.f6724d != 0 && (abstractC1461dArr = this.f6723c) != null) {
            int length2 = abstractC1461dArr.length;
            int i7 = 0;
            interfaceC1634dArr = interfaceC1634dArr;
            while (i7 < length2) {
                AbstractC1461d abstractC1461d = abstractC1461dArr[i7];
                if (abstractC1461d != null && (c1034f = (c1413u = (C1413u) abstractC1461d).f6683b) != null && m3575t(c1413u) >= 0) {
                    int length3 = interfaceC1634dArr.length;
                    interfaceC1634dArr = interfaceC1634dArr;
                    if (length >= length3) {
                        ?? CopyOf = Arrays.copyOf(interfaceC1634dArr, Math.max(2, interfaceC1634dArr.length * 2));
                        AbstractC2326h.m5098d("copyOf(this, newSize)", CopyOf);
                        interfaceC1634dArr = CopyOf;
                    }
                    interfaceC1634dArr[length] = c1034f;
                    c1413u.f6683b = null;
                    length++;
                }
                i7++;
                interfaceC1634dArr = interfaceC1634dArr;
            }
        }
        return interfaceC1634dArr;
    }

    /* renamed from: o */
    public final long m3570o() {
        return Math.min(this.f6770i, this.f6769h);
    }

    /* renamed from: p */
    public final Object[] m3571p(Object[] objArr, int i7, int i8) {
        if (i8 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i8];
        this.f6768g = objArr2;
        if (objArr != null) {
            long jM3570o = m3570o();
            for (int i9 = 0; i9 < i7; i9++) {
                long j7 = i9 + jM3570o;
                AbstractC1412t.m3399a(objArr2, j7, objArr[((int) j7) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* renamed from: q */
    public final void m3572q(int i7) {
        synchronized (this) {
            Object[] objArr = this.f6768g;
            AbstractC2326h.m5096b(objArr);
            m3573r(Integer.valueOf(((Number) objArr[((int) ((this.f6769h + ((int) ((m3570o() + this.f6771j) - this.f6769h))) - 1)) & (objArr.length - 1)]).intValue() + i7));
        }
    }

    /* renamed from: r */
    public final boolean m3573r(Object obj) {
        int i7;
        boolean z6;
        InterfaceC1634d[] interfaceC1634dArrM3569n = AbstractC1460c.f6727a;
        synchronized (this) {
            if (m3574s(obj)) {
                interfaceC1634dArrM3569n = m3569n(interfaceC1634dArrM3569n);
                z6 = true;
            } else {
                z6 = false;
            }
        }
        for (InterfaceC1634d interfaceC1634d : interfaceC1634dArrM3569n) {
            if (interfaceC1634d != null) {
                interfaceC1634d.mo2562g(C1386i.f6605a);
            }
        }
        return z6;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m3574s(java.lang.Object r13) {
        /*
            r12 = this;
            int r1 = r12.f6724d
            r9 = 1
            if (r1 != 0) goto L1d
            r12.m3568m(r13)
            int r1 = r12.f6771j
            int r1 = r1 + r9
            r12.f6771j = r1
            if (r1 <= r9) goto L12
            r12.m3567l()
        L12:
            long r1 = r12.m3570o()
            int r3 = r12.f6771j
            long r3 = (long) r3
            long r1 = r1 + r3
            r12.f6770i = r1
            return r9
        L1d:
            int r1 = r12.f6771j
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 < r2) goto L38
            long r3 = r12.f6770i
            long r5 = r12.f6769h
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 > 0) goto L38
            r1 = 2
            int r3 = p187z.AbstractC2233g0.m4899f(r1)
            if (r3 == 0) goto L36
            if (r3 == r1) goto L70
            goto L38
        L36:
            r1 = 0
            return r1
        L38:
            r12.m3568m(r13)
            int r1 = r12.f6771j
            int r1 = r1 + r9
            r12.f6771j = r1
            if (r1 <= r2) goto L45
            r12.m3567l()
        L45:
            long r1 = r12.m3570o()
            int r3 = r12.f6771j
            long r3 = (long) r3
            long r1 = r1 + r3
            long r3 = r12.f6769h
            long r1 = r1 - r3
            int r1 = (int) r1
            if (r1 <= r9) goto L70
            r1 = 1
            long r1 = r1 + r3
            long r3 = r12.f6770i
            long r5 = r12.m3570o()
            int r7 = r12.f6771j
            long r7 = (long) r7
            long r5 = r5 + r7
            long r7 = r12.m3570o()
            int r10 = r12.f6771j
            long r10 = (long) r10
            long r7 = r7 + r10
            int r10 = r12.f6772k
            long r10 = (long) r10
            long r7 = r7 + r10
            r0 = r12
            r0.m3577v(r1, r3, r5, r7)
        L70:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p102m6.C1480w.m3574s(java.lang.Object):boolean");
    }

    /* renamed from: t */
    public final long m3575t(C1413u c1413u) {
        long j7 = c1413u.f6682a;
        if (j7 < m3570o() + this.f6771j) {
            return j7;
        }
        return -1L;
    }

    /* renamed from: u */
    public final Object m3576u(C1413u c1413u) {
        Object obj;
        InterfaceC1634d[] interfaceC1634dArrM3578w = AbstractC1460c.f6727a;
        synchronized (this) {
            try {
                long jM3575t = m3575t(c1413u);
                if (jM3575t < 0) {
                    obj = AbstractC1412t.f6679a;
                } else {
                    long j7 = c1413u.f6682a;
                    Object[] objArr = this.f6768g;
                    AbstractC2326h.m5096b(objArr);
                    Object obj2 = objArr[((int) jM3575t) & (objArr.length - 1)];
                    if (obj2 instanceof C1410r) {
                        obj2 = ((C1410r) obj2).f6670e;
                    }
                    c1413u.f6682a = jM3575t + 1;
                    Object obj3 = obj2;
                    interfaceC1634dArrM3578w = m3578w(j7);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC1634d interfaceC1634d : interfaceC1634dArrM3578w) {
            if (interfaceC1634d != null) {
                interfaceC1634d.mo2562g(C1386i.f6605a);
            }
        }
        return obj;
    }

    /* renamed from: v */
    public final void m3577v(long j7, long j8, long j9, long j10) {
        long jMin = Math.min(j8, j7);
        for (long jM3570o = m3570o(); jM3570o < jMin; jM3570o++) {
            Object[] objArr = this.f6768g;
            AbstractC2326h.m5096b(objArr);
            AbstractC1412t.m3399a(objArr, jM3570o, null);
        }
        this.f6769h = j7;
        this.f6770i = j8;
        this.f6771j = (int) (j9 - jMin);
        this.f6772k = (int) (j10 - j9);
    }

    /* renamed from: w */
    public final InterfaceC1634d[] m3578w(long j7) {
        long j8;
        int i7;
        InterfaceC1634d[] interfaceC1634dArr;
        long j9;
        long j10;
        AbstractC1461d[] abstractC1461dArr;
        C0239s c0239s = AbstractC1412t.f6679a;
        InterfaceC1634d[] interfaceC1634dArr2 = AbstractC1460c.f6727a;
        if (j7 <= this.f6770i) {
            long jM3570o = m3570o();
            long j11 = this.f6771j + jM3570o;
            int i8 = 0;
            if (this.f6724d != 0 && (abstractC1461dArr = this.f6723c) != null) {
                for (AbstractC1461d abstractC1461d : abstractC1461dArr) {
                    if (abstractC1461d != null) {
                        long j12 = ((C1413u) abstractC1461d).f6682a;
                        if (j12 >= 0 && j12 < j11) {
                            j11 = j12;
                        }
                    }
                }
            }
            if (j11 > this.f6770i) {
                long jM3570o2 = m3570o() + this.f6771j;
                int iMin = this.f6724d > 0 ? Math.min(this.f6772k, Integer.MAX_VALUE - ((int) (jM3570o2 - j11))) : this.f6772k;
                long j13 = this.f6772k + jM3570o2;
                if (iMin > 0) {
                    InterfaceC1634d[] interfaceC1634dArr3 = new InterfaceC1634d[iMin];
                    Object[] objArr = this.f6768g;
                    AbstractC2326h.m5096b(objArr);
                    long j14 = jM3570o2;
                    while (true) {
                        if (jM3570o2 >= j13) {
                            j8 = jM3570o;
                            i7 = 1;
                            j9 = j11;
                            interfaceC1634dArr = interfaceC1634dArr3;
                            j10 = j14;
                            break;
                        }
                        i7 = 1;
                        InterfaceC1634d[] interfaceC1634dArr4 = interfaceC1634dArr3;
                        Object obj = objArr[(objArr.length - 1) & ((int) jM3570o2)];
                        if (obj != c0239s) {
                            AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter", obj);
                            C1410r c1410r = (C1410r) obj;
                            int i9 = i8 + 1;
                            j8 = jM3570o;
                            interfaceC1634dArr4[i8] = c1410r.f6671f;
                            AbstractC1412t.m3399a(objArr, jM3570o2, c0239s);
                            long j15 = j14;
                            AbstractC1412t.m3399a(objArr, j15, c1410r.f6670e);
                            long j16 = j15 + 1;
                            if (i9 >= iMin) {
                                long j17 = j11;
                                j10 = j16;
                                j9 = j17;
                                interfaceC1634dArr = interfaceC1634dArr4;
                                break;
                            }
                            j14 = j16;
                            i8 = i9;
                        } else {
                            j8 = jM3570o;
                        }
                        jM3570o2++;
                        interfaceC1634dArr3 = interfaceC1634dArr4;
                        jM3570o = j8;
                    }
                } else {
                    j8 = jM3570o;
                    i7 = 1;
                    interfaceC1634dArr = interfaceC1634dArr2;
                    j9 = j11;
                    j10 = jM3570o2;
                }
                int i10 = (int) (j10 - j8);
                if (this.f6724d == 0) {
                    j9 = j10;
                }
                m3577v(Math.max(this.f6769h, j10 - Math.min(i7, i10)), j9, j10, j13);
                m3566j();
                return interfaceC1634dArr.length == 0 ? interfaceC1634dArr : m3569n(interfaceC1634dArr);
            }
        }
        return interfaceC1634dArr2;
    }
}
