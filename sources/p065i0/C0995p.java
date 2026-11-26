package p065i0;

import androidx.compose.p008ui.platform.C0172p0;
import java.util.HashMap;
import p001a0.C0001a;
import p010b0.C0416h;
import p048g.AbstractC0836a;
import p101m5.AbstractC1444j;
import p126q.AbstractC1671r;
import p126q.C1667n;
import p126q.C1668o;
import p126q.C1669p;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p187z.AbstractC2253n;
import p187z.C2283x;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.p */
/* loaded from: classes.dex */
public final class C0995p {

    /* renamed from: a */
    public final InterfaceC2210c f5577a;

    /* renamed from: b */
    public Object f5578b;

    /* renamed from: c */
    public C1667n f5579c;

    /* renamed from: j */
    public int f5586j;

    /* renamed from: d */
    public int f5580d = -1;

    /* renamed from: e */
    public final C0001a f5581e = new C0001a(4);

    /* renamed from: f */
    public final C1668o f5582f = new C1668o();

    /* renamed from: g */
    public final C1669p f5583g = new C1669p();

    /* renamed from: h */
    public final C0416h f5584h = new C0416h(new C2283x[16]);

    /* renamed from: i */
    public final C0994o f5585i = new C0994o(0, this);

    /* renamed from: k */
    public final C0001a f5587k = new C0001a(4);

    /* renamed from: l */
    public final HashMap f5588l = new HashMap();

    public C0995p(InterfaceC2210c interfaceC2210c) {
        this.f5577a = interfaceC2210c;
    }

