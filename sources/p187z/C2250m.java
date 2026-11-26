package p187z;

import android.os.Trace;
import android.util.SparseArray;
import androidx.emoji2.text.C0241u;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import p000a.AbstractC0000a;
import p001a0.C0001a;
import p001a0.C0002b;
import p001a0.C0003c;
import p001a0.C0007g;
import p001a0.C0008h;
import p001a0.C0009i;
import p001a0.C0010j;
import p001a0.C0015o;
import p001a0.C0016p;
import p001a0.C0018r;
import p001a0.C0019s;
import p001a0.C0020t;
import p001a0.C0024x;
import p010b0.C0409a;
import p010b0.C0412d;
import p011b1.C0435j;
import p049g0.C0840d;
import p049g0.C0841e;
import p065i0.C0994o;
import p073j0.AbstractC1100b;
import p093l5.C1381d;
import p126q.C1665l;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.m */
/* loaded from: classes.dex */
public final class C2250m implements InterfaceC2247l {

    /* renamed from: B */
    public boolean f9201B;

    /* renamed from: C */
    public C2255n1 f9202C;

    /* renamed from: D */
    public C2258o1 f9203D;

    /* renamed from: E */
    public C2267r1 f9204E;

    /* renamed from: F */
    public boolean f9205F;

    /* renamed from: G */
    public InterfaceC2287y0 f9206G;

    /* renamed from: H */
    public final C0002b f9207H;

    /* renamed from: I */
    public C2220c f9208I;

    /* renamed from: J */
    public C0003c f9209J;

    /* renamed from: K */
    public boolean f9210K;

    /* renamed from: L */
    public int f9211L;

    /* renamed from: a */
    public final C0241u f9212a;

    /* renamed from: b */
    public final AbstractC2259p f9213b;

    /* renamed from: c */
    public final C2258o1 f9214c;

    /* renamed from: d */
    public final HashSet f9215d;

    /* renamed from: e */
    public final C0001a f9216e;

    /* renamed from: f */
    public final C0001a f9217f;

    /* renamed from: g */
    public final C2265r f9218g;

    /* renamed from: i */
    public C2284x0 f9220i;

    /* renamed from: j */
    public int f9221j;

    /* renamed from: l */
    public int f9223l;

    /* renamed from: n */
    public int[] f9225n;

    /* renamed from: o */
    public C1665l f9226o;

    /* renamed from: p */
    public boolean f9227p;

    /* renamed from: t */
    public C0001a f9231t;

    /* renamed from: u */
    public boolean f9232u;

    /* renamed from: w */
    public int f9234w;

    /* renamed from: x */
    public int f9235x;

    /* renamed from: y */
    public boolean f9236y;

    /* renamed from: h */
    public final C2290z0 f9219h = new C2290z0(1);

    /* renamed from: k */
    public final C0435j f9222k = new C0435j();

    /* renamed from: m */
    public final C0435j f9224m = new C0435j();

    /* renamed from: q */
    public final ArrayList f9228q = new ArrayList();

    /* renamed from: r */
    public final C0435j f9229r = new C0435j();

    /* renamed from: s */
    public C0841e f9230s = C0841e.f5206f;

    /* renamed from: v */
    public final C0435j f9233v = new C0435j();

    /* renamed from: z */
    public final C0994o f9237z = new C0994o(1, this);

    /* renamed from: A */
    public final C2290z0 f9200A = new C2290z0(1);

    public C2250m(C0241u c0241u, AbstractC2259p abstractC2259p, C2258o1 c2258o1, HashSet hashSet, C0001a c0001a, C0001a c0001a2, C2265r c2265r) {
        this.f9212a = c0241u;
        this.f9213b = abstractC2259p;
        this.f9214c = c2258o1;
        this.f9215d = hashSet;
        this.f9216e = c0001a;
        this.f9217f = c0001a2;
        this.f9218g = c2265r;
        C2255n1 c2255n1M4999b = c2258o1.m4999b();
        c2255n1M4999b.m4987c();
        this.f9202C = c2255n1M4999b;
        C2258o1 c2258o12 = new C2258o1();
        this.f9203D = c2258o12;
        C2267r1 c2267r1M5000c = c2258o12.m5000c();
        c2267r1M5000c.m5032e();
        this.f9204E = c2267r1M5000c;
        this.f9207H = new C0002b(this, c0001a);
        C2255n1 c2255n1M4999b2 = this.f9203D.m4999b();
        try {
            C2220c c2220cM4985a = c2255n1M4999b2.m4985a(0);
            c2255n1M4999b2.m4987c();
            this.f9208I = c2220cM4985a;
            this.f9209J = new C0003c();
        } catch (Throwable th) {
            c2255n1M4999b2.m4987c();
            throw th;
        }
    }

