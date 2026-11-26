package p011b1;

import java.util.HashSet;
import okhttp3.internal.http2.Http2;
import p002a1.InterfaceC0027c;
import p010b0.C0416h;
import p081k0.AbstractC1173c;
import p096m0.C1424d;
import p104n0.C1493g;
import p156u0.C1972c;
import p181y0.C2177a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.i0 */
/* loaded from: classes.dex */
public final class C0434i0 {

    /* renamed from: a */
    public final C0453s f2396a;

    /* renamed from: b */
    public final C0433i f2397b;

    /* renamed from: c */
    public AbstractC0446o0 f2398c;

    /* renamed from: d */
    public final C0464x0 f2399d;

    /* renamed from: e */
    public AbstractC1173c f2400e;

    /* renamed from: f */
    public C0416h f2401f;

    /* renamed from: g */
    public C0416h f2402g;

    /* renamed from: h */
    public C0432h0 f2403h;

    public C0434i0(C0453s c0453s) {
        this.f2396a = c0453s;
        C0433i c0433i = new C0433i(c0453s);
        this.f2397b = c0433i;
        this.f2398c = c0433i;
        C0464x0 c0464x0 = c0433i.f2394F;
        this.f2399d = c0464x0;
        this.f2400e = c0464x0;
    }

    /* renamed from: a */
    public static final void m1497a(C0434i0 c0434i0, AbstractC1173c abstractC1173c, AbstractC0446o0 abstractC0446o0) {
        for (AbstractC1173c abstractC1173c2 = abstractC1173c.f6082f; abstractC1173c2 != null; abstractC1173c2 = abstractC1173c2.f6082f) {
            if (abstractC1173c2 == AbstractC0438k0.f2407a) {
                C0453s c0453sM1566m = c0434i0.f2396a.m1566m();
                abstractC0446o0.f2448m = c0453sM1566m != null ? c0453sM1566m.f2497w.f2397b : null;
                c0434i0.f2398c = abstractC0446o0;
                return;
            } else {
                if ((abstractC1173c2.f6080d & 2) != 0) {
                    return;
                }
                abstractC1173c2.f6085i = abstractC0446o0;
            }
        }
    }