    /* renamed from: a */
    public final void m2786a() {
        long j7;
        long j8;
        C1669p c1669p = this.f5583g;
        Object[] objArr = c1669p.f7225b;
        long[] jArr = c1669p.f7224a;
        int length = jArr.length - 2;
        long j9 = 255;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j10 = jArr[i7];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j10 & j9) < 128) {
                            j8 = j9;
                            this.f5577a.invoke(objArr[(i7 << 3) + i9]);
                        } else {
                            j8 = j9;
                        }
                        j10 >>= 8;
                        i9++;
                        j9 = j8;
                    }
                    j7 = j9;
                    if (i8 != 8) {
                        break;
                    }
                } else {
                    j7 = j9;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                j9 = j7;
            }
        } else {
            j7 = 255;
        }
        c1669p.f7227d = 0;
        long[] jArr2 = c1669p.f7224a;
        if (jArr2 != AbstractC1671r.f7230a) {
            AbstractC1444j.m3477c0(jArr2);
            long[] jArr3 = c1669p.f7224a;
            int i10 = c1669p.f7226c;
            int i11 = i10 >> 3;
            long j11 = j7 << ((i10 & 7) << 3);
            jArr3[i11] = (jArr3[i11] & (~j11)) | j11;
        }
        AbstractC1444j.m3476b0(c1669p.f7225b, 0, c1669p.f7226c);
        c1669p.f7228e = AbstractC1671r.m3928a(c1669p.f7226c) - c1669p.f7227d;
    }

    /* renamed from: b */
    public final void m2787b(Object obj, C0172p0 c0172p0, InterfaceC2208a interfaceC2208a) {
        boolean z6;
        int i7;
        int i8;
        Object obj2 = this.f5578b;
        C1667n c1667n = this.f5579c;
        int i9 = this.f5580d;
        this.f5578b = obj;
        this.f5579c = (C1667n) this.f5582f.m3914e(obj);
        if (this.f5580d == -1) {
            this.f5580d = AbstractC0992m.m2773j().mo2754d();
        }
        C0994o c0994o = this.f5585i;
        C0416h c0416hM4975q = AbstractC2253n.m4975q();
        boolean z7 = true;
        try {
            c0416hM4975q.m1427b(c0994o);
            AbstractC0836a.m2474U(c0172p0, interfaceC2208a);
            c0416hM4975q.m1435j(c0416hM4975q.f2331e - 1);
            Object obj3 = this.f5578b;
            AbstractC2326h.m5096b(obj3);
            int i10 = this.f5580d;
            C1667n c1667n2 = this.f5579c;
            if (c1667n2 != null) {
                long[] jArr = c1667n2.f7212a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j7 = jArr[i11];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8;
                            int i13 = 8 - ((~(i11 - length)) >>> 31);
                            z6 = z7;
                            int i14 = 0;
                            while (i14 < i13) {
                                if ((j7 & 255) < 128) {
                                    int i15 = (i11 << 3) + i14;
                                    i8 = i12;
                                    Object obj4 = c1667n2.f7213b[i15];
                                    i7 = i14;
                                    boolean z8 = c1667n2.f7214c[i15] != i10 ? z6 : false;
                                    if (z8) {
                                        m2790e(obj3, obj4);
                                    }
                                    if (z8) {
                                        c1667n2.m3908e(i15);
                                    }
                                } else {
                                    i7 = i14;
                                    i8 = i12;
                                }
                                j7 >>= i8;
                                i14 = i7 + 1;
                                i12 = i8;
                            }
                            if (i13 != i12) {
                                break;
                            }
                        } else {
                            z6 = z7;
                        }
                        if (i11 == length) {
                            break;
                        }
                        i11++;
                        z7 = z6;
                    }
                }
            }
            this.f5578b = obj2;
            this.f5579c = c1667n;
            this.f5580d = i9;
        } catch (Throwable th) {
            c0416hM4975q.m1435j(c0416hM4975q.f2331e - 1);
            throw th;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: c */
    public final boolean m2788c(java.util.Set r40) {
        /*
            Method dump skipped, instructions count: 1436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p065i0.C0995p.m2788c(java.util.Set):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2789d(java.lang.Object r21, int r22, java.lang.Object r23, p126q.C1667n r24) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r24
            int r4 = r0.f5586j
            if (r4 <= 0) goto Le
            goto La1
        Le:
            int r4 = r3.m3905b(r1)
            if (r4 >= 0) goto L17
            int r4 = ~r4
            r6 = -1
            goto L1b
        L17:
            int[] r6 = r3.f7214c
            r6 = r6[r4]
        L1b:
            java.lang.Object[] r7 = r3.f7213b
            r7[r4] = r1
            int[] r3 = r3.f7214c
            r3[r4] = r2
            boolean r3 = r1 instanceof p187z.C2283x
            r4 = 2
            if (r3 == 0) goto L8d
            if (r6 == r2) goto L8d
            r2 = r1
            z.x r2 = (p187z.C2283x) r2
            z.v r2 = r2.m5059h()
            java.util.HashMap r3 = r0.f5588l
            java.lang.Object r7 = r2.f9332f
            r3.put(r1, r7)
            q.n r2 = r2.f9331e
            a0.a r3 = r0.f5587k
            r3.m90r(r1)
            java.lang.Object[] r7 = r2.f7213b
            long[] r2 = r2.f7212a
            int r8 = r2.length
            int r8 = r8 - r4
            if (r8 < 0) goto L8d
            r10 = 0
        L48:
            r11 = r2[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L88
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L62:
            if (r15 >= r13) goto L86
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L82
            int r16 = r10 << 3
            int r16 = r16 + r15
            r16 = r7[r16]
            r9 = r16
            i0.r r9 = (p065i0.AbstractC0997r) r9
            boolean r5 = r9 instanceof p065i0.AbstractC0997r
            if (r5 == 0) goto L7f
            r9.m2797f(r4)
        L7f:
            r3.m87o(r9, r1)
        L82:
            long r11 = r11 >> r14
            int r15 = r15 + 1
            goto L62
        L86:
            if (r13 != r14) goto L8d
        L88:
            if (r10 == r8) goto L8d
            int r10 = r10 + 1
            goto L48
        L8d:
            r2 = -1
            if (r6 != r2) goto La1
            boolean r2 = r1 instanceof p065i0.AbstractC0997r
            if (r2 == 0) goto L9a
            r2 = r1
            i0.r r2 = (p065i0.AbstractC0997r) r2
            r2.m2797f(r4)
        L9a:
            a0.a r2 = r0.f5581e
            r3 = r23
            r2.m87o(r1, r3)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p065i0.C0995p.m2789d(java.lang.Object, int, java.lang.Object, q.n):void");
    }

    /* renamed from: e */
    public final void m2790e(Object obj, Object obj2) {
        C0001a c0001a = this.f5581e;
        c0001a.m89q(obj2, obj);
        if (!(obj2 instanceof C2283x) || ((C1668o) c0001a.f9d).m3911b(obj2)) {
            return;
        }
        this.f5587k.m90r(obj2);
        this.f5588l.remove(obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2791f() {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p065i0.C0995p.m2791f():void");
    }
}
