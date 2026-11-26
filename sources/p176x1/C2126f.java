package p176x1;

import androidx.emoji2.text.C0241u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p027d2.C0700d;
import p164v1.C2026c;
import p182y1.AbstractC2193o;
import p182y1.C2180b;
import p182y1.C2181c;
import p182y1.C2183e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x1.f */
/* loaded from: classes.dex */
public final class C2126f extends C2125e {

    /* renamed from: A0 */
    public final C2026c f8609A0;

    /* renamed from: B0 */
    public int f8610B0;

    /* renamed from: C0 */
    public int f8611C0;

    /* renamed from: D0 */
    public int f8612D0;

    /* renamed from: E0 */
    public int f8613E0;

    /* renamed from: F0 */
    public C2122b[] f8614F0;

    /* renamed from: G0 */
    public C2122b[] f8615G0;

    /* renamed from: H0 */
    public int f8616H0;

    /* renamed from: I0 */
    public boolean f8617I0;

    /* renamed from: J0 */
    public boolean f8618J0;

    /* renamed from: K0 */
    public WeakReference f8619K0;

    /* renamed from: L0 */
    public WeakReference f8620L0;

    /* renamed from: M0 */
    public WeakReference f8621M0;

    /* renamed from: N0 */
    public WeakReference f8622N0;

    /* renamed from: O0 */
    public final HashSet f8623O0;

    /* renamed from: P0 */
    public final C2180b f8624P0;

    /* renamed from: u0 */
    public ArrayList f8625u0 = new ArrayList();

    /* renamed from: v0 */
    public final C0241u f8626v0 = new C0241u(this);

    /* renamed from: w0 */
    public final C2183e f8627w0;

    /* renamed from: x0 */
    public int f8628x0;

    /* renamed from: y0 */
    public C0700d f8629y0;

    /* renamed from: z0 */
    public boolean f8630z0;

    public C2126f() {
        C2183e c2183e = new C2183e();
        c2183e.f8998b = true;
        c2183e.f8999c = true;
        c2183e.f9001e = new ArrayList();
        new ArrayList();
        c2183e.f9002f = null;
        c2183e.f9003g = new C2180b();
        c2183e.f9004h = new ArrayList();
        c2183e.f8997a = this;
        c2183e.f9000d = this;
        this.f8627w0 = c2183e;
        this.f8629y0 = null;
        this.f8630z0 = false;
        this.f8609A0 = new C2026c();
        this.f8612D0 = 0;
        this.f8613E0 = 0;
        this.f8614F0 = new C2122b[4];
        this.f8615G0 = new C2122b[4];
        this.f8616H0 = 257;
        this.f8617I0 = false;
        this.f8618J0 = false;
        this.f8619K0 = null;
        this.f8620L0 = null;
        this.f8621M0 = null;
        this.f8622N0 = null;
        this.f8623O0 = new HashSet();
        this.f8624P0 = new C2180b();
    }