    /* renamed from: b */
    public static AbstractC1173c m1498b(AbstractC0430g0 abstractC0430g0, AbstractC1173c abstractC1173c) {
        AbstractC1173c abstractC1173cMo274d;
        if (abstractC0430g0 instanceof AbstractC0430g0) {
            abstractC1173cMo274d = abstractC0430g0.mo274d();
            int i7 = abstractC1173cMo274d.f6080d;
            if (i7 == 0) {
                i7 = abstractC1173cMo274d instanceof C0419b ? 3 : 1;
                if (abstractC1173cMo274d instanceof C0419b) {
                    i7 |= 4;
                }
                if (abstractC1173cMo274d instanceof InterfaceC0462w0) {
                    i7 |= 8;
                }
                if (abstractC1173cMo274d instanceof C0419b) {
                    i7 |= 16;
                }
                if (abstractC1173cMo274d instanceof InterfaceC0027c) {
                    i7 |= 32;
                }
                if (abstractC1173cMo274d instanceof C0419b) {
                    i7 |= 64;
                }
                if (abstractC1173cMo274d instanceof C0419b) {
                    i7 |= 128;
                }
                if (abstractC1173cMo274d instanceof C0419b) {
                    i7 |= 256;
                }
                if (abstractC1173cMo274d instanceof C1493g) {
                    i7 |= 1024;
                }
                if (abstractC1173cMo274d instanceof C0419b) {
                    i7 |= 2048;
                }
                if (abstractC1173cMo274d instanceof C0419b) {
                    i7 |= 4096;
                }
                if (abstractC1173cMo274d instanceof C1972c) {
                    i7 |= 8192;
                }
                if (abstractC1173cMo274d instanceof C2177a) {
                    i7 |= Http2.INITIAL_MAX_FRAME_SIZE;
                }
                if (abstractC1173cMo274d instanceof C1493g) {
                    i7 |= 32768;
                }
                if (abstractC1173cMo274d instanceof C1424d) {
                    i7 |= 262144;
                }
            }
            abstractC1173cMo274d.f6080d = i7;
        } else {
            C0419b c0419b = new C0419b();
            c0419b.f6080d = 1;
            c0419b.f2349o = abstractC0430g0;
            new HashSet();
            abstractC1173cMo274d = c0419b;
        }
        if (abstractC1173cMo274d.f6090n) {
            throw new IllegalStateException("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        abstractC1173cMo274d.f6086j = true;
        AbstractC1173c abstractC1173c2 = abstractC1173c.f6083g;
        if (abstractC1173c2 != null) {
            abstractC1173c2.f6082f = abstractC1173cMo274d;
            abstractC1173cMo274d.f6083g = abstractC1173c2;
        }
        abstractC1173c.f6083g = abstractC1173cMo274d;
        abstractC1173cMo274d.f6082f = abstractC1173c;
        return abstractC1173cMo274d;
    }

    /* renamed from: c */
    public static AbstractC1173c m1499c(AbstractC1173c abstractC1173c) {
        boolean z6 = abstractC1173c.f6090n;
        if (z6) {
            if (!z6) {
                throw new IllegalStateException("autoInvalidateRemovedNode called on unattached node");
            }
            AbstractC0459v.m1598f(abstractC1173c, abstractC1173c.f6080d, 2);
            abstractC1173c.m3063j();
            abstractC1173c.m3060d();
        }
        AbstractC1173c abstractC1173c2 = abstractC1173c.f6083g;
        AbstractC1173c abstractC1173c3 = abstractC1173c.f6082f;
        if (abstractC1173c2 != null) {
            abstractC1173c2.f6082f = abstractC1173c3;
            abstractC1173c.f6083g = null;
        }
        if (abstractC1173c3 != null) {
            abstractC1173c3.f6083g = abstractC1173c2;
            abstractC1173c.f6082f = null;
        }
        AbstractC2326h.m5096b(abstractC1173c3);
        return abstractC1173c3;
    }

    /* renamed from: f */
    public static void m1500f(AbstractC0430g0 abstractC0430g0, AbstractC0430g0 abstractC0430g02, AbstractC1173c abstractC1173c) {
        if ((abstractC0430g0 instanceof AbstractC0430g0) && (abstractC0430g02 instanceof AbstractC0430g0)) {
            C0436j0 c0436j0 = AbstractC0438k0.f2407a;
            AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe", abstractC1173c);
            abstractC0430g02.mo275e(abstractC1173c);
            if (abstractC1173c.f6090n) {
                AbstractC0459v.m1599g(abstractC1173c);
                return;
            } else {
                abstractC1173c.f6087k = true;
                return;
            }
        }
        if (!(abstractC1173c instanceof C0419b)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        C0419b c0419b = (C0419b) abstractC1173c;
        if (c0419b.f6090n) {
            c0419b.m1453l();
        }
        c0419b.f2349o = abstractC0430g02;
        c0419b.f6080d = 1;
        if (c0419b.f6090n) {
            c0419b.m1452k(false);
        }
        if (abstractC1173c.f6090n) {
            AbstractC0459v.m1599g(abstractC1173c);
        } else {
            abstractC1173c.f6087k = true;
        }
    }

    /* renamed from: d */
    public final boolean m1501d(int i7) {
        return (i7 & this.f2400e.f6081e) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x021a, code lost:
    
        r13 = r28 + 2;
        r11 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0220, code lost:
    
        r3 = r3 + 1;
        r12 = r20;
        r11 = r21;
        r13 = r26;
        r14 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013d, code lost:
    
        r26 = r13;
        r29 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0143, code lost:
    
        if ((r19 % 2) != 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0145, code lost:
    
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0147, code lost:
    
        r11 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0149, code lost:
    
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014a, code lost:
    
        if (r13 > r3) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014c, code lost:
    
        if (r13 == r12) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014e, code lost:
    
        if (r13 == r3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0150, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x015e, code lost:
    
        if (r20[(r13 + 1) + r17] >= r20[(r13 - 1) + r17]) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0161, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0163, code lost:
    
        r11 = r20[(r13 - 1) + r17];
        r14 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x016c, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x016e, code lost:
    
        r11 = r20[(r13 + 1) + r17];
        r14 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0175, code lost:
    
        r22 = r10 - ((r6 - r14) - r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x017b, code lost:
    
        if (r3 == 0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x017d, code lost:
    
        if (r14 == r11) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0180, code lost:
    
        r25 = r22 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0183, code lost:
    
        r25 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0185, code lost:
    
        r22 = r11;
        r11 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018b, code lost:
    
        if (r14 <= r7) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x018d, code lost:
    
        if (r11 <= r15) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x018f, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x019b, code lost:
    
        if (r0.m1491a(r14 - 1, r27 - 1) == false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x019d, code lost:
    
        r14 = r14 - 1;
        r11 = r27 - 1;
        r13 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a4, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a8, code lost:
    
        r20[r17 + r28] = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ac, code lost:
    
        if (r24 == 0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ae, code lost:
    
        r11 = r19 - r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01b0, code lost:
    
        if (r11 < r12) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01b2, code lost:
    
        if (r11 > r3) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01b8, code lost:
    
        if (r16[r17 + r11] < r14) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ba, code lost:
    
        r26[r33] = r14;
        r11 = 1;
        r26[1] = r27;
        r26[r32] = r22;
        r26[3] = r25;
        r26[4] = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0133  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1502e(int r32, p010b0.C0416h r33, p010b0.C0416h r34, p081k0.AbstractC1173c r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 841
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p011b1.C0434i0.m1502e(int, b0.h, b0.h, k0.c, boolean):void");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        AbstractC1173c abstractC1173c = this.f2400e;
        C0464x0 c0464x0 = this.f2399d;
        if (abstractC1173c == c0464x0) {
            sb.append("]");
        } else {
            while (true) {
                if (abstractC1173c == null || abstractC1173c == c0464x0) {
                    break;
                }
                sb.append(String.valueOf(abstractC1173c));
                if (abstractC1173c.f6083g == c0464x0) {
                    sb.append("]");
                    break;
                }
                sb.append(",");
                abstractC1173c = abstractC1173c.f6083g;
            }
        }
        String string = sb.toString();
        AbstractC2326h.m5098d("StringBuilder().apply(builderAction).toString()", string);
        return string;
    }
}
