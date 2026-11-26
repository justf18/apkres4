package p187z;

import android.os.Trace;
import androidx.emoji2.text.C0241u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p001a0.C0001a;
import p001a0.C0024x;
import p010b0.C0409a;
import p010b0.C0412d;
import p012b2.C0482g0;
import p049g0.C0838b;
import p065i0.AbstractC0997r;
import p071i6.C1034f;
import p071i6.InterfaceC1031e;
import p093l5.C1381d;
import p093l5.C1386i;
import p126q.C1667n;
import p126q.C1668o;
import p126q.C1669p;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.r */
/* loaded from: classes.dex */
public final class C2265r implements InterfaceC2256o {

    /* renamed from: c */
    public final AbstractC2259p f9281c;

    /* renamed from: d */
    public final C0241u f9282d;

    /* renamed from: e */
    public final AtomicReference f9283e = new AtomicReference(null);

    /* renamed from: f */
    public final Object f9284f = new Object();

    /* renamed from: g */
    public final HashSet f9285g;

    /* renamed from: h */
    public final C2258o1 f9286h;

    /* renamed from: i */
    public final C0001a f9287i;

    /* renamed from: j */
    public final HashSet f9288j;

    /* renamed from: k */
    public final C0001a f9289k;

    /* renamed from: l */
    public final C0001a f9290l;

    /* renamed from: m */
    public final C0001a f9291m;

    /* renamed from: n */
    public final C0001a f9292n;

    /* renamed from: o */
    public C0409a f9293o;

    /* renamed from: p */
    public boolean f9294p;

    /* renamed from: q */
    public final C2251m0 f9295q;

    /* renamed from: r */
    public final C2250m f9296r;

    /* renamed from: s */
    public boolean f9297s;

    public C2265r(AbstractC2259p abstractC2259p, C0241u c0241u) {
        this.f9281c = abstractC2259p;
        this.f9282d = c0241u;
        HashSet hashSet = new HashSet();
        this.f9285g = hashSet;
        C2258o1 c2258o1 = new C2258o1();
        this.f9286h = c2258o1;
        this.f9287i = new C0001a(4);
        this.f9288j = new HashSet();
        this.f9289k = new C0001a(4);
        C0001a c0001a = new C0001a(0);
        this.f9290l = c0001a;
        C0001a c0001a2 = new C0001a(0);
        this.f9291m = c0001a2;
        this.f9292n = new C0001a(4);
        this.f9293o = new C0409a();
        this.f9295q = new C2251m0(5);
        this.f9296r = new C2250m(c0241u, abstractC2259p, c2258o1, hashSet, c0001a, c0001a2, this);
        C0838b c0838b = AbstractC2235h.f9146a;
    }