    /* renamed from: W */
    public static void m4727W(C2125e c2125e, C0700d c0700d, C2180b c2180b) {
        int i7;
        int i8;
        if (c0700d == null) {
            return;
        }
        int i9 = c2125e.f8580i0;
        int[] iArr = c2125e.f8601t;
        if (i9 == 8 || (c2125e instanceof C2129i) || (c2125e instanceof C2121a)) {
            c2180b.f8989e = 0;
            c2180b.f8990f = 0;
            return;
        }
        EnumC2124d[] enumC2124dArr = c2125e.f8557U;
        c2180b.f8985a = enumC2124dArr[0];
        c2180b.f8986b = enumC2124dArr[1];
        c2180b.f8987c = c2125e.m4718r();
        c2180b.f8988d = c2125e.m4714l();
        c2180b.f8993i = false;
        c2180b.f8994j = 0;
        EnumC2124d enumC2124d = c2180b.f8985a;
        EnumC2124d enumC2124d2 = EnumC2124d.f8534e;
        boolean z6 = enumC2124d == enumC2124d2;
        boolean z7 = c2180b.f8986b == enumC2124d2;
        boolean z8 = z6 && c2125e.f8561Y > 0.0f;
        boolean z9 = z7 && c2125e.f8561Y > 0.0f;
        EnumC2124d enumC2124d3 = EnumC2124d.f8533d;
        EnumC2124d enumC2124d4 = EnumC2124d.f8532c;
        if (z6 && c2125e.m4721u(0) && c2125e.f8597r == 0 && !z8) {
            c2180b.f8985a = enumC2124d3;
            if (z7 && c2125e.f8599s == 0) {
                c2180b.f8985a = enumC2124d4;
            }
            z6 = false;
        }
        if (z7 && c2125e.m4721u(1) && c2125e.f8599s == 0 && !z9) {
            c2180b.f8986b = enumC2124d3;
            if (z6 && c2125e.f8597r == 0) {
                c2180b.f8986b = enumC2124d4;
            }
            z7 = false;
        }
        if (c2125e.mo4669B()) {
            c2180b.f8985a = enumC2124d4;
            z6 = false;
        }
        if (c2125e.mo4670C()) {
            c2180b.f8986b = enumC2124d4;
            z7 = false;
        }
        if (z8) {
            if (iArr[0] == 4) {
                c2180b.f8985a = enumC2124d4;
            } else if (!z7) {
                if (c2180b.f8986b == enumC2124d4) {
                    i8 = c2180b.f8988d;
                } else {
                    c2180b.f8985a = enumC2124d3;
                    c0700d.m2245b(c2125e, c2180b);
                    i8 = c2180b.f8990f;
                }
                c2180b.f8985a = enumC2124d4;
                c2180b.f8987c = (int) (c2125e.f8561Y * i8);
            }
        }
        if (z9) {
            if (iArr[1] == 4) {
                c2180b.f8986b = enumC2124d4;
            } else if (!z6) {
                if (c2180b.f8985a == enumC2124d4) {
                    i7 = c2180b.f8987c;
                } else {
                    c2180b.f8986b = enumC2124d3;
                    c0700d.m2245b(c2125e, c2180b);
                    i7 = c2180b.f8989e;
                }
                c2180b.f8986b = enumC2124d4;
                if (c2125e.f8562Z == -1) {
                    c2180b.f8988d = (int) (i7 / c2125e.f8561Y);
                } else {
                    c2180b.f8988d = (int) (c2125e.f8561Y * i7);
                }
            }
        }
        c0700d.m2245b(c2125e, c2180b);
        c2125e.m4703P(c2180b.f8989e);
        c2125e.m4700M(c2180b.f8990f);
        c2125e.f8541E = c2180b.f8992h;
        c2125e.m4697J(c2180b.f8991g);
        c2180b.f8994j = 0;
    }

    @Override // p176x1.C2125e
    /* renamed from: D */
    public final void mo4693D() {
        this.f8609A0.m4588t();
        this.f8610B0 = 0;
        this.f8611C0 = 0;
        this.f8625u0.clear();
        super.mo4693D();
    }