    /* renamed from: x */
    public static final int m4917x(C2250m c2250m, int i7, boolean z6, int i8) {
        C0002b c0002b = c2250m.f9207H;
        C2255n1 c2255n1 = c2250m.f9202C;
        int[] iArr = c2255n1.f9253b;
        int[] iArr2 = c2255n1.f9253b;
        int i9 = i7 * 5;
        if ((iArr[i9 + 1] & 134217728) != 0) {
            int i10 = iArr[i9];
            Object objM4993i = c2255n1.m4993i(iArr, i7);
            if (i10 == 206 && AbstractC2326h.m5095a(objM4993i, AbstractC2253n.f9248e)) {
                c2255n1.m4990f(i7, 0);
                return AbstractC2253n.m4969k(iArr2, i7);
            }
            if (!AbstractC2253n.m4967i(iArr2, i7)) {
                return AbstractC2253n.m4969k(iArr2, i7);
            }
        } else if (AbstractC2253n.m4962d(iArr, i7)) {
            int i11 = iArr2[i9 + 3] + i7;
            int iM4917x = 0;
            for (int i12 = i7 + 1; i12 < i11; i12 += iArr2[(i12 * 5) + 3]) {
                boolean zM4967i = AbstractC2253n.m4967i(iArr2, i12);
                if (zM4967i) {
                    c0002b.m93c();
                    c0002b.f17h.f9358a.add(c2255n1.m4992h(i12));
                }
                iM4917x += m4917x(c2250m, i12, zM4967i || z6, zM4967i ? 0 : i8 + iM4917x);
                if (zM4967i) {
                    c0002b.m93c();
                    c0002b.m91a();
                }
            }
            if (!AbstractC2253n.m4967i(iArr2, i7)) {
                return iM4917x;
            }
        } else if (!AbstractC2253n.m4967i(iArr2, i7)) {
            return AbstractC2253n.m4969k(iArr2, i7);
        }
        return 1;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
    	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:118)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4918A(int r22, p187z.C2266r0 r23, p187z.InterfaceC2287y0 r24) {
        /*
            Method dump skipped, instructions count: 918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2250m.m4918A(int, z.r0, z.y0):void");
    }

    /* renamed from: B */
    public final void m4919B(Object obj, boolean z6) {
        if (z6) {
            C2255n1 c2255n1 = this.f9202C;
            if (c2255n1.f9261j <= 0) {
                if (!AbstractC2253n.m4967i(c2255n1.f9253b, c2255n1.f9258g)) {
                    throw new IllegalArgumentException("Expected a node group");
                }
                c2255n1.m4997m();
                return;
            }
            return;
        }
        if (obj != null && this.f9202C.m4989e() != obj) {
            C0002b c0002b = this.f9207H;
            c0002b.getClass();
            c0002b.m94d(false);
            C0024x c0024x = (C0024x) c0002b.f11b.f9d;
            C0019s c0019s = C0019s.f39c;
            int i7 = c0019s.f43b;
            c0024x.m110h(c0019s);
            AbstractC0000a.m28o0(c0024x, 0, obj);
            int i8 = c0024x.f54g;
            int i9 = c0019s.f42a;
            if (i8 != C0024x.m103a(c0024x, i9) || c0024x.f55h != C0024x.m103a(c0024x, i7)) {
                StringBuilder sb = new StringBuilder();
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    if (((1 << i11) & c0024x.f54g) != 0) {
                        if (i10 > 0) {
                            sb.append(", ");
                        }
                        sb.append(c0019s.mo97b(i11));
                        i10++;
                    }
                }
                String string = sb.toString();
                StringBuilder sbM4897d = AbstractC2233g0.m4897d(string, "StringBuilder().apply(builderAction).toString()");
                int i12 = 0;
                for (int i13 = 0; i13 < i7; i13++) {
                    if (((1 << i13) & c0024x.f55h) != 0) {
                        if (i10 > 0) {
                            sbM4897d.append(", ");
                        }
                        sbM4897d.append(c0019s.mo98c(i13));
                        i12++;
                    }
                }
                String string2 = sbM4897d.toString();
                AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string2);
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(c0019s);
                sb2.append(". Not all arguments were provided. Missing ");
                AbstractC2233g0.m4898e(sb2, i10, " int arguments (", string, ") and ");
                throw new IllegalStateException(AbstractC2233g0.m4896c(sb2, i12, " object arguments (", string2, ").").toString());
            }
        }
        this.f9202C.m4997m();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p187z.C2250m m4920C(int r5) {
        /*
            r4 = this;
            r0 = 0
            r4.m4918A(r5, r0, r0)
            boolean r5 = r4.f9210K
            z.z0 r1 = r4.f9200A
            z.r r2 = r4.f9218g
            if (r5 == 0) goto L24
            z.d1 r5 = new z.d1
            r5.<init>(r2)
            java.util.ArrayList r0 = r1.f9358a
            r0.add(r5)
            r4.m4930M(r5)
            int r0 = r4.f9235x
            r5.f9107e = r0
            int r0 = r5.f9103a
            r0 = r0 & (-17)
            r5.f9103a = r0
            return r4
        L24:
            z.n1 r5 = r4.f9202C
            int r5 = r5.f9260i
            java.util.ArrayList r3 = r4.f9228q
            int r5 = p187z.AbstractC2253n.m4976r(r5, r3)
            if (r5 < 0) goto L37
            java.lang.Object r5 = r3.remove(r5)
            r0 = r5
            z.f0 r0 = (p187z.C2230f0) r0
        L37:
            z.n1 r5 = r4.f9202C
            java.lang.Object r5 = r5.m4991g()
            z.m0 r3 = p187z.C2244k.f9192a
            boolean r3 = p193z5.AbstractC2326h.m5095a(r5, r3)
            if (r3 == 0) goto L4e
            z.d1 r5 = new z.d1
            r5.<init>(r2)
            r4.m4930M(r5)
            goto L55
        L4e:
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            p193z5.AbstractC2326h.m5097c(r2, r5)
            z.d1 r5 = (p187z.C2225d1) r5
        L55:
            if (r0 != 0) goto L70
            int r0 = r5.f9103a
            r2 = r0 & 64
            if (r2 == 0) goto L5f
            r2 = 1
            goto L60
        L5f:
            r2 = 0
        L60:
            if (r2 == 0) goto L66
            r0 = r0 & (-65)
            r5.f9103a = r0
        L66:
            if (r2 == 0) goto L69
            goto L70
        L69:
            int r0 = r5.f9103a
            r0 = r0 & (-9)
            r5.f9103a = r0
            goto L76
        L70:
            int r0 = r5.f9103a
            r0 = r0 | 8
            r5.f9103a = r0
        L76:
            java.util.ArrayList r0 = r1.f9358a
            r0.add(r5)
            int r0 = r4.f9235x
            r5.f9107e = r0
            int r0 = r5.f9103a
            r0 = r0 & (-17)
            r5.f9103a = r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2250m.m4920C(int):z.m");
    }

    /* renamed from: D */
    public final void m4921D() {
        Object value;
        C2258o1 c2258o1 = this.f9214c;
        this.f9202C = c2258o1.m4999b();
        m4918A(100, null, null);
        this.f9230s = AbstractC2262q.f9276a;
        this.f9233v.m1505c(this.f9232u ? 1 : 0);
        this.f9232u = m4933b(this.f9230s);
        this.f9206G = null;
        if (!this.f9227p) {
            this.f9227p = false;
        }
        if (!this.f9236y) {
            this.f9236y = false;
        }
        C0841e c0841e = this.f9230s;
        C2285x1 c2285x1 = AbstractC1100b.f5848a;
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>", c2285x1);
        if (c0841e.containsKey(c2285x1)) {
            InterfaceC2282w1 interfaceC2282w1 = (InterfaceC2282w1) c0841e.get(c2285x1);
            value = interfaceC2282w1 != null ? interfaceC2282w1.getValue() : null;
        } else {
            value = c2285x1.f9085a.f9197c.getValue();
        }
        Set set = (Set) value;
        if (set != null) {
            set.add(c2258o1);
        }
        m4918A(1000, null, null);
    }

    /* renamed from: E */
    public final boolean m4922E(C2225d1 c2225d1, Object obj) {
        C2220c c2220c = c2225d1.f9105c;
        if (c2220c == null) {
            return false;
        }
        int iM4998a = this.f9202C.f9252a.m4998a(c2220c);
        if (!this.f9201B || iM4998a < this.f9202C.f9258g) {
            return false;
        }
        ArrayList arrayList = this.f9228q;
        int iM4976r = AbstractC2253n.m4976r(iM4998a, arrayList);
        C0412d c0412d = null;
        if (iM4976r < 0) {
            int i7 = -(iM4976r + 1);
            if (obj != null) {
                c0412d = new C0412d();
                c0412d.add(obj);
            }
            arrayList.add(i7, new C2230f0(c2225d1, iM4998a, c0412d));
            return true;
        }
        if (obj == null) {
            ((C2230f0) arrayList.get(iM4976r)).f9127c = null;
            return true;
        }
        C0412d c0412d2 = ((C2230f0) arrayList.get(iM4976r)).f9127c;
        if (c0412d2 != null) {
            c0412d2.add(obj);
        }
        return true;
    }

    /* renamed from: F */
    public final void m4923F(int i7, Object obj, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                this.f9211L = ((Enum) obj).ordinal() ^ Integer.rotateLeft(this.f9211L, 3);
                return;
            } else {
                this.f9211L = obj.hashCode() ^ Integer.rotateLeft(this.f9211L, 3);
                return;
            }
        }
        if (obj2 == null || i7 != 207 || obj2.equals(C2244k.f9192a)) {
            this.f9211L = i7 ^ Integer.rotateLeft(this.f9211L, 3);
        } else {
            this.f9211L = obj2.hashCode() ^ Integer.rotateLeft(this.f9211L, 3);
        }
    }

    /* renamed from: G */
    public final void m4924G(int i7, Object obj, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                m4925H(((Enum) obj).ordinal());
                return;
            } else {
                m4925H(obj.hashCode());
                return;
            }
        }
        if (obj2 == null || i7 != 207 || obj2.equals(C2244k.f9192a)) {
            m4925H(i7);
        } else {
            m4925H(obj2.hashCode());
        }
    }

    /* renamed from: H */
    public final void m4925H(int i7) {
        this.f9211L = Integer.rotateRight(Integer.hashCode(i7) ^ this.f9211L, 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x009d, code lost:
    
        r22 = r13;
        r13 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00aa, code lost:
    
        if (((r3 & ((~r3) << r15)) & r22) == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ac, code lost:
    
        r3 = r13.m3895a(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b4, code lost:
    
        if (r13.f7206f != 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c7, code lost:
    
        if (((r13.f7201a[r3 >> 3] >> ((r3 & 7) << 3)) & 255) != 254) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ca, code lost:
    
        r3 = r13.f7204d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cc, code lost:
    
        if (r3 <= 8) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e3, code lost:
    
        if (java.lang.Long.compare((r13.f7205e * 32) ^ Long.MIN_VALUE, (r3 * 25) ^ Long.MIN_VALUE) > 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e5, code lost:
    
        r13.m3899e(p126q.AbstractC1671r.m3929b(r13.f7204d));
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ef, code lost:
    
        r13.m3899e(p126q.AbstractC1671r.m3929b(r13.f7204d));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00f8, code lost:
    
        r3 = r13.m3895a(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00fc, code lost:
    
        r13.f7205e++;
        r4 = r13.f7206f;
        r5 = r13.f7201a;
        r6 = r3 >> 3;
        r14 = r5[r6];
        r7 = (r3 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0116, code lost:
    
        if (((r14 >> r7) & 255) != 128) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0119, code lost:
    
        r16 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x011b, code lost:
    
        r13.f7206f = r4 - r16;
        r5[r6] = ((~(255 << r7)) & r14) | (r11 << r7);
        r4 = r13.f7204d;
        r6 = ((r3 - 7) & r4) + (r4 & 7);
        r4 = r6 >> 3;
        r6 = (r6 & 7) << 3;
        r5[r4] = (r5[r4] & (~(255 << r6))) | (r11 << r6);
        r3 = ~r3;
     */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4926I(int r25, int r26) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2250m.m4926I(int, int):void");
    }

    /* renamed from: J */
    public final void m4927J(int i7, int i8) {
        int iM4931N = m4931N(i7);
        if (iM4931N != i8) {
            int i9 = i8 - iM4931N;
            C2290z0 c2290z0 = this.f9219h;
            int size = c2290z0.f9358a.size() - 1;
            while (i7 != -1) {
                int iM4931N2 = m4931N(i7) + i9;
                m4926I(i7, iM4931N2);
                int i10 = size;
                while (true) {
                    if (-1 < i10) {
                        C2284x0 c2284x0 = (C2284x0) c2290z0.f9358a.get(i10);
                        if (c2284x0 != null && c2284x0.m5061b(i7, iM4931N2)) {
                            size = i10 - 1;
                            break;
                        }
                        i10--;
                    } else {
                        break;
                    }
                }
                if (i7 < 0) {
                    i7 = this.f9202C.f9260i;
                } else if (AbstractC2253n.m4967i(this.f9202C.f9253b, i7)) {
                    return;
                } else {
                    i7 = AbstractC2253n.m4970l(this.f9202C.f9253b, i7);
                }
            }
        }
    }

    /* renamed from: K */
    public final C0841e m4928K(InterfaceC2287y0 interfaceC2287y0, C0841e c0841e) {
        C0841e c0841e2 = (C0841e) interfaceC2287y0;
        c0841e2.getClass();
        C0840d c0840d = new C0840d(c0841e2);
        c0840d.putAll(c0841e);
        C0841e c0841eM2522a = c0840d.m2522a();
        m4918A(204, AbstractC2253n.f9247d, null);
        m4948q();
        m4930M(c0841eM2522a);
        m4948q();
        m4930M(c0841e);
        m4941j();
        return c0841eM2522a;
    }

    /* renamed from: L */
    public final void m4929L(Object obj) {
        if (obj instanceof InterfaceC2243j1) {
            if (this.f9210K) {
                C0024x c0024x = (C0024x) this.f9207H.f11b.f9d;
                C0015o c0015o = C0015o.f35c;
                int i7 = c0015o.f43b;
                c0024x.m110h(c0015o);
                AbstractC0000a.m28o0(c0024x, 0, (InterfaceC2243j1) obj);
                int i8 = c0024x.f54g;
                int i9 = c0015o.f42a;
                if (i8 != C0024x.m103a(c0024x, i9) || c0024x.f55h != C0024x.m103a(c0024x, i7)) {
                    StringBuilder sb = new StringBuilder();
                    int i10 = 0;
                    for (int i11 = 0; i11 < i9; i11++) {
                        if (((1 << i11) & c0024x.f54g) != 0) {
                            if (i10 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c0015o.mo97b(i11));
                            i10++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbM4897d = AbstractC2233g0.m4897d(string, "StringBuilder().apply(builderAction).toString()");
                    int i12 = 0;
                    for (int i13 = 0; i13 < i7; i13++) {
                        if (((1 << i13) & c0024x.f55h) != 0) {
                            if (i10 > 0) {
                                sbM4897d.append(", ");
                            }
                            sbM4897d.append(c0015o.mo98c(i13));
                            i12++;
                        }
                    }
                    String string2 = sbM4897d.toString();
                    AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string2);
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(c0015o);
                    sb2.append(". Not all arguments were provided. Missing ");
                    AbstractC2233g0.m4898e(sb2, i10, " int arguments (", string, ") and ");
                    throw new IllegalStateException(AbstractC2233g0.m4896c(sb2, i12, " object arguments (", string2, ").").toString());
                }
            }
            this.f9215d.add(obj);
            C2246k1 c2246k1 = new C2246k1();
            c2246k1.f9196a = (InterfaceC2243j1) obj;
            obj = c2246k1;
        }
        m4930M(obj);
    }

    /* renamed from: M */
    public final void m4930M(Object obj) {
        int i7;
        int i8 = 1;
        if (this.f9210K) {
            C2267r1 c2267r1 = this.f9204E;
            if (c2267r1.f9311m > 0) {
                c2267r1.m5044q(1, c2267r1.f9318t);
            }
            Object[] objArr = c2267r1.f9301c;
            int i9 = c2267r1.f9306h;
            c2267r1.f9306h = i9 + 1;
            Object obj2 = objArr[c2267r1.m5034g(i9)];
            int i10 = c2267r1.f9306h;
            if (i10 <= c2267r1.f9307i) {
                c2267r1.f9301c[c2267r1.m5034g(i10 - 1)] = obj;
                return;
            } else {
                AbstractC2253n.m4974p("Writing to an invalid slot");
                throw null;
            }
        }
        C2255n1 c2255n1 = this.f9202C;
        int iM4971m = (c2255n1.f9262k - AbstractC2253n.m4971m(c2255n1.f9253b, c2255n1.f9260i)) - 1;
        C0002b c0002b = this.f9207H;
        c0002b.m94d(true);
        C0024x c0024x = (C0024x) c0002b.f11b.f9d;
        C0020t c0020t = C0020t.f40c;
        c0024x.m110h(c0020t);
        AbstractC0000a.m28o0(c0024x, 0, obj);
        AbstractC0000a.m26m0(c0024x, 0, iM4971m);
        if (c0024x.f54g == C0024x.m103a(c0024x, 1) && c0024x.f55h == C0024x.m103a(c0024x, 1)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if ((c0024x.f54g & 1) != 0) {
            sb.append(c0020t.mo97b(0));
            i7 = 1;
        } else {
            i7 = 0;
        }
        String string = sb.toString();
        StringBuilder sbM4897d = AbstractC2233g0.m4897d(string, "StringBuilder().apply(builderAction).toString()");
        if ((c0024x.f55h & 1) != 0) {
            if (i7 > 0) {
                sbM4897d.append(", ");
            }
            sbM4897d.append(c0020t.mo98c(0));
        } else {
            i8 = 0;
        }
        String string2 = sbM4897d.toString();
        AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string2);
        StringBuilder sb2 = new StringBuilder("Error while pushing ");
        sb2.append(c0020t);
        sb2.append(". Not all arguments were provided. Missing ");
        AbstractC2233g0.m4898e(sb2, i7, " int arguments (", string, ") and ");
        throw new IllegalStateException(AbstractC2233g0.m4896c(sb2, i8, " object arguments (", string2, ").").toString());
    }

    /* renamed from: N */
    public final int m4931N(int i7) {
        int i8;
        if (i7 >= 0) {
            int[] iArr = this.f9225n;
            return (iArr == null || (i8 = iArr[i7]) < 0) ? AbstractC2253n.m4969k(this.f9202C.f9253b, i7) : i8;
        }
        C1665l c1665l = this.f9226o;
        if (c1665l == null || c1665l.m3896b(i7) < 0) {
            return 0;
        }
        return c1665l.m3897c(i7);
    }

    /* renamed from: a */
    public final void m4932a() {
        m4934c();
        this.f9219h.f9358a.clear();
        this.f9222k.f2405b = 0;
        this.f9224m.f2405b = 0;
        this.f9229r.f2405b = 0;
        this.f9233v.f2405b = 0;
        this.f9231t = null;
        C2255n1 c2255n1 = this.f9202C;
        if (!c2255n1.f9257f) {
            c2255n1.m4987c();
        }
        C2267r1 c2267r1 = this.f9204E;
        if (!c2267r1.f9319u) {
            c2267r1.m5032e();
        }
        C0003c c0003c = this.f9209J;
        c0003c.f23b.m104b();
        c0003c.f22a.m104b();
        m4937f();
        this.f9211L = 0;
        this.f9234w = 0;
        this.f9210K = false;
        this.f9201B = false;
    }

    /* renamed from: b */
    public final boolean m4933b(Object obj) {
        if (AbstractC2326h.m5095a(m4948q(), obj)) {
            return false;
        }
        m4930M(obj);
        return true;
    }

    /* renamed from: c */
    public final void m4934c() {
        this.f9220i = null;
        this.f9221j = 0;
        this.f9223l = 0;
        this.f9211L = 0;
        C0002b c0002b = this.f9207H;
        c0002b.f12c = false;
        c0002b.f13d.f2405b = 0;
        c0002b.f15f = 0;
        this.f9200A.f9358a.clear();
        this.f9225n = null;
        this.f9226o = null;
    }

    /* renamed from: d */
    public final int m4935d(int i7, int i8, int i9) {
        int iHashCode;
        Object objM4986b;
        if (i7 == i8) {
            return i9;
        }
        C2255n1 c2255n1 = this.f9202C;
        int[] iArr = c2255n1.f9253b;
        if (AbstractC2253n.m4966h(iArr, i7)) {
            Object objM4993i = c2255n1.m4993i(iArr, i7);
            iHashCode = objM4993i != null ? objM4993i instanceof Enum ? ((Enum) objM4993i).ordinal() : objM4993i.hashCode() : 0;
        } else {
            int i10 = c2255n1.f9253b[i7 * 5];
            iHashCode = (i10 != 207 || (objM4986b = c2255n1.m4986b(iArr, i7)) == null || objM4986b.equals(C2244k.f9192a)) ? i10 : objM4986b.hashCode();
        }
        return iHashCode == 126665345 ? iHashCode : Integer.rotateLeft(m4935d(this.f9202C.f9253b[(i7 * 5) + 2], i8, i9), 3) ^ iHashCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6 A[ADDED_TO_REGION, LOOP:1: B:38:0x00a6->B:51:0x00df, LOOP_START, PHI: r0
  0x00a6: PHI (r0v6 int) = (r0v4 int), (r0v9 int) binds: [B:37:0x00a4, B:51:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e8  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m4936e(p187z.AbstractC2216a1 r15) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2250m.m4936e(z.a1):java.lang.Object");
    }

    /* renamed from: f */
    public final void m4937f() {
        AbstractC2253n.m4981w(this.f9204E.f9319u);
        C2258o1 c2258o1 = new C2258o1();
        this.f9203D = c2258o1;
        C2267r1 c2267r1M5000c = c2258o1.m5000c();
        c2267r1M5000c.m5032e();
        this.f9204E = c2267r1M5000c;
    }

    /* renamed from: g */
    public final void m4938g() {
        Trace.beginSection("Compose:Composer.dispose");
        try {
            this.f9200A.f9358a.clear();
            this.f9228q.clear();
            ((C0024x) this.f9216e.f9d).m104b();
            this.f9231t = null;
            this.f9212a.m879p();
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        p101m5.AbstractC1451q.m3548Z(r5, p187z.AbstractC2253n.f9249f);
        r10.f9221j = 0;
        r10.f9201B = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        m4921D();
        r1 = m4948q();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (r1 == r12) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r12 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        m4930M(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        r4 = r10.f9237z;
        r6 = p187z.AbstractC2253n.m4975q();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        r6.m1427b(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
    
        if (r12 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        m4918A(200, r0, null);
        p187z.AbstractC2253n.m4977s(r10, r12);
        m4941j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        if (r10.f9232u == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if (r1 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008d, code lost:
    
        if (r1.equals(p187z.C2244k.f9192a) != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008f, code lost:
    
        m4918A(200, r0, null);
        p193z5.AbstractC2334p.m5110d(2, r1);
        p187z.AbstractC2253n.m4977s(r10, (p186y5.InterfaceC2212e) r1);
        m4941j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009f, code lost:
    
        m4955y();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a2, code lost:
    
        r6.m1435j(r6.f2331e - 1);
        m4943l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ab, code lost:
    
        r10.f9201B = false;
        r5.clear();
        m4937f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b7, code lost:
    
        r6.m1435j(r6.f2331e - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bd, code lost:
    
        throw r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00be, code lost:
    
        r10.f9201B = false;
        r5.clear();
        m4932a();
        m4937f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c9, code lost:
    
        throw r11;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4939h(p010b0.C0409a r11, p049g0.C0838b r12) {
        /*
            r10 = this;
            z.r0 r0 = p187z.AbstractC2253n.f9244a
            boolean r1 = r10.f9201B
            r2 = 0
            if (r1 != 0) goto Lce
            java.lang.String r1 = "Compose:recompose"
            android.os.Trace.beginSection(r1)
            i0.g r1 = p065i0.AbstractC0992m.m2773j()     // Catch: java.lang.Throwable -> L46
            int r1 = r1.mo2754d()     // Catch: java.lang.Throwable -> L46
            r10.f9235x = r1     // Catch: java.lang.Throwable -> L46
            r10.f9231t = r2     // Catch: java.lang.Throwable -> L46
            int r1 = r11.f2314a     // Catch: java.lang.Throwable -> L46
            r3 = 0
            r4 = r3
        L1c:
            java.util.ArrayList r5 = r10.f9228q
            if (r4 >= r1) goto L4d
            java.lang.Object r6 = r11.f2315b     // Catch: java.lang.Throwable -> L46
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch: java.lang.Throwable -> L46
            r6 = r6[r4]     // Catch: java.lang.Throwable -> L46
            java.lang.String r7 = "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.IdentityArrayMap"
            p193z5.AbstractC2326h.m5097c(r7, r6)     // Catch: java.lang.Throwable -> L46
            java.lang.Object r7 = r11.f2316c     // Catch: java.lang.Throwable -> L46
            java.lang.Object[] r7 = (java.lang.Object[]) r7     // Catch: java.lang.Throwable -> L46
            r7 = r7[r4]     // Catch: java.lang.Throwable -> L46
            b0.d r7 = (p010b0.C0412d) r7     // Catch: java.lang.Throwable -> L46
            z.d1 r6 = (p187z.C2225d1) r6     // Catch: java.lang.Throwable -> L46
            z.c r8 = r6.f9105c     // Catch: java.lang.Throwable -> L46
            if (r8 == 0) goto L49
            int r8 = r8.f9092a     // Catch: java.lang.Throwable -> L46
            z.f0 r9 = new z.f0     // Catch: java.lang.Throwable -> L46
            r9.<init>(r6, r8, r7)     // Catch: java.lang.Throwable -> L46
            r5.add(r9)     // Catch: java.lang.Throwable -> L46
            int r4 = r4 + 1
            goto L1c
        L46:
            r11 = move-exception
            goto Lca
        L49:
            android.os.Trace.endSection()
            return
        L4d:
            androidx.compose.ui.platform.u r11 = p187z.AbstractC2253n.f9249f     // Catch: java.lang.Throwable -> L46
            p101m5.AbstractC1451q.m3548Z(r5, r11)     // Catch: java.lang.Throwable -> L46
            r10.f9221j = r3     // Catch: java.lang.Throwable -> L46
            r11 = 1
            r10.f9201B = r11     // Catch: java.lang.Throwable -> L46
            r10.m4921D()     // Catch: java.lang.Throwable -> L66
            java.lang.Object r1 = r10.m4948q()     // Catch: java.lang.Throwable -> L66
            if (r1 == r12) goto L68
            if (r12 == 0) goto L68
            r10.m4930M(r12)     // Catch: java.lang.Throwable -> L66
            goto L68
        L66:
            r11 = move-exception
            goto Lbe
        L68:
            i0.o r4 = r10.f9237z     // Catch: java.lang.Throwable -> L66
            b0.h r6 = p187z.AbstractC2253n.m4975q()     // Catch: java.lang.Throwable -> L66
            r6.m1427b(r4)     // Catch: java.lang.Throwable -> L7f
            r4 = 200(0xc8, float:2.8E-43)
            if (r12 == 0) goto L81
            r10.m4918A(r4, r0, r2)     // Catch: java.lang.Throwable -> L7f
            p187z.AbstractC2253n.m4977s(r10, r12)     // Catch: java.lang.Throwable -> L7f
            r10.m4941j()     // Catch: java.lang.Throwable -> L7f
            goto La2
        L7f:
            r12 = move-exception
            goto Lb7
        L81:
            boolean r12 = r10.f9232u     // Catch: java.lang.Throwable -> L7f
            if (r12 == 0) goto L9f
            if (r1 == 0) goto L9f
            z.m0 r12 = p187z.C2244k.f9192a     // Catch: java.lang.Throwable -> L7f
            boolean r12 = r1.equals(r12)     // Catch: java.lang.Throwable -> L7f
            if (r12 != 0) goto L9f
            r10.m4918A(r4, r0, r2)     // Catch: java.lang.Throwable -> L7f
            r12 = 2
            p193z5.AbstractC2334p.m5110d(r12, r1)     // Catch: java.lang.Throwable -> L7f
            y5.e r1 = (p186y5.InterfaceC2212e) r1     // Catch: java.lang.Throwable -> L7f
            p187z.AbstractC2253n.m4977s(r10, r1)     // Catch: java.lang.Throwable -> L7f
            r10.m4941j()     // Catch: java.lang.Throwable -> L7f
            goto La2
        L9f:
            r10.m4955y()     // Catch: java.lang.Throwable -> L7f
        La2:
            int r12 = r6.f2331e     // Catch: java.lang.Throwable -> L66
            int r12 = r12 - r11
            r6.m1435j(r12)     // Catch: java.lang.Throwable -> L66
            r10.m4943l()     // Catch: java.lang.Throwable -> L66
            r10.f9201B = r3     // Catch: java.lang.Throwable -> L46
            r5.clear()     // Catch: java.lang.Throwable -> L46
            r10.m4937f()     // Catch: java.lang.Throwable -> L46
            android.os.Trace.endSection()
            return
        Lb7:
            int r0 = r6.f2331e     // Catch: java.lang.Throwable -> L66
            int r0 = r0 - r11
            r6.m1435j(r0)     // Catch: java.lang.Throwable -> L66
            throw r12     // Catch: java.lang.Throwable -> L66
        Lbe:
            r10.f9201B = r3     // Catch: java.lang.Throwable -> L46
            r5.clear()     // Catch: java.lang.Throwable -> L46
            r10.m4932a()     // Catch: java.lang.Throwable -> L46
            r10.m4937f()     // Catch: java.lang.Throwable -> L46
            throw r11     // Catch: java.lang.Throwable -> L46
        Lca:
            android.os.Trace.endSection()
            throw r11
        Lce:
            java.lang.String r11 = "Reentrant composition is not supported"
            p187z.AbstractC2253n.m4974p(r11)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2250m.m4939h(b0.a, g0.b):void");
    }

    /* renamed from: i */
    public final void m4940i(int i7, int i8) {
        if (i7 <= 0 || i7 == i8) {
            return;
        }
        m4940i(this.f9202C.f9253b[(i7 * 5) + 2], i8);
        if (AbstractC2253n.m4967i(this.f9202C.f9253b, i7)) {
            this.f9207H.f17h.f9358a.add(this.f9202C.m4992h(i7));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0411  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4941j() {
        /*
            Method dump skipped, instructions count: 1770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2250m.m4941j():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087 A[EDGE_INSN: B:78:0x0087->B:31:0x0087 BREAK  A[LOOP:0: B:18:0x0041->B:30:0x0083], EDGE_INSN: B:79:0x0087->B:31:0x0087 BREAK  A[LOOP:0: B:18:0x0041->B:30:0x0083]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0168  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p187z.C2225d1 m4942k() {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2250m.m4942k():z.d1");
    }

    /* renamed from: l */
    public final void m4943l() {
        m4941j();
        m4941j();
        C0002b c0002b = this.f9207H;
        if (c0002b.f12c) {
            c0002b.m94d(false);
            c0002b.m94d(false);
            ((C0024x) c0002b.f11b.f9d).m109g(C0007g.f27c);
            c0002b.f12c = false;
        }
        c0002b.m92b();
        if (c0002b.f13d.f2405b != 0) {
            AbstractC2253n.m4974p("Missed recording an endGroup()");
            throw null;
        }
        if (!this.f9219h.f9358a.isEmpty()) {
            AbstractC2253n.m4974p("Start/end imbalance");
            throw null;
        }
        m4934c();
        this.f9202C.m4987c();
    }

    /* renamed from: m */
    public final void m4944m(boolean z6, C2284x0 c2284x0) {
        this.f9219h.f9358a.add(this.f9220i);
        this.f9220i = c2284x0;
        this.f9222k.m1505c(this.f9221j);
        if (z6) {
            this.f9221j = 0;
        }
        this.f9224m.m1505c(this.f9223l);
        this.f9223l = 0;
    }

    /* renamed from: n */
    public final C2225d1 m4945n() {
        if (this.f9234w != 0) {
            return null;
        }
        C2290z0 c2290z0 = this.f9200A;
        if (c2290z0.f9358a.isEmpty()) {
            return null;
        }
        return (C2225d1) c2290z0.f9358a.get(r0.size() - 1);
    }

    /* renamed from: o */
    public final boolean m4946o() {
        C2225d1 c2225d1M4945n;
        return (this.f9210K || this.f9232u || (c2225d1M4945n = m4945n()) == null || (c2225d1M4945n.f9103a & 8) != 0) ? false : true;
    }

    /* renamed from: p */
    public final void m4947p(ArrayList arrayList) {
        C0001a c0001a = this.f9217f;
        C0002b c0002b = this.f9207H;
        C0001a c0001a2 = c0002b.f11b;
        try {
            c0002b.f11b = c0001a;
            ((C0024x) c0001a.f9d).m109g(C0018r.f38c);
            if (arrayList.size() <= 0) {
                ((C0024x) c0002b.f11b.f9d).m109g(C0008h.f28c);
                c0002b.f15f = 0;
            } else {
                C1381d c1381d = (C1381d) arrayList.get(0);
                AbstractC2260p0 abstractC2260p0 = (AbstractC2260p0) c1381d.f6598c;
                abstractC2260p0.getClass();
                throw null;
            }
        } finally {
            c0002b.f11b = c0001a2;
        }
    }

    /* renamed from: q */
    public final Object m4948q() {
        return this.f9210K ? C2244k.f9192a : this.f9202C.m4991g();
    }

    /* renamed from: r */
    public final boolean m4949r(C0409a c0409a) {
        C0024x c0024x = (C0024x) this.f9216e.f9d;
        if (!c0024x.m106d()) {
            AbstractC2253n.m4974p("Expected applyChanges() to have been called");
            throw null;
        }
        if (c0409a.f2314a <= 0 && this.f9228q.isEmpty()) {
            return false;
        }
        m4939h(c0409a, null);
        return c0024x.m107e();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d2  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4950s() {
        /*
            Method dump skipped, instructions count: 632
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2250m.m4950s():void");
    }

    /* renamed from: t */
    public final void m4951t() {
        int i7;
        m4917x(this, this.f9202C.f9258g, false, 0);
        C0002b c0002b = this.f9207H;
        c0002b.m93c();
        c0002b.m94d(false);
        C0435j c0435j = c0002b.f13d;
        C2250m c2250m = c0002b.f10a;
        C2255n1 c2255n1 = c2250m.f9202C;
        if (c2255n1.f9254c > 0 && c0435j.m1503a(-2) != (i7 = c2255n1.f9260i)) {
            if (!c0002b.f12c && c0002b.f14e) {
                c0002b.m94d(false);
                ((C0024x) c0002b.f11b.f9d).m109g(C0010j.f30c);
                c0002b.f12c = true;
            }
            if (i7 > 0) {
                C2220c c2220cM4985a = c2255n1.m4985a(i7);
                c0435j.m1505c(i7);
                c0002b.m94d(false);
                C0024x c0024x = (C0024x) c0002b.f11b.f9d;
                C0009i c0009i = C0009i.f29c;
                int i8 = c0009i.f43b;
                c0024x.m110h(c0009i);
                AbstractC0000a.m28o0(c0024x, 0, c2220cM4985a);
                int i9 = c0024x.f54g;
                int i10 = c0009i.f42a;
                if (i9 != C0024x.m103a(c0024x, i10) || c0024x.f55h != C0024x.m103a(c0024x, i8)) {
                    StringBuilder sb = new StringBuilder();
                    int i11 = 0;
                    for (int i12 = 0; i12 < i10; i12++) {
                        if (((1 << i12) & c0024x.f54g) != 0) {
                            if (i11 > 0) {
                                sb.append(", ");
                            }
                            sb.append(c0009i.mo97b(i12));
                            i11++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbM4897d = AbstractC2233g0.m4897d(string, "StringBuilder().apply(builderAction).toString()");
                    int i13 = 0;
                    for (int i14 = 0; i14 < i8; i14++) {
                        if (((1 << i14) & c0024x.f55h) != 0) {
                            if (i11 > 0) {
                                sbM4897d.append(", ");
                            }
                            sbM4897d.append(c0009i.mo98c(i14));
                            i13++;
                        }
                    }
                    String string2 = sbM4897d.toString();
                    AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string2);
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(c0009i);
                    sb2.append(". Not all arguments were provided. Missing ");
                    AbstractC2233g0.m4898e(sb2, i11, " int arguments (", string, ") and ");
                    throw new IllegalStateException(AbstractC2233g0.m4896c(sb2, i13, " object arguments (", string2, ").").toString());
                }
                c0002b.f12c = true;
            }
        }
        ((C0024x) c0002b.f11b.f9d).m109g(C0016p.f36c);
        int i15 = c0002b.f15f;
        C2255n1 c2255n12 = c2250m.f9202C;
        c0002b.f15f = c2255n12.f9253b[(c2255n12.f9258g * 5) + 3] + i15;
    }

    /* renamed from: u */
    public final void m4952u(InterfaceC2287y0 interfaceC2287y0) {
        C0001a c0001a = this.f9231t;
        if (c0001a == null) {
            c0001a = new C0001a(3);
            this.f9231t = c0001a;
        }
        ((SparseArray) c0001a.f9d).put(this.f9202C.f9258g, interfaceC2287y0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4953v(int r8, int r9, int r10) {
        /*
            r7 = this;
            z.n1 r0 = r7.f9202C
            if (r8 != r9) goto L5
            goto L22
        L5:
            if (r8 == r10) goto L70
            if (r9 != r10) goto Lb
            goto L70
        Lb:
            int[] r1 = r0.f9253b
            int[] r2 = r0.f9253b
            int r3 = r8 * 5
            int r3 = r3 + 2
            r3 = r1[r3]
            if (r3 != r9) goto L1a
            r10 = r9
            goto L70
        L1a:
            int r4 = r9 * 5
            int r4 = r4 + 2
            r4 = r1[r4]
            if (r4 != r8) goto L24
        L22:
            r10 = r8
            goto L70
        L24:
            if (r3 != r4) goto L28
            r10 = r3
            goto L70
        L28:
            r3 = 0
            r4 = r8
            r5 = r3
        L2b:
            if (r4 <= 0) goto L36
            if (r4 == r10) goto L36
            int r4 = p187z.AbstractC2253n.m4970l(r2, r4)
            int r5 = r5 + 1
            goto L2b
        L36:
            r4 = r9
            r6 = r3
        L38:
            if (r4 <= 0) goto L43
            if (r4 == r10) goto L43
            int r4 = p187z.AbstractC2253n.m4970l(r2, r4)
            int r6 = r6 + 1
            goto L38
        L43:
            int r10 = r5 - r6
            r4 = r8
            r2 = r3
        L47:
            if (r2 >= r10) goto L52
            int r4 = r4 * 5
            int r4 = r4 + 2
            r4 = r1[r4]
            int r2 = r2 + 1
            goto L47
        L52:
            int r6 = r6 - r5
            r10 = r9
        L54:
            if (r3 >= r6) goto L5f
            int r10 = r10 * 5
            int r10 = r10 + 2
            r10 = r1[r10]
            int r3 = r3 + 1
            goto L54
        L5f:
            r2 = r10
            r10 = r4
        L61:
            if (r10 == r2) goto L70
            int r10 = r10 * 5
            int r10 = r10 + 2
            r10 = r1[r10]
            int r2 = r2 * 5
            int r2 = r2 + 2
            r2 = r1[r2]
            goto L61
        L70:
            if (r8 <= 0) goto L8a
            if (r8 == r10) goto L8a
            int[] r1 = r0.f9253b
            boolean r1 = p187z.AbstractC2253n.m4967i(r1, r8)
            if (r1 == 0) goto L81
            a0.b r1 = r7.f9207H
            r1.m91a()
        L81:
            int[] r1 = r0.f9253b
            int r8 = r8 * 5
            int r8 = r8 + 2
            r8 = r1[r8]
            goto L70
        L8a:
            r7.m4940i(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2250m.m4953v(int, int, int):void");
    }

    /* renamed from: w */
    public final Object m4954w() {
        if (this.f9210K) {
            return C2244k.f9192a;
        }
        Object objM4991g = this.f9202C.m4991g();
        return objM4991g instanceof C2246k1 ? ((C2246k1) objM4991g).f9196a : objM4991g;
    }

    /* renamed from: y */
    public final void m4955y() {
        if (this.f9228q.isEmpty()) {
            this.f9223l = this.f9202C.m4995k() + this.f9223l;
            return;
        }
        C2255n1 c2255n1 = this.f9202C;
        int i7 = c2255n1.f9258g;
        int[] iArr = c2255n1.f9253b;
        int i8 = c2255n1.f9259h;
        int i9 = i7 < i8 ? iArr[i7 * 5] : 0;
        Object objM4993i = i7 < i8 ? c2255n1.m4993i(iArr, i7) : null;
        Object objM4989e = c2255n1.m4989e();
        m4923F(i9, objM4993i, objM4989e);
        m4919B(null, AbstractC2253n.m4967i(iArr, c2255n1.f9258g));
        m4950s();
        c2255n1.m4988d();
        m4924G(i9, objM4993i, objM4989e);
    }

    /* renamed from: z */
    public final void m4956z() {
        if (this.f9223l != 0) {
            AbstractC2253n.m4974p("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        C2225d1 c2225d1M4945n = m4945n();
        if (c2225d1M4945n != null) {
            c2225d1M4945n.f9103a |= 16;
        }
        if (!this.f9228q.isEmpty()) {
            m4950s();
            return;
        }
        C2255n1 c2255n1 = this.f9202C;
        int i7 = c2255n1.f9260i;
        this.f9223l = i7 >= 0 ? AbstractC2253n.m4969k(c2255n1.f9253b, i7) : 0;
        this.f9202C.m4996l();
    }
}