    @Override // p187z.InterfaceC2256o
    /* renamed from: a */
    public final void mo355a() {
        synchronized (this.f9284f) {
            try {
                if (this.f9296r.f9201B) {
                    throw new IllegalStateException("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (!this.f9297s) {
                    boolean z6 = true;
                    this.f9297s = true;
                    C0838b c0838b = AbstractC2235h.f9147b;
                    if (this.f9286h.f9265d <= 0) {
                        z6 = false;
                    }
                    if (z6 || !this.f9285g.isEmpty()) {
                        C0482g0 c0482g0 = new C0482g0(this.f9285g);
                        if (z6) {
                            C2267r1 c2267r1M5000c = this.f9286h.m5000c();
                            try {
                                AbstractC2253n.m4980v(c2267r1M5000c, c0482g0);
                                c2267r1M5000c.m5032e();
                                this.f9282d.m879p();
                                this.f9282d.m861Q();
                                c0482g0.m1652b();
                            } catch (Throwable th) {
                                c2267r1M5000c.m5032e();
                                throw th;
                            }
                        }
                        c0482g0.m1651a();
                    }
                    this.f9296r.m4938g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C2240i1 c2240i1 = (C2240i1) this.f9281c;
        synchronized (c2240i1.f9167b) {
            c2240i1.f9170e.remove(this);
            c2240i1.f9171f = null;
            c2240i1.f9173h.remove(this);
            c2240i1.f9174i.remove(this);
        }
    }

    /* renamed from: b */
    public final void m5001b() {
        this.f9283e.set(null);
        ((C0024x) this.f9290l.f9d).m104b();
        ((C0024x) this.f9291m.f9d).m104b();
        this.f9285g.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.HashSet m5002c(java.util.HashSet r21, java.lang.Object r22, boolean r23) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            a0.a r2 = r0.f9287i
            java.lang.Object r2 = r2.f9d
            q.o r2 = (p126q.C1668o) r2
            java.lang.Object r2 = r2.m3914e(r1)
            if (r2 == 0) goto Lb4
            boolean r3 = r2 instanceof p126q.C1669p
            r4 = 1
            java.util.HashSet r5 = r0.f9288j
            a0.a r6 = r0.f9292n
            if (r3 == 0) goto L8e
            q.p r2 = (p126q.C1669p) r2
            java.lang.Object[] r3 = r2.f7225b
            long[] r2 = r2.f7224a
            int r7 = r2.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto Lb4
            r9 = r21
            r10 = 0
        L27:
            r11 = r2[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L88
            int r13 = r10 - r7
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L41:
            if (r15 >= r13) goto L83
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L7a
            int r16 = r10 << 3
            int r16 = r16 + r15
            r16 = r3[r16]
            r8 = r16
            z.d1 r8 = (p187z.C2225d1) r8
            boolean r16 = r6.m89q(r1, r8)
            if (r16 != 0) goto L7a
            r21 = r14
            int r14 = r8.m4888b(r1)
            if (r14 == r4) goto L7c
            q.o r14 = r8.f9109g
            if (r14 == 0) goto L6f
            if (r23 != 0) goto L6f
            r5.add(r8)
            goto L7c
        L6f:
            if (r9 != 0) goto L76
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>()
        L76:
            r9.add(r8)
            goto L7c
        L7a:
            r21 = r14
        L7c:
            long r11 = r11 >> r21
            int r15 = r15 + 1
            r14 = r21
            goto L41
        L83:
            r8 = r14
            if (r13 != r8) goto L87
            goto L88
        L87:
            return r9
        L88:
            if (r10 == r7) goto L8d
            int r10 = r10 + 1
            goto L27
        L8d:
            return r9
        L8e:
            z.d1 r2 = (p187z.C2225d1) r2
            boolean r3 = r6.m89q(r1, r2)
            if (r3 != 0) goto Lb4
            int r1 = r2.m4888b(r1)
            if (r1 == r4) goto Lb4
            q.o r1 = r2.f9109g
            if (r1 == 0) goto La6
            if (r23 != 0) goto La6
            r5.add(r2)
            return r21
        La6:
            if (r21 != 0) goto Lae
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            goto Lb0
        Lae:
            r1 = r21
        Lb0:
            r1.add(r2)
            return r1
        Lb4:
            return r21
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2265r.m5002c(java.util.HashSet, java.lang.Object, boolean):java.util.HashSet");
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f A[EDGE_INSN: B:26:0x008f->B:177:0x00a6 BREAK  A[LOOP:1: B:17:0x005d->B:27:0x0091], PHI: r5
  0x008f: PHI (r5v16 java.util.HashSet) = (r5v15 java.util.HashSet), (r5v17 java.util.HashSet) binds: [B:18:0x0069, B:25:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0129 A[EDGE_INSN: B:53:0x0129->B:211:0x00c8 BREAK  A[LOOP:12: B:44:0x00fc->B:54:0x012b], PHI: r5
  0x0129: PHI (r5v5 java.util.HashSet) = (r5v4 java.util.HashSet), (r5v6 java.util.HashSet) binds: [B:45:0x0106, B:52:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m5003d(java.util.Set r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2265r.m5003d(java.util.Set, boolean):void");
    }

    /* renamed from: e */
    public final void m5004e() {
        synchronized (this.f9284f) {
            try {
                m5005f(this.f9290l);
                m5011l();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f9285g.isEmpty()) {
                            HashSet hashSet = this.f9285g;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!hashSet.isEmpty()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        InterfaceC2243j1 interfaceC2243j1 = (InterfaceC2243j1) it.next();
                                        it.remove();
                                        interfaceC2243j1.mo4915b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e7) {
                        m5001b();
                        throw e7;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: f */
    public final void m5005f(C0001a c0001a) {
        long[] jArr;
        long[] jArr2;
        long j7;
        char c7;
        long j8;
        int i7;
        boolean zM3925f;
        long[] jArr3;
        C0241u c0241u = this.f9282d;
        C0001a c0001a2 = this.f9291m;
        C0482g0 c0482g0 = new C0482g0(this.f9285g);
        try {
            if (((C0024x) c0001a.f9d).m106d()) {
                if (((C0024x) c0001a2.f9d).m106d()) {
                    c0482g0.m1651a();
                    return;
                }
                return;
            }
            Trace.beginSection("Compose:applyChanges");
            try {
                C2267r1 c2267r1M5000c = this.f9286h.m5000c();
                try {
                    ((C0024x) c0001a.f9d).m105c(c0241u, c2267r1M5000c, c0482g0);
                    c2267r1M5000c.m5032e();
                    c0241u.m861Q();
                    Trace.endSection();
                    c0482g0.m1652b();
                    ArrayList arrayList = (ArrayList) c0482g0.f2677e;
                    int i8 = 0;
                    if (!arrayList.isEmpty()) {
                        Trace.beginSection("Compose:sideeffects");
                        try {
                            int size = arrayList.size();
                            for (int i9 = 0; i9 < size; i9++) {
                                ((InterfaceC2208a) arrayList.get(i9)).invoke();
                            }
                            arrayList.clear();
                            Trace.endSection();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (this.f9294p) {
                        Trace.beginSection("Compose:unobserve");
                        try {
                            this.f9294p = false;
                            C1668o c1668o = (C1668o) this.f9287i.f9d;
                            long[] jArr4 = c1668o.f7218a;
                            int length = jArr4.length - 2;
                            if (length >= 0) {
                                int i10 = 0;
                                while (true) {
                                    long j9 = jArr4[i10];
                                    char c8 = 7;
                                    long j10 = -9187201950435737472L;
                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i11 = 8;
                                        int i12 = 8 - ((~(i10 - length)) >>> 31);
                                        int i13 = i8;
                                        while (i13 < i12) {
                                            if ((j9 & 255) < 128) {
                                                int i14 = (i10 << 3) + i13;
                                                c7 = c8;
                                                Object obj = c1668o.f7219b[i14];
                                                Object obj2 = c1668o.f7220c[i14];
                                                j8 = j10;
                                                if (obj2 instanceof C1669p) {
                                                    C1669p c1669p = (C1669p) obj2;
                                                    Object[] objArr = c1669p.f7225b;
                                                    long[] jArr5 = c1669p.f7224a;
                                                    int i15 = i11;
                                                    int length2 = jArr5.length - 2;
                                                    if (length2 >= 0) {
                                                        j7 = j9;
                                                        int i16 = 0;
                                                        while (true) {
                                                            long j11 = jArr5[i16];
                                                            Object[] objArr2 = objArr;
                                                            long[] jArr6 = jArr5;
                                                            if ((((~j11) << c7) & j11 & j8) != j8) {
                                                                int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                                                int i18 = 0;
                                                                while (i18 < i17) {
                                                                    if ((j11 & 255) < 128) {
                                                                        jArr3 = jArr4;
                                                                        int i19 = (i16 << 3) + i18;
                                                                        if (!((C2225d1) objArr2[i19]).m4887a()) {
                                                                            c1669p.m3926g(i19);
                                                                        }
                                                                    } else {
                                                                        jArr3 = jArr4;
                                                                    }
                                                                    j11 >>= i15;
                                                                    i18++;
                                                                    jArr4 = jArr3;
                                                                }
                                                                jArr2 = jArr4;
                                                                if (i17 != i15) {
                                                                    break;
                                                                }
                                                            } else {
                                                                jArr2 = jArr4;
                                                            }
                                                            if (i16 == length2) {
                                                                break;
                                                            }
                                                            i16++;
                                                            objArr = objArr2;
                                                            jArr5 = jArr6;
                                                            jArr4 = jArr2;
                                                            i15 = 8;
                                                        }
                                                    } else {
                                                        jArr2 = jArr4;
                                                        j7 = j9;
                                                    }
                                                    zM3925f = c1669p.m3925f();
                                                } else {
                                                    jArr2 = jArr4;
                                                    j7 = j9;
                                                    AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1", obj2);
                                                    zM3925f = !((C2225d1) obj2).m4887a();
                                                }
                                                if (zM3925f) {
                                                    c1668o.m3917h(i14);
                                                }
                                                i7 = 8;
                                            } else {
                                                jArr2 = jArr4;
                                                j7 = j9;
                                                c7 = c8;
                                                j8 = j10;
                                                i7 = i11;
                                            }
                                            j9 = j7 >> i7;
                                            i13++;
                                            i11 = i7;
                                            c8 = c7;
                                            j10 = j8;
                                            jArr4 = jArr2;
                                        }
                                        jArr = jArr4;
                                        if (i12 != i11) {
                                            break;
                                        }
                                    } else {
                                        jArr = jArr4;
                                    }
                                    if (i10 == length) {
                                        break;
                                    }
                                    i10++;
                                    i8 = 0;
                                    jArr4 = jArr;
                                }
                            }
                            m5008i();
                            Trace.endSection();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (((C0024x) c0001a2.f9d).m106d()) {
                        c0482g0.m1651a();
                    }
                } catch (Throwable th3) {
                    c2267r1M5000c.m5032e();
                    throw th3;
                }
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th4) {
            if (((C0024x) c0001a2.f9d).m106d()) {
                c0482g0.m1651a();
            }
            throw th4;
        }
    }

    /* renamed from: g */
    public final void m5006g() {
        synchronized (this.f9284f) {
            try {
                if (((C0024x) this.f9291m.f9d).m107e()) {
                    m5005f(this.f9291m);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f9285g.isEmpty()) {
                            HashSet hashSet = this.f9285g;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!hashSet.isEmpty()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        InterfaceC2243j1 interfaceC2243j1 = (InterfaceC2243j1) it.next();
                                        it.remove();
                                        interfaceC2243j1.mo4915b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e7) {
                        m5001b();
                        throw e7;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* renamed from: h */
    public final void m5007h() {
        synchronized (this.f9284f) {
            try {
                this.f9296r.f9231t = null;
                if (!this.f9285g.isEmpty()) {
                    HashSet hashSet = this.f9285g;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!hashSet.isEmpty()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                InterfaceC2243j1 interfaceC2243j1 = (InterfaceC2243j1) it.next();
                                it.remove();
                                interfaceC2243j1.mo4915b();
                            }
                            Trace.endSection();
                        } finally {
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f9285g.isEmpty()) {
                            HashSet hashSet2 = this.f9285g;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!hashSet2.isEmpty()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = hashSet2.iterator();
                                    while (it2.hasNext()) {
                                        InterfaceC2243j1 interfaceC2243j12 = (InterfaceC2243j1) it2.next();
                                        it2.remove();
                                        interfaceC2243j12.mo4915b();
                                    }
                                    Trace.endSection();
                                } finally {
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e7) {
                        m5001b();
                        throw e7;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: i */
    public final void m5008i() {
        long[] jArr;
        long[] jArr2;
        long j7;
        char c7;
        long j8;
        int i7;
        int i8;
        boolean zM3925f;
        long[] jArr3;
        long j9;
        C1668o c1668o = (C1668o) this.f9289k.f9d;
        long[] jArr4 = c1668o.f7218a;
        int length = jArr4.length - 2;
        if (length >= 0) {
            int i9 = 0;
            while (true) {
                long j10 = jArr4[i9];
                char c8 = 7;
                long j11 = -9187201950435737472L;
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8;
                    int i11 = 8 - ((~(i9 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j10 & 255) < 128) {
                            int i13 = (i9 << 3) + i12;
                            Object obj = c1668o.f7219b[i13];
                            Object obj2 = c1668o.f7220c[i13];
                            c7 = c8;
                            boolean z6 = obj2 instanceof C1669p;
                            j8 = j11;
                            C0001a c0001a = this.f9287i;
                            if (z6) {
                                C1669p c1669p = (C1669p) obj2;
                                Object[] objArr = c1669p.f7225b;
                                long[] jArr5 = c1669p.f7224a;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    j7 = j10;
                                    int i14 = i10;
                                    int i15 = 0;
                                    while (true) {
                                        long j12 = jArr5[i15];
                                        long[] jArr6 = jArr5;
                                        i7 = i12;
                                        if ((((~j12) << c7) & j12 & j8) != j8) {
                                            int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                            int i17 = 0;
                                            while (i17 < i16) {
                                                if ((j12 & 255) < 128) {
                                                    jArr3 = jArr4;
                                                    int i18 = (i15 << 3) + i17;
                                                    j9 = j12;
                                                    if (!((C1668o) c0001a.f9d).m3911b((C2283x) objArr[i18])) {
                                                        c1669p.m3926g(i18);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    j9 = j12;
                                                }
                                                j12 = j9 >> i14;
                                                i17++;
                                                jArr4 = jArr3;
                                            }
                                            jArr2 = jArr4;
                                            if (i16 != i14) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                        }
                                        if (i15 == length2) {
                                            break;
                                        }
                                        i15++;
                                        i12 = i7;
                                        jArr5 = jArr6;
                                        jArr4 = jArr2;
                                        i14 = 8;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    j7 = j10;
                                    i7 = i12;
                                }
                                zM3925f = c1669p.m3925f();
                            } else {
                                jArr2 = jArr4;
                                j7 = j10;
                                i7 = i12;
                                AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1", obj2);
                                zM3925f = !((C1668o) c0001a.f9d).m3911b((C2283x) obj2);
                            }
                            if (zM3925f) {
                                c1668o.m3917h(i13);
                            }
                            i8 = 8;
                        } else {
                            jArr2 = jArr4;
                            j7 = j10;
                            c7 = c8;
                            j8 = j11;
                            i7 = i12;
                            i8 = i10;
                        }
                        j10 = j7 >> i8;
                        i12 = i7 + 1;
                        i10 = i8;
                        c8 = c7;
                        j11 = j8;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i11 != i10) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i9 == length) {
                    break;
                }
                i9++;
                jArr4 = jArr;
            }
        }
        HashSet hashSet = this.f9288j;
        if (hashSet.isEmpty()) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (!(((C2225d1) it.next()).f9109g != null)) {
                it.remove();
            }
        }
    }

    /* renamed from: j */
    public final void m5009j(C0838b c0838b) throws Exception {
        try {
            synchronized (this.f9284f) {
                m5010k();
                C0409a c0409a = this.f9293o;
                this.f9293o = new C0409a();
                try {
                    this.f9295q.getClass();
                    C2250m c2250m = this.f9296r;
                    if (!((C0024x) c2250m.f9216e.f9d).m106d()) {
                        AbstractC2253n.m4974p("Expected applyChanges() to have been called");
                        throw null;
                    }
                    c2250m.m4939h(c0409a, c0838b);
                } catch (Exception e7) {
                    this.f9293o = c0409a;
                    throw e7;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.f9285g.isEmpty()) {
                    HashSet hashSet = this.f9285g;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!hashSet.isEmpty()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                InterfaceC2243j1 interfaceC2243j1 = (InterfaceC2243j1) it.next();
                                it.remove();
                                interfaceC2243j1.mo4915b();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e8) {
                m5001b();
                throw e8;
            }
        }
    }

    /* renamed from: k */
    public final void m5010k() {
        Object obj = AbstractC2253n.f9250g;
        AtomicReference atomicReference = this.f9283e;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                AbstractC2253n.m4974p("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                m5003d((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                AbstractC2253n.m4974p("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                m5003d(set, true);
            }
        }
    }

    /* renamed from: l */
    public final void m5011l() {
        AtomicReference atomicReference = this.f9283e;
        Object andSet = atomicReference.getAndSet(null);
        if (AbstractC2326h.m5095a(andSet, AbstractC2253n.f9250g)) {
            return;
        }
        if (andSet instanceof Set) {
            m5003d((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                m5003d(set, false);
            }
            return;
        }
        if (andSet == null) {
            AbstractC2253n.m4974p("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        AbstractC2253n.m4974p("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    /* renamed from: m */
    public final void m5012m(ArrayList arrayList) throws Exception {
        HashSet hashSet = this.f9285g;
        if (arrayList.size() > 0) {
            ((AbstractC2260p0) ((C1381d) arrayList.get(0)).f6598c).getClass();
            throw null;
        }
        AbstractC2253n.m4981w(true);
        try {
            C2250m c2250m = this.f9296r;
            c2250m.getClass();
            try {
                c2250m.m4947p(arrayList);
                c2250m.m4934c();
            } catch (Throwable th) {
                c2250m.m4932a();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                if (!hashSet.isEmpty()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!hashSet.isEmpty()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                InterfaceC2243j1 interfaceC2243j1 = (InterfaceC2243j1) it.next();
                                it.remove();
                                interfaceC2243j1.mo4915b();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e7) {
                m5001b();
                throw e7;
            }
        }
    }

    /* renamed from: n */
    public final int m5013n(C2225d1 c2225d1, Object obj) {
        int iM4982x;
        int i7 = c2225d1.f9103a;
        if ((i7 & 2) != 0) {
            c2225d1.f9103a = i7 | 4;
        }
        C2220c c2220c = c2225d1.f9105c;
        if (c2220c != null && c2220c.f9092a != Integer.MIN_VALUE) {
            C2258o1 c2258o1 = this.f9286h;
            c2258o1.getClass();
            int i8 = c2220c.f9092a;
            if (!(i8 != Integer.MIN_VALUE && (iM4982x = AbstractC2253n.m4982x(c2258o1.f9271j, i8, c2258o1.f9265d)) >= 0 && AbstractC2326h.m5095a(c2258o1.f9271j.get(iM4982x), c2220c))) {
                synchronized (this.f9284f) {
                }
                return 1;
            }
            if (c2225d1.f9106d != null) {
                synchronized (this.f9284f) {
                    try {
                        C2250m c2250m = this.f9296r;
                        if (c2250m.f9201B && c2250m.m4922E(c2225d1, obj)) {
                            return 4;
                        }
                        InterfaceC1031e interfaceC1031eM4907e = null;
                        if (obj == null) {
                            this.f9293o.m1421f(c2225d1, null);
                        } else {
                            C0409a c0409a = this.f9293o;
                            if (c0409a.m1418c(c2225d1) >= 0) {
                                int iM1418c = c0409a.m1418c(c2225d1);
                                C0412d c0412d = (C0412d) (iM1418c >= 0 ? ((Object[]) c0409a.f2316c)[iM1418c] : null);
                                if (c0412d != null) {
                                    c0412d.add(obj);
                                }
                            } else {
                                C0412d c0412d2 = new C0412d();
                                c0412d2.add(obj);
                                c0409a.m1421f(c2225d1, c0412d2);
                            }
                        }
                        C2240i1 c2240i1 = (C2240i1) this.f9281c;
                        synchronized (c2240i1.f9167b) {
                            if (!c2240i1.f9173h.contains(this)) {
                                c2240i1.f9173h.add(this);
                                interfaceC1031eM4907e = c2240i1.m4907e();
                            }
                        }
                        if (interfaceC1031eM4907e != null) {
                            ((C1034f) interfaceC1031eM4907e).mo2562g(C1386i.f6605a);
                        }
                        return this.f9296r.f9201B ? 3 : 2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return 1;
    }

    /* renamed from: o */
    public final void m5014o() {
        C2265r c2265r;
        synchronized (this.f9284f) {
            try {
                for (Object obj : this.f9286h.f9266e) {
                    C2225d1 c2225d1 = obj instanceof C2225d1 ? (C2225d1) obj : null;
                    if (c2225d1 != null && (c2265r = c2225d1.f9104b) != null) {
                        c2265r.m5013n(c2225d1, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: p */
    public final void m5015p(Object obj) {
        Object objM3914e = ((C1668o) this.f9287i.f9d).m3914e(obj);
        if (objM3914e == null) {
            return;
        }
        boolean z6 = objM3914e instanceof C1669p;
        C0001a c0001a = this.f9292n;
        if (!z6) {
            C2225d1 c2225d1 = (C2225d1) objM3914e;
            if (c2225d1.m4888b(obj) == 4) {
                c0001a.m87o(obj, c2225d1);
                return;
            }
            return;
        }
        C1669p c1669p = (C1669p) objM3914e;
        Object[] objArr = c1669p.f7225b;
        long[] jArr = c1669p.f7224a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i7 = 0;
        while (true) {
            long j7 = jArr[i7];
            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j7) < 128) {
                        C2225d1 c2225d12 = (C2225d1) objArr[(i7 << 3) + i9];
                        if (c2225d12.m4888b(obj) == 4) {
                            c0001a.m87o(obj, c2225d12);
                        }
                    }
                    j7 >>= 8;
                }
                if (i8 != 8) {
                    return;
                }
            }
            if (i7 == length) {
                return;
            } else {
                i7++;
            }
        }
    }

    /* renamed from: q */
    public final boolean m5016q(Set set) {
        boolean z6 = set instanceof C0412d;
        C0001a c0001a = this.f9289k;
        C0001a c0001a2 = this.f9287i;
        if (!z6) {
            for (Object obj : set) {
                if (((C1668o) c0001a2.f9d).m3911b(obj) || ((C1668o) c0001a.f9d).m3911b(obj)) {
                    return true;
                }
            }
            return false;
        }
        C0412d c0412d = (C0412d) set;
        Object[] objArr = c0412d.f2322d;
        int i7 = c0412d.f2321c;
        for (int i8 = 0; i8 < i7; i8++) {
            Object obj2 = objArr[i8];
            AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet", obj2);
            if (((C1668o) c0001a2.f9d).m3911b(obj2) || ((C1668o) c0001a.f9d).m3911b(obj2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: r */
    public final boolean m5017r() {
        boolean zM4949r;
        synchronized (this.f9284f) {
            try {
                m5010k();
                try {
                    C0409a c0409a = this.f9293o;
                    this.f9293o = new C0409a();
                    try {
                        this.f9295q.getClass();
                        zM4949r = this.f9296r.m4949r(c0409a);
                        if (!zM4949r) {
                            m5011l();
                        }
                    } catch (Exception e7) {
                        this.f9293o = c0409a;
                        throw e7;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.f9285g.isEmpty()) {
                            HashSet hashSet = this.f9285g;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!hashSet.isEmpty()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        InterfaceC2243j1 interfaceC2243j1 = (InterfaceC2243j1) it.next();
                                        it.remove();
                                        interfaceC2243j1.mo4915b();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e8) {
                        m5001b();
                        throw e8;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return zM4949r;
    }

    /* renamed from: s */
    public final void m5018s() {
        this.f9294p = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.Set[]] */
    /* renamed from: t */
    public final void m5019t(Set set) {
        Object obj;
        boolean z6;
        Set set2;
        do {
            obj = this.f9283e.get();
            z6 = true;
            if (obj == null ? true : obj.equals(AbstractC2253n.f9250g)) {
                set2 = set;
            } else if (obj instanceof Set) {
                set2 = new Set[]{obj, set};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f9283e).toString());
                }
                Set[] setArr = (Set[]) obj;
                int length = setArr.length;
                ?? CopyOf = Arrays.copyOf(setArr, length + 1);
                CopyOf[length] = set;
                set2 = CopyOf;
            }
            AtomicReference atomicReference = this.f9283e;
            while (true) {
                if (atomicReference.compareAndSet(obj, set2)) {
                    break;
                } else if (atomicReference.get() != obj) {
                    z6 = false;
                    break;
                }
            }
        } while (!z6);
        if (obj == null) {
            synchronized (this.f9284f) {
                m5011l();
            }
        }
    }

    /* renamed from: u */
    public final void m5020u(Object obj) {
        C2225d1 c2225d1M4945n;
        int i7;
        C2250m c2250m = this.f9296r;
        if (c2250m.f9234w > 0 || (c2225d1M4945n = c2250m.m4945n()) == null) {
            return;
        }
        int i8 = c2225d1M4945n.f9103a | 1;
        c2225d1M4945n.f9103a = i8;
        if ((i8 & 32) == 0) {
            C1667n c1667n = c2225d1M4945n.f9108f;
            if (c1667n == null) {
                c1667n = new C1667n();
                c2225d1M4945n.f9108f = c1667n;
            }
            int i9 = c2225d1M4945n.f9107e;
            int iM3905b = c1667n.m3905b(obj);
            if (iM3905b < 0) {
                iM3905b = ~iM3905b;
                i7 = -1;
            } else {
                i7 = c1667n.f7214c[iM3905b];
            }
            c1667n.f7213b[iM3905b] = obj;
            c1667n.f7214c[iM3905b] = i9;
            if (i7 == c2225d1M4945n.f9107e) {
                return;
            }
            if (obj instanceof C2283x) {
                C1668o c1668o = c2225d1M4945n.f9109g;
                if (c1668o == null) {
                    c1668o = new C1668o();
                    c2225d1M4945n.f9109g = c1668o;
                }
                c1668o.m3919j(obj, ((C2283x) obj).m5059h().f9332f);
            }
        }
        if (obj instanceof AbstractC0997r) {
            ((AbstractC0997r) obj).m2797f(1);
        }
        this.f9287i.m87o(obj, c2225d1M4945n);
        if (!(obj instanceof C2283x)) {
            return;
        }
        C0001a c0001a = this.f9289k;
        c0001a.m90r(obj);
        C1667n c1667n2 = ((C2283x) obj).m5059h().f9331e;
        Object[] objArr = c1667n2.f7213b;
        long[] jArr = c1667n2.f7212a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j7 = jArr[i10];
            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j7) < 128) {
                        AbstractC0997r abstractC0997r = (AbstractC0997r) objArr[(i10 << 3) + i12];
                        if (abstractC0997r instanceof AbstractC0997r) {
                            abstractC0997r.m2797f(1);
                        }
                        c0001a.m87o(abstractC0997r, obj);
                    }
                    j7 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m5021v(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.f9284f
            monitor-enter(r0)
            r14.m5015p(r15)     // Catch: java.lang.Throwable -> L53
            a0.a r1 = r14.f9289k     // Catch: java.lang.Throwable -> L53
            java.lang.Object r1 = r1.f9d     // Catch: java.lang.Throwable -> L53
            q.o r1 = (p126q.C1668o) r1     // Catch: java.lang.Throwable -> L53
            java.lang.Object r15 = r1.m3914e(r15)     // Catch: java.lang.Throwable -> L53
            if (r15 == 0) goto L65
            boolean r1 = r15 instanceof p126q.C1669p     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L60
            q.p r15 = (p126q.C1669p) r15     // Catch: java.lang.Throwable -> L53
            java.lang.Object[] r1 = r15.f7225b     // Catch: java.lang.Throwable -> L53
            long[] r15 = r15.f7224a     // Catch: java.lang.Throwable -> L53
            int r2 = r15.length     // Catch: java.lang.Throwable -> L53
            int r2 = r2 + (-2)
            if (r2 < 0) goto L65
            r3 = 0
            r4 = r3
        L23:
            r5 = r15[r4]     // Catch: java.lang.Throwable -> L53
            long r7 = ~r5     // Catch: java.lang.Throwable -> L53
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L5b
            int r7 = r4 - r2
            int r7 = ~r7     // Catch: java.lang.Throwable -> L53
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L3d:
            if (r9 >= r7) goto L59
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L55
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]     // Catch: java.lang.Throwable -> L53
            z.x r10 = (p187z.C2283x) r10     // Catch: java.lang.Throwable -> L53
            r14.m5015p(r10)     // Catch: java.lang.Throwable -> L53
            goto L55
        L53:
            r15 = move-exception
            goto L67
        L55:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L3d
        L59:
            if (r7 != r8) goto L65
        L5b:
            if (r4 == r2) goto L65
            int r4 = r4 + 1
            goto L23
        L60:
            z.x r15 = (p187z.C2283x) r15     // Catch: java.lang.Throwable -> L53
            r14.m5015p(r15)     // Catch: java.lang.Throwable -> L53
        L65:
            monitor-exit(r0)
            return
        L67:
            monitor-exit(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2265r.m5021v(java.lang.Object):void");
    }
}