    @Override // p176x1.C2125e
    /* renamed from: G */
    public final void mo4696G(C0241u c0241u) {
        super.mo4696G(c0241u);
        int size = this.f8625u0.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((C2125e) this.f8625u0.get(i7)).mo4696G(c0241u);
        }
    }

    @Override // p176x1.C2125e
    /* renamed from: Q */
    public final void mo4704Q(boolean z6, boolean z7) {
        super.mo4704Q(z6, z7);
        int size = this.f8625u0.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((C2125e) this.f8625u0.get(i7)).mo4704Q(z6, z7);
        }
    }

    /* renamed from: S */
    public final void m4728S(C2125e c2125e, int i7) {
        if (i7 == 0) {
            int i8 = this.f8612D0 + 1;
            C2122b[] c2122bArr = this.f8615G0;
            if (i8 >= c2122bArr.length) {
                this.f8615G0 = (C2122b[]) Arrays.copyOf(c2122bArr, c2122bArr.length * 2);
            }
            C2122b[] c2122bArr2 = this.f8615G0;
            int i9 = this.f8612D0;
            c2122bArr2[i9] = new C2122b(c2125e, 0, this.f8630z0);
            this.f8612D0 = i9 + 1;
            return;
        }
        if (i7 == 1) {
            int i10 = this.f8613E0 + 1;
            C2122b[] c2122bArr3 = this.f8614F0;
            if (i10 >= c2122bArr3.length) {
                this.f8614F0 = (C2122b[]) Arrays.copyOf(c2122bArr3, c2122bArr3.length * 2);
            }
            C2122b[] c2122bArr4 = this.f8614F0;
            int i11 = this.f8613E0;
            c2122bArr4[i11] = new C2122b(c2125e, 1, this.f8630z0);
            this.f8613E0 = i11 + 1;
        }
    }

    /* renamed from: T */
    public final void m4729T(C2026c c2026c) {
        C2126f c2126f;
        C2026c c2026c2;
        boolean zM4732X = m4732X(64);
        mo4673b(c2026c, zM4732X);
        int size = this.f8625u0.size();
        boolean z6 = false;
        for (int i7 = 0; i7 < size; i7++) {
            C2125e c2125e = (C2125e) this.f8625u0.get(i7);
            boolean[] zArr = c2125e.f8556T;
            zArr[0] = false;
            zArr[1] = false;
            if (c2125e instanceof C2121a) {
                z6 = true;
            }
        }
        if (z6) {
            for (int i8 = 0; i8 < size; i8++) {
                C2125e c2125e2 = (C2125e) this.f8625u0.get(i8);
                if (c2125e2 instanceof C2121a) {
                    C2121a c2121a = (C2121a) c2125e2;
                    for (int i9 = 0; i9 < c2121a.f8681v0; i9++) {
                        C2125e c2125e3 = c2121a.f8680u0[i9];
                        if (c2121a.f8503x0 || c2125e3.mo4674c()) {
                            int i10 = c2121a.f8502w0;
                            if (i10 == 0 || i10 == 1) {
                                c2125e3.f8556T[0] = true;
                            } else if (i10 == 2 || i10 == 3) {
                                c2125e3.f8556T[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f8623O0;
        hashSet.clear();
        for (int i11 = 0; i11 < size; i11++) {
            C2125e c2125e4 = (C2125e) this.f8625u0.get(i11);
            c2125e4.getClass();
            boolean z7 = c2125e4 instanceof AbstractC2133m;
            if (z7 || (c2125e4 instanceof C2129i)) {
                if (z7) {
                    hashSet.add(c2125e4);
                } else {
                    c2125e4.mo4673b(c2026c, zM4732X);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC2133m abstractC2133m = (AbstractC2133m) ((C2125e) it.next());
                for (int i12 = 0; i12 < abstractC2133m.f8681v0; i12++) {
                    if (hashSet.contains(abstractC2133m.f8680u0[i12])) {
                        abstractC2133m.mo4673b(c2026c, zM4732X);
                        hashSet.remove(abstractC2133m);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((C2125e) it2.next()).mo4673b(c2026c, zM4732X);
                }
                hashSet.clear();
            }
        }
        boolean z8 = C2026c.f8033p;
        EnumC2124d enumC2124d = EnumC2124d.f8533d;
        if (z8) {
            HashSet hashSet2 = new HashSet();
            for (int i13 = 0; i13 < size; i13++) {
                C2125e c2125e5 = (C2125e) this.f8625u0.get(i13);
                c2125e5.getClass();
                if (!(c2125e5 instanceof AbstractC2133m) && !(c2125e5 instanceof C2129i)) {
                    hashSet2.add(c2125e5);
                }
            }
            c2126f = this;
            c2026c2 = c2026c;
            c2126f.m4706a(this, c2026c2, hashSet2, this.f8557U[0] == enumC2124d ? 0 : 1, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                C2125e c2125e6 = (C2125e) it3.next();
                AbstractC2131k.m4748b(this, c2026c2, c2125e6);
                c2125e6.mo4673b(c2026c2, zM4732X);
            }
        } else {
            c2126f = this;
            c2026c2 = c2026c;
            for (int i14 = 0; i14 < size; i14++) {
                C2125e c2125e7 = (C2125e) c2126f.f8625u0.get(i14);
                if (c2125e7 instanceof C2126f) {
                    EnumC2124d[] enumC2124dArr = c2125e7.f8557U;
                    EnumC2124d enumC2124d2 = enumC2124dArr[0];
                    EnumC2124d enumC2124d3 = enumC2124dArr[1];
                    EnumC2124d enumC2124d4 = EnumC2124d.f8532c;
                    if (enumC2124d2 == enumC2124d) {
                        c2125e7.m4701N(enumC2124d4);
                    }
                    if (enumC2124d3 == enumC2124d) {
                        c2125e7.m4702O(enumC2124d4);
                    }
                    c2125e7.mo4673b(c2026c2, zM4732X);
                    if (enumC2124d2 == enumC2124d) {
                        c2125e7.m4701N(enumC2124d2);
                    }
                    if (enumC2124d3 == enumC2124d) {
                        c2125e7.m4702O(enumC2124d3);
                    }
                } else {
                    AbstractC2131k.m4748b(this, c2026c2, c2125e7);
                    if (!(c2125e7 instanceof AbstractC2133m) && !(c2125e7 instanceof C2129i)) {
                        c2125e7.mo4673b(c2026c2, zM4732X);
                    }
                }
            }
        }
        if (c2126f.f8612D0 > 0) {
            AbstractC2131k.m4747a(this, c2026c2, null, 0);
        }
        if (c2126f.f8613E0 > 0) {
            AbstractC2131k.m4747a(this, c2026c2, null, 1);
        }
    }

    /* renamed from: U */
    public final boolean m4730U(int i7, boolean z6) {
        boolean z7;
        boolean z8;
        EnumC2124d enumC2124d;
        boolean z9;
        C2183e c2183e = this.f8627w0;
        ArrayList arrayList = c2183e.f9001e;
        C2126f c2126f = c2183e.f8997a;
        boolean z10 = false;
        EnumC2124d enumC2124dM4713k = c2126f.m4713k(0);
        EnumC2124d enumC2124dM4713k2 = c2126f.m4713k(1);
        int iM4719s = c2126f.m4719s();
        int iM4720t = c2126f.m4720t();
        EnumC2124d enumC2124d2 = EnumC2124d.f8532c;
        if (z6 && (enumC2124dM4713k == (enumC2124d = EnumC2124d.f8533d) || enumC2124dM4713k2 == enumC2124d)) {
            int size = arrayList.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    z9 = z6;
                    break;
                }
                Object obj = arrayList.get(i8);
                i8++;
                AbstractC2193o abstractC2193o = (AbstractC2193o) obj;
                if (abstractC2193o.f9035f == i7 && !abstractC2193o.mo4837k()) {
                    z9 = false;
                    break;
                }
            }
            if (i7 == 0) {
                if (z9 && enumC2124dM4713k == enumC2124d) {
                    c2126f.m4701N(enumC2124d2);
                    c2126f.m4703P(c2183e.m4843d(c2126f, 0));
                    c2126f.f8569d.f9034e.mo4849d(c2126f.m4718r());
                }
            } else if (z9 && enumC2124dM4713k2 == enumC2124d) {
                c2126f.m4702O(enumC2124d2);
                c2126f.m4700M(c2183e.m4843d(c2126f, 1));
                c2126f.f8571e.f9034e.mo4849d(c2126f.m4714l());
            }
        }
        EnumC2124d enumC2124d3 = EnumC2124d.f8535f;
        if (i7 == 0) {
            EnumC2124d enumC2124d4 = c2126f.f8557U[0];
            if (enumC2124d4 == enumC2124d2 || enumC2124d4 == enumC2124d3) {
                int iM4718r = c2126f.m4718r() + iM4719s;
                c2126f.f8569d.f9038i.mo4849d(iM4718r);
                c2126f.f8569d.f9034e.mo4849d(iM4718r - iM4719s);
                z8 = true;
                z7 = true;
            } else {
                z7 = true;
                z8 = false;
            }
        } else {
            z7 = true;
            EnumC2124d enumC2124d5 = c2126f.f8557U[1];
            if (enumC2124d5 == enumC2124d2 || enumC2124d5 == enumC2124d3) {
                int iM4714l = c2126f.m4714l() + iM4720t;
                c2126f.f8571e.f9038i.mo4849d(iM4714l);
                c2126f.f8571e.f9034e.mo4849d(iM4714l - iM4720t);
                z8 = true;
            } else {
                z8 = false;
            }
        }
        c2183e.m4846g();
        int size2 = arrayList.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList.get(i9);
            i9++;
            AbstractC2193o abstractC2193o2 = (AbstractC2193o) obj2;
            if (abstractC2193o2.f9035f == i7 && (abstractC2193o2.f9031b != c2126f || abstractC2193o2.f9036g)) {
                abstractC2193o2.mo4834e();
            }
        }
        int size3 = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size3) {
                z10 = z7;
                break;
            }
            Object obj3 = arrayList.get(i10);
            i10++;
            AbstractC2193o abstractC2193o3 = (AbstractC2193o) obj3;
            if (abstractC2193o3.f9035f == i7 && (z8 || abstractC2193o3.f9031b != c2126f)) {
                if (!abstractC2193o3.f9037h.f9014j || !abstractC2193o3.f9038i.f9014j || (!(abstractC2193o3 instanceof C2181c) && !abstractC2193o3.f9034e.f9014j)) {
                    break;
                }
            }
        }
        c2126f.m4701N(enumC2124dM4713k);
        c2126f.m4702O(enumC2124dM4713k2);
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:338:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0698 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0841 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:499:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x08bb  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x08e6  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x091e A[PHI: r15 r25
  0x091e: PHI (r15v8 boolean) = (r15v7 boolean), (r15v12 boolean), (r15v12 boolean), (r15v12 boolean) binds: [B:507:0x08e4, B:515:0x0906, B:516:0x0908, B:518:0x090e] A[DONT_GENERATE, DONT_INLINE]
  0x091e: PHI (r25v5 boolean) = (r25v4 boolean), (r25v6 boolean), (r25v6 boolean), (r25v6 boolean) binds: [B:507:0x08e4, B:515:0x0906, B:516:0x0908, B:518:0x090e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0924  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0934  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0925 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4731V() {
        /*
            Method dump skipped, instructions count: 2372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p176x1.C2126f.m4731V():void");
    }

    /* renamed from: X */
    public final boolean m4732X(int i7) {
        return (this.f8616H0 & i7) == i7;
    }

    @Override // p176x1.C2125e
    /* renamed from: o */
    public final void mo4717o(StringBuilder sb) {
        sb.append(this.f8581j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.f8559W);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.f8560X);
        sb.append("\n");
        ArrayList arrayList = this.f8625u0;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((C2125e) obj).mo4717o(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
