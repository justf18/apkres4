package p101m5;

import android.content.Context;
import android.view.View;
import androidx.compose.p008ui.platform.C0140h0;
import androidx.fragment.app.C0277p;
import com.sekolah.cbt.R;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p010b0.C0416h;
import p011b1.AbstractC0446o0;
import p011b1.AbstractC0459v;
import p011b1.C0419b;
import p011b1.C0434i0;
import p011b1.C0440l0;
import p011b1.C0448p0;
import p011b1.C0453s;
import p011b1.InterfaceC0454s0;
import p048g.AbstractC0836a;
import p071i6.AbstractC1019a;
import p071i6.AbstractC1074v;
import p071i6.C1052l;
import p081k0.AbstractC1173c;
import p093l5.C1386i;
import p096m0.C1423c;
import p104n0.C1491e;
import p104n0.C1493g;
import p104n0.C1495i;
import p104n0.EnumC1492f;
import p107n3.InterfaceC1503f;
import p110n6.AbstractC1507a;
import p110n6.C1525s;
import p112o0.AbstractC1533a;
import p112o0.AbstractC1538f;
import p112o0.C1535c;
import p112o0.C1536d;
import p112o0.C1537e;
import p121p1.AbstractC1589f;
import p121p1.AbstractC1590g;
import p121p1.AbstractC1591h;
import p121p1.AbstractC1593j;
import p121p1.C1584a;
import p121p1.C1587d;
import p121p1.C1595l;
import p128q1.AbstractC1693b;
import p128q1.InterfaceC1692a;
import p132q5.EnumC1729a;
import p139r5.AbstractC1795a;
import p179x4.AbstractC2167e;
import p186y5.InterfaceC2212e;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2334p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m5.k */
/* loaded from: classes.dex */
public abstract class AbstractC1445k {
    /* renamed from: A */
    public static final boolean m3482A(C1493g c1493g) {
        C0453s c0453s;
        AbstractC0446o0 abstractC0446o0;
        C0453s c0453s2;
        AbstractC0446o0 abstractC0446o02 = c1493g.f6085i;
        return (abstractC0446o02 == null || (c0453s = abstractC0446o02.f2446k) == null || !c0453s.m1578y() || (abstractC0446o0 = c1493g.f6085i) == null || (c0453s2 = abstractC0446o0.f2446k) == null || !c0453s2.m1577x()) ? false : true;
    }

    /* renamed from: B */
    public static final boolean m3483B(C1537e c1537e) {
        long j7 = c1537e.f6916e;
        long j8 = c1537e.f6919h;
        long j9 = c1537e.f6918g;
        long j10 = c1537e.f6917f;
        float fM3655b = AbstractC1533a.m3655b(j7);
        long j11 = c1537e.f6916e;
        return fM3655b == AbstractC1533a.m3656c(j11) && AbstractC1533a.m3655b(j11) == AbstractC1533a.m3655b(j10) && AbstractC1533a.m3655b(j11) == AbstractC1533a.m3656c(j10) && AbstractC1533a.m3655b(j11) == AbstractC1533a.m3655b(j9) && AbstractC1533a.m3655b(j11) == AbstractC1533a.m3656c(j9) && AbstractC1533a.m3655b(j11) == AbstractC1533a.m3655b(j8) && AbstractC1533a.m3655b(j11) == AbstractC1533a.m3656c(j8);
    }

    /* renamed from: C */
    public static List m3484C(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        AbstractC2326h.m5098d("singletonList(...)", listSingletonList);
        return listSingletonList;
    }

    /* renamed from: D */
    public static final int m3485D(C1493g c1493g) {
        int iOrdinal = c1493g.m3587m().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C1493g c1493gM3523v = m3523v(c1493g);
                if (c1493gM3523v == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                int iM3485D = m3485D(c1493gM3523v);
                if (iM3485D == 1) {
                    iM3485D = 0;
                }
                if (iM3485D != 0) {
                    return iM3485D;
                }
                if (!c1493g.f6809o) {
                    c1493g.f6809o = true;
                    try {
                        c1493g.m3585k().f6801j.getClass();
                        C1491e c1491e = C1491e.f6802b;
                        return 1;
                    } finally {
                        c1493g.f6809o = false;
                    }
                }
            } else {
                if (iOrdinal == 2) {
                    return 2;
                }
                if (iOrdinal != 3) {
                    throw new C0277p();
                }
            }
        }
        return 1;
    }

    /* renamed from: E */
    public static final void m3486E(C1493g c1493g) {
        if (c1493g.f6810p) {
            return;
        }
        c1493g.f6810p = true;
        try {
            c1493g.m3585k().f6800i.getClass();
            C1491e c1491e = C1491e.f6802b;
        } finally {
            c1493g.f6810p = false;
        }
    }

    /* renamed from: F */
    public static final int m3487F(C1493g c1493g) {
        AbstractC1173c abstractC1173c;
        C0434i0 c0434i0;
        int iOrdinal = c1493g.m3587m().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C1493g c1493gM3523v = m3523v(c1493g);
                if (c1493gM3523v != null) {
                    return m3485D(c1493gM3523v);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0277p();
                }
                AbstractC1173c abstractC1173c2 = c1493g.f6079c;
                if (!abstractC1173c2.f6090n) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                AbstractC1173c abstractC1173c3 = abstractC1173c2.f6082f;
                C0453s c0453sM1606o = AbstractC0459v.m1606o(c1493g);
                loop0: while (true) {
                    abstractC1173c = null;
                    if (c0453sM1606o == null) {
                        break;
                    }
                    if ((c0453sM1606o.f2497w.f2400e.f6081e & 1024) != 0) {
                        while (abstractC1173c3 != null) {
                            if ((abstractC1173c3.f6080d & 1024) != 0) {
                                for (AbstractC1173c abstractC1173c4 = abstractC1173c3; abstractC1173c4 != null; abstractC1173c4 = null) {
                                    if (abstractC1173c4 instanceof C1493g) {
                                        abstractC1173c = abstractC1173c4;
                                        break loop0;
                                    }
                                }
                            }
                            abstractC1173c3 = abstractC1173c3.f6082f;
                        }
                    }
                    c0453sM1606o = c0453sM1606o.m1566m();
                    abstractC1173c3 = (c0453sM1606o == null || (c0434i0 = c0453sM1606o.f2497w) == null) ? null : c0434i0.f2399d;
                }
                C1493g c1493g2 = (C1493g) abstractC1173c;
                if (c1493g2 != null) {
                    int iOrdinal2 = c1493g2.m3587m().ordinal();
                    if (iOrdinal2 == 0) {
                        m3486E(c1493g2);
                        return 1;
                    }
                    if (iOrdinal2 == 1) {
                        return m3487F(c1493g2);
                    }
                    if (iOrdinal2 == 2) {
                        return 2;
                    }
                    if (iOrdinal2 != 3) {
                        throw new C0277p();
                    }
                    int iM3487F = m3487F(c1493g2);
                    if (iM3487F == 1) {
                        iM3487F = 0;
                    }
                    if (iM3487F != 0) {
                        return iM3487F;
                    }
                    m3486E(c1493g2);
                    return 1;
                }
            }
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m3488G(p104n0.C1493g r7) {
        /*
            n0.f r0 = r7.m3587m()
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == 0) goto La9
            r2 = 0
            if (r0 == r1) goto L98
            r3 = 2
            if (r0 == r3) goto La9
            r3 = 3
            if (r0 != r3) goto L92
            k0.c r0 = r7.f6079c
            boolean r3 = r0.f6090n
            if (r3 == 0) goto L8a
            k0.c r0 = r0.f6082f
            b1.s r3 = p011b1.AbstractC0459v.m1606o(r7)
        L20:
            r4 = 0
            if (r3 == 0) goto L52
            b1.i0 r5 = r3.f2497w
            k0.c r5 = r5.f2400e
            int r5 = r5.f6081e
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L43
        L2d:
            if (r0 == 0) goto L43
            int r5 = r0.f6080d
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L40
            r5 = r0
        L36:
            if (r5 == 0) goto L40
            boolean r6 = r5 instanceof p104n0.C1493g
            if (r6 == 0) goto L3e
            r4 = r5
            goto L52
        L3e:
            r5 = r4
            goto L36
        L40:
            k0.c r0 = r0.f6082f
            goto L2d
        L43:
            b1.s r3 = r3.m1566m()
            if (r3 == 0) goto L50
            b1.i0 r0 = r3.f2497w
            if (r0 == 0) goto L50
            b1.x0 r0 = r0.f2399d
            goto L20
        L50:
            r0 = r4
            goto L20
        L52:
            n0.g r4 = (p104n0.C1493g) r4
            if (r4 == 0) goto L6a
            n0.f r0 = r4.m3587m()
            boolean r1 = m3491J(r4, r7)
            if (r1 == 0) goto La9
            n0.f r2 = r4.m3587m()
            if (r0 == r2) goto La9
            m3490I(r4)
            goto La9
        L6a:
            b1.o0 r0 = r7.f6085i
            if (r0 == 0) goto L82
            b1.s r0 = r0.f2446k
            if (r0 == 0) goto L82
            b1.s0 r0 = r0.f2485k
            if (r0 == 0) goto L82
            boolean r0 = r0.requestFocus()
            if (r0 == 0) goto L80
            m3525x(r7)
            goto La9
        L80:
            r1 = r2
            goto La9
        L82:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Owner not initialized."
            r7.<init>(r0)
            throw r7
        L8a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            r7.<init>(r0)
            throw r7
        L92:
            androidx.fragment.app.p r7 = new androidx.fragment.app.p
            r7.<init>()
            throw r7
        L98:
            n0.g r0 = m3523v(r7)
            if (r0 == 0) goto La3
            boolean r0 = m3516o(r0, r2, r1)
            goto La4
        La3:
            r0 = r1
        La4:
            if (r0 == 0) goto L80
            m3525x(r7)
        La9:
            if (r1 == 0) goto Lae
            m3490I(r7)
        Lae:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p101m5.AbstractC1445k.m3488G(n0.g):boolean");
    }

    /* renamed from: H */
    public static final boolean m3489H(C1493g c1493g, C1423c c1423c) {
        Object[] objArrCopyOf = new C1493g[16];
        AbstractC1173c abstractC1173c = c1493g.f6079c;
        if (!abstractC1173c.f6090n) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C0416h c0416h = new C0416h(new AbstractC1173c[16]);
        AbstractC1173c abstractC1173c2 = abstractC1173c.f6083g;
        if (abstractC1173c2 == null) {
            AbstractC0459v.m1594b(c0416h, abstractC1173c);
        } else {
            c0416h.m1427b(abstractC1173c2);
        }
        int i7 = 0;
        while (c0416h.m1434i()) {
            AbstractC1173c abstractC1173c3 = (AbstractC1173c) c0416h.m1435j(c0416h.f2331e - 1);
            if ((abstractC1173c3.f6081e & 1024) == 0) {
                AbstractC0459v.m1594b(c0416h, abstractC1173c3);
            } else {
                while (true) {
                    if (abstractC1173c3 == null) {
                        break;
                    }
                    if ((abstractC1173c3.f6080d & 1024) != 0) {
                        while (abstractC1173c3 != null) {
                            if (abstractC1173c3 instanceof C1493g) {
                                C1493g c1493g2 = (C1493g) abstractC1173c3;
                                int i8 = i7 + 1;
                                if (objArrCopyOf.length < i8) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i8, objArrCopyOf.length * 2));
                                    AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
                                }
                                objArrCopyOf[i7] = c1493g2;
                                i7 = i8;
                            }
                            abstractC1173c3 = null;
                        }
                    } else {
                        abstractC1173c3 = abstractC1173c3.f6083g;
                    }
                }
            }
        }
        AbstractC2326h.m5099e("<this>", objArrCopyOf);
        Arrays.sort(objArrCopyOf, 0, i7, C1495i.f6815a);
        if (i7 > 0) {
            int i9 = i7 - 1;
            do {
                C1493g c1493g3 = (C1493g) objArrCopyOf[i9];
                if (m3482A(c1493g3) && m3510i(c1493g3, c1423c)) {
                    return true;
                }
                i9--;
            } while (i9 >= 0);
        }
        return false;
    }

    /* renamed from: I */
    public static final void m3490I(C1493g c1493g) {
        C0434i0 c0434i0;
        AbstractC1173c abstractC1173c = c1493g.f6079c;
        if (!abstractC1173c.f6090n) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        C0453s c0453sM1606o = AbstractC0459v.m1606o(c1493g);
        AbstractC1173c abstractC1173c2 = abstractC1173c;
        while (c0453sM1606o != null) {
            if ((c0453sM1606o.f2497w.f2400e.f6081e & 5120) != 0) {
                while (abstractC1173c2 != null) {
                    int i7 = abstractC1173c2.f6080d;
                    if ((i7 & 5120) != 0) {
                        if (abstractC1173c2 != abstractC1173c && (i7 & 1024) != 0) {
                            return;
                        }
                        if ((i7 & 4096) != 0) {
                            for (AbstractC1173c abstractC1173c3 = abstractC1173c2; abstractC1173c3 != null; abstractC1173c3 = null) {
                                if (abstractC1173c3 instanceof C0419b) {
                                    m3524w((C0419b) abstractC1173c3);
                                    throw new IllegalStateException("onFocusEvent called on wrong node");
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                    abstractC1173c2 = abstractC1173c2.f6082f;
                }
            }
            c0453sM1606o = c0453sM1606o.m1566m();
            abstractC1173c2 = (c0453sM1606o == null || (c0434i0 = c0453sM1606o.f2497w) == null) ? null : c0434i0.f2399d;
        }
    }

    /* renamed from: J */
    public static final boolean m3491J(C1493g c1493g, C1493g c1493g2) {
        AbstractC1173c abstractC1173c;
        AbstractC1173c abstractC1173c2;
        C0453s c0453s;
        InterfaceC0454s0 interfaceC0454s0;
        C0434i0 c0434i0;
        C0434i0 c0434i02;
        AbstractC1173c abstractC1173c3 = c1493g2.f6079c;
        if (!abstractC1173c3.f6090n) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC1173c abstractC1173c4 = abstractC1173c3.f6082f;
        C0453s c0453sM1606o = AbstractC0459v.m1606o(c1493g2);
        loop0: while (true) {
            abstractC1173c = null;
            if (c0453sM1606o == null) {
                abstractC1173c2 = null;
                break;
            }
            if ((c0453sM1606o.f2497w.f2400e.f6081e & 1024) != 0) {
                while (abstractC1173c4 != null) {
                    if ((abstractC1173c4.f6080d & 1024) != 0) {
                        abstractC1173c2 = abstractC1173c4;
                        while (abstractC1173c2 != null) {
                            if (abstractC1173c2 instanceof C1493g) {
                                break loop0;
                            }
                            abstractC1173c2 = null;
                        }
                    }
                    abstractC1173c4 = abstractC1173c4.f6082f;
                }
            }
            c0453sM1606o = c0453sM1606o.m1566m();
            abstractC1173c4 = (c0453sM1606o == null || (c0434i02 = c0453sM1606o.f2497w) == null) ? null : c0434i02.f2399d;
        }
        if (!AbstractC2326h.m5095a(abstractC1173c2, c1493g)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int iOrdinal = c1493g.m3587m().ordinal();
        EnumC1492f enumC1492f = EnumC1492f.f6806d;
        if (iOrdinal == 0) {
            m3525x(c1493g2);
            c1493g.m3590p(enumC1492f);
            return true;
        }
        if (iOrdinal == 1) {
            if (m3523v(c1493g) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            C1493g c1493gM3523v = m3523v(c1493g);
            if (c1493gM3523v != null ? m3516o(c1493gM3523v, false, true) : true) {
                m3525x(c1493g2);
                return true;
            }
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw new C0277p();
            }
            AbstractC1173c abstractC1173c5 = c1493g.f6079c;
            if (!abstractC1173c5.f6090n) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC1173c abstractC1173c6 = abstractC1173c5.f6082f;
            C0453s c0453sM1606o2 = AbstractC0459v.m1606o(c1493g);
            loop3: while (true) {
                if (c0453sM1606o2 == null) {
                    break;
                }
                if ((c0453sM1606o2.f2497w.f2400e.f6081e & 1024) != 0) {
                    while (abstractC1173c6 != null) {
                        if ((abstractC1173c6.f6080d & 1024) != 0) {
                            for (AbstractC1173c abstractC1173c7 = abstractC1173c6; abstractC1173c7 != null; abstractC1173c7 = null) {
                                if (abstractC1173c7 instanceof C1493g) {
                                    abstractC1173c = abstractC1173c7;
                                    break loop3;
                                }
                            }
                        }
                        abstractC1173c6 = abstractC1173c6.f6082f;
                    }
                }
                c0453sM1606o2 = c0453sM1606o2.m1566m();
                abstractC1173c6 = (c0453sM1606o2 == null || (c0434i0 = c0453sM1606o2.f2497w) == null) ? null : c0434i0.f2399d;
            }
            C1493g c1493g3 = (C1493g) abstractC1173c;
            if (c1493g3 == null) {
                AbstractC0446o0 abstractC0446o0 = c1493g.f6085i;
                if (abstractC0446o0 == null || (c0453s = abstractC0446o0.f2446k) == null || (interfaceC0454s0 = c0453s.f2485k) == null) {
                    throw new IllegalStateException("Owner not initialized.");
                }
                if (interfaceC0454s0.requestFocus()) {
                    c1493g.m3590p(EnumC1492f.f6805c);
                    return m3491J(c1493g, c1493g2);
                }
            }
            if (c1493g3 != null && m3491J(c1493g3, c1493g)) {
                boolean zM3491J = m3491J(c1493g, c1493g2);
                if (c1493g.m3587m() != enumC1492f) {
                    throw new IllegalStateException("Deactivated node is focused");
                }
                if (zM3491J) {
                    m3490I(c1493g3);
                }
                return zM3491J;
            }
        }
        return false;
    }

    /* renamed from: K */
    public static final void m3492K(C1493g c1493g) {
        AbstractC1173c abstractC1173c;
        C0434i0 c0434i0;
        AbstractC1173c abstractC1173c2 = c1493g.f6079c;
        if (!abstractC1173c2.f6090n) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC1173c abstractC1173c3 = abstractC1173c2.f6082f;
        C0453s c0453sM1606o = AbstractC0459v.m1606o(c1493g);
        loop0: while (true) {
            abstractC1173c = null;
            if (c0453sM1606o == null) {
                break;
            }
            if ((c0453sM1606o.f2497w.f2400e.f6081e & 1024) != 0) {
                while (abstractC1173c3 != null) {
                    if ((abstractC1173c3.f6080d & 1024) != 0) {
                        for (AbstractC1173c abstractC1173c4 = abstractC1173c3; abstractC1173c4 != null; abstractC1173c4 = null) {
                            if (abstractC1173c4 instanceof C1493g) {
                                abstractC1173c = abstractC1173c4;
                                break loop0;
                            }
                        }
                    }
                    abstractC1173c3 = abstractC1173c3.f6082f;
                }
            }
            c0453sM1606o = c0453sM1606o.m1566m();
            abstractC1173c3 = (c0453sM1606o == null || (c0434i0 = c0453sM1606o.f2497w) == null) ? null : c0434i0.f2399d;
        }
        C1493g c1493g2 = (C1493g) abstractC1173c;
        if (c1493g2 == null) {
            c1493g.m3586l();
        } else {
            c1493g2.m3586l();
            c1493g.m3586l();
        }
    }

    /* renamed from: L */
    public static final boolean m3493L(C1493g c1493g, C1493g c1493g2, int i7, C1423c c1423c) {
        C1493g c1493gM3519r;
        C0416h c0416h = new C0416h(new C1493g[16]);
        AbstractC1173c abstractC1173c = c1493g.f6079c;
        if (!abstractC1173c.f6090n) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C0416h c0416h2 = new C0416h(new AbstractC1173c[16]);
        AbstractC1173c abstractC1173c2 = abstractC1173c.f6083g;
        if (abstractC1173c2 == null) {
            AbstractC0459v.m1594b(c0416h2, abstractC1173c);
        } else {
            c0416h2.m1427b(abstractC1173c2);
        }
        while (c0416h2.m1434i()) {
            AbstractC1173c abstractC1173c3 = (AbstractC1173c) c0416h2.m1435j(c0416h2.f2331e - 1);
            if ((abstractC1173c3.f6081e & 1024) == 0) {
                AbstractC0459v.m1594b(c0416h2, abstractC1173c3);
            } else {
                while (true) {
                    if (abstractC1173c3 == null) {
                        break;
                    }
                    if ((abstractC1173c3.f6080d & 1024) != 0) {
                        while (abstractC1173c3 != null) {
                            if (abstractC1173c3 instanceof C1493g) {
                                c0416h.m1427b((C1493g) abstractC1173c3);
                            }
                            abstractC1173c3 = null;
                        }
                    } else {
                        abstractC1173c3 = abstractC1173c3.f6083g;
                    }
                }
            }
        }
        if (!c0416h.m1434i() || (c1493gM3519r = m3519r(c0416h, m3520s(c1493g2), i7)) == null) {
            return false;
        }
        c1493gM3519r.m3585k();
        return ((Boolean) c1423c.invoke(c1493gM3519r)).booleanValue();
    }

    /* renamed from: M */
    public static final void m3494M(View view, InterfaceC1503f interfaceC1503f) {
        AbstractC2326h.m5099e("<this>", view);
        view.setTag(R.id.view_tree_saved_state_registry_owner, interfaceC1503f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N */
    public static void m3495N(InterfaceC2212e interfaceC2212e, AbstractC1019a abstractC1019a, AbstractC1019a abstractC1019a2) {
        try {
            AbstractC1507a.m3618g(C1386i.f6605a, AbstractC1593j.m3757O(((AbstractC1795a) interfaceC2212e).mo380e(abstractC1019a, abstractC1019a2)));
        } catch (Throwable th) {
            abstractC1019a2.mo2562g(AbstractC0836a.m2506t(th));
            throw th;
        }
    }

    /* renamed from: O */
    public static final Object m3496O(C1525s c1525s, C1525s c1525s2, InterfaceC2212e interfaceC2212e) throws Throwable {
        Object c1052l;
        Object objM2940K;
        try {
            AbstractC2334p.m5110d(2, interfaceC2212e);
            c1052l = interfaceC2212e.invoke(c1525s2, c1525s);
        } catch (Throwable th) {
            c1052l = new C1052l(th, false);
        }
        EnumC1729a enumC1729a = EnumC1729a.f7419c;
        if (c1052l == enumC1729a || (objM2940K = c1525s.m2940K(c1052l)) == AbstractC1074v.f5756e) {
            return enumC1729a;
        }
        if (objM2940K instanceof C1052l) {
            throw ((C1052l) objM2940K).f5732a;
        }
        return AbstractC1074v.m2922o(objM2940K);
    }

    /* renamed from: P */
    public static String m3497P(int i7) {
        StringBuilder sb = new StringBuilder("LineBreak(strategy=");
        int i8 = i7 & 255;
        String str = "Invalid";
        sb.append((Object) (i8 == 1 ? "Strategy.Simple" : i8 == 2 ? "Strategy.HighQuality" : i8 == 3 ? "Strategy.Balanced" : i8 == 0 ? "Strategy.Unspecified" : "Invalid"));
        sb.append(", strictness=");
        int i9 = (i7 >> 8) & 255;
        sb.append((Object) (i9 == 1 ? "Strictness.None" : i9 == 2 ? "Strictness.Loose" : i9 == 3 ? "Strictness.Normal" : i9 == 4 ? "Strictness.Strict" : i9 == 0 ? "Strictness.Unspecified" : "Invalid"));
        sb.append(", wordBreak=");
        int i10 = (i7 >> 16) & 255;
        if (i10 == 1) {
            str = "WordBreak.None";
        } else if (i10 == 2) {
            str = "WordBreak.Phrase";
        } else if (i10 == 0) {
            str = "WordBreak.Unspecified";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: Q */
    public static String m3498Q(int i7) {
        return i7 == 1 ? "Left" : i7 == 2 ? "Right" : i7 == 3 ? "Center" : i7 == 4 ? "Justify" : i7 == 5 ? "Start" : i7 == 6 ? "End" : i7 == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    /* renamed from: R */
    public static String m3499R(int i7) {
        return i7 == 1 ? "Ltr" : i7 == 2 ? "Rtl" : i7 == 3 ? "Content" : i7 == 4 ? "ContentOrLtr" : i7 == 5 ? "ContentOrRtl" : i7 == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    /* renamed from: S */
    public static final String m3500S(float f7) {
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f8 = f7 * fPow;
        int i7 = (int) f8;
        if (f8 - i7 >= 0.5f) {
            i7++;
        }
        float f9 = i7 / fPow;
        return iMax > 0 ? String.valueOf(f9) : String.valueOf((int) f9);
    }

    /* renamed from: T */
    public static final Boolean m3501T(C1493g c1493g, int i7, C1423c c1423c) {
        C1536d c1536d;
        int iOrdinal = c1493g.m3587m().ordinal();
        boolean zBooleanValue = false;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C1493g c1493gM3523v = m3523v(c1493g);
                if (c1493gM3523v == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = c1493gM3523v.m3587m().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolM3501T = m3501T(c1493gM3523v, i7, c1423c);
                        if (!AbstractC2326h.m5095a(boolM3501T, Boolean.FALSE)) {
                            return boolM3501T;
                        }
                        if (c1493gM3523v.m3587m() != EnumC1492f.f6806d) {
                            throw new IllegalStateException("Searching for active node in inactive hierarchy");
                        }
                        C1493g c1493gM3518q = m3518q(c1493gM3523v);
                        if (c1493gM3518q == null) {
                            throw new IllegalStateException("ActiveParent must have a focusedChild");
                        }
                        if (m3493L(c1493g, c1493gM3518q, i7, c1423c)) {
                            zBooleanValue = true;
                        } else {
                            m3492K(c1493g);
                        }
                        return Boolean.valueOf(zBooleanValue);
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            throw new C0277p();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                if (m3493L(c1493g, c1493gM3523v, i7, c1423c)) {
                    zBooleanValue = true;
                } else {
                    m3492K(c1493g);
                }
                return Boolean.valueOf(zBooleanValue);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0277p();
                }
                c1493g.m3585k();
                return (Boolean) c1423c.invoke(c1493g);
            }
        }
        C0416h c0416h = new C0416h(new C1493g[16]);
        AbstractC1173c abstractC1173c = c1493g.f6079c;
        if (!abstractC1173c.f6090n) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C0416h c0416h2 = new C0416h(new AbstractC1173c[16]);
        AbstractC1173c abstractC1173c2 = abstractC1173c.f6083g;
        if (abstractC1173c2 == null) {
            AbstractC0459v.m1594b(c0416h2, abstractC1173c);
        } else {
            c0416h2.m1427b(abstractC1173c2);
        }
        while (true) {
            if (!c0416h2.m1434i()) {
                break;
            }
            AbstractC1173c abstractC1173c3 = (AbstractC1173c) c0416h2.m1435j(c0416h2.f2331e - 1);
            if ((abstractC1173c3.f6081e & 1024) == 0) {
                AbstractC0459v.m1594b(c0416h2, abstractC1173c3);
            } else {
                while (true) {
                    if (abstractC1173c3 == null) {
                        break;
                    }
                    if ((abstractC1173c3.f6080d & 1024) != 0) {
                        while (abstractC1173c3 != null) {
                            if (abstractC1173c3 instanceof C1493g) {
                                C1493g c1493g2 = (C1493g) abstractC1173c3;
                                if (c1493g2.f6090n) {
                                    c1493g2.m3585k();
                                    c0416h.m1427b(c1493g2);
                                }
                            }
                            abstractC1173c3 = null;
                        }
                    } else {
                        abstractC1173c3 = abstractC1173c3.f6083g;
                    }
                }
            }
        }
        int i8 = c0416h.f2331e;
        if (i8 <= 1) {
            C1493g c1493g3 = (C1493g) (i8 != 0 ? c0416h.f2329c[0] : null);
            if (c1493g3 != null) {
                zBooleanValue = ((Boolean) c1423c.invoke(c1493g3)).booleanValue();
            }
        } else {
            if (i7 == 7) {
                i7 = 4;
            }
            if (i7 == 4 || i7 == 6) {
                C1536d c1536dM3520s = m3520s(c1493g);
                float f7 = c1536dM3520s.f6908a;
                float f8 = c1536dM3520s.f6909b;
                c1536d = new C1536d(f7, f8, f7, f8);
            } else {
                if (i7 != 3 && i7 != 5) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                C1536d c1536dM3520s2 = m3520s(c1493g);
                float f9 = c1536dM3520s2.f6910c;
                float f10 = c1536dM3520s2.f6911d;
                c1536d = new C1536d(f9, f10, f9, f10);
            }
            C1493g c1493gM3519r = m3519r(c0416h, c1536d, i7);
            if (c1493gM3519r != null) {
                zBooleanValue = ((Boolean) c1423c.invoke(c1493gM3519r)).booleanValue();
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* renamed from: a */
    public static final long m3502a(int i7, int i8, int i9, int i10) {
        long j7;
        if (i8 < i7) {
            throw new IllegalArgumentException(("maxWidth(" + i8 + ") must be >= than minWidth(" + i7 + ')').toString());
        }
        if (i10 < i9) {
            throw new IllegalArgumentException(("maxHeight(" + i10 + ") must be >= than minHeight(" + i9 + ')').toString());
        }
        if (i7 < 0 || i9 < 0) {
            throw new IllegalArgumentException(("minWidth(" + i7 + ") and minHeight(" + i9 + ") must be >= 0").toString());
        }
        int i11 = i10 == Integer.MAX_VALUE ? i9 : i10;
        int iM3513l = m3513l(i11);
        int i12 = i8 == Integer.MAX_VALUE ? i7 : i8;
        int iM3513l2 = m3513l(i12);
        if (iM3513l + iM3513l2 > 31) {
            throw new IllegalArgumentException("Can't represent a width of " + i12 + " and height of " + i11 + " in Constraints");
        }
        if (iM3513l2 == 13) {
            j7 = 3;
        } else if (iM3513l2 == 18) {
            j7 = 1;
        } else if (iM3513l2 == 15) {
            j7 = 2;
        } else {
            if (iM3513l2 != 16) {
                throw new IllegalStateException("Should only have the provided constants.");
            }
            j7 = 0;
        }
        int i13 = i8 == Integer.MAX_VALUE ? 0 : i8 + 1;
        int i14 = i10 != Integer.MAX_VALUE ? i10 + 1 : 0;
        int i15 = C1584a.f6982b[(int) j7];
        return (i13 << 33) | j7 | (i7 << 2) | (i9 << i15) | (i14 << (i15 + 31));
    }

    /* renamed from: c */
    public static long m3504c(float f7) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L);
        int i7 = AbstractC1533a.f6897b;
        return jFloatToRawIntBits;
    }

    /* renamed from: d */
    public static final C1587d m3505d(Context context) {
        InterfaceC1692a interfaceC1692aM3966a;
        float f7 = context.getResources().getConfiguration().fontScale;
        if (((Boolean) AbstractC1590g.f6994a.getValue()).booleanValue() || (interfaceC1692aM3966a = AbstractC1693b.m3966a(f7)) == null) {
            interfaceC1692aM3966a = new C1595l(f7);
        }
        return new C1587d(context.getResources().getDisplayMetrics().density, f7, interfaceC1692aM3966a);
    }

    /* renamed from: e */
    public static final long m3506e(float f7, float f8) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f8) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32);
        int i7 = AbstractC1589f.f6993c;
        return jFloatToRawIntBits;
    }

    /* renamed from: f */
    public static final long m3507f(int i7, int i8) {
        long j7 = (i8 & 4294967295L) | (i7 << 32);
        int i9 = AbstractC1591h.f6996b;
        return j7;
    }

    /* renamed from: g */
    public static final long m3508g(float f7, float f8) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f8) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32);
        int i7 = C1535c.f6905e;
        return jFloatToRawIntBits;
    }

    /* renamed from: h */
    public static final long m3509h(float f7, float f8) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f8) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32);
        int i7 = AbstractC1538f.f6922c;
        return jFloatToRawIntBits;
    }

    /* renamed from: i */
    public static final boolean m3510i(C1493g c1493g, C1423c c1423c) {
        int iOrdinal = c1493g.m3587m().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C1493g c1493gM3523v = m3523v(c1493g);
                if (c1493gM3523v == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = c1493gM3523v.m3587m().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            if (iOrdinal2 != 3) {
                                throw new C0277p();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild");
                        }
                    } else if (!m3510i(c1493gM3523v, c1423c) && !m3522u(c1493g, c1493gM3523v, 2, c1423c)) {
                        c1493gM3523v.m3585k();
                        if (!((Boolean) c1423c.invoke(c1493gM3523v)).booleanValue()) {
                            return false;
                        }
                    }
                }
                return m3522u(c1493g, c1493gM3523v, 2, c1423c);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0277p();
                }
                if (!m3489H(c1493g, c1423c)) {
                    c1493g.m3585k();
                    if (!((Boolean) c1423c.invoke(c1493g)).booleanValue()) {
                        return false;
                    }
                }
            }
            return true;
        }
        return m3489H(c1493g, c1423c);
    }

    /* renamed from: j */
    public static final boolean m3511j(C1536d c1536d, C1536d c1536d2, C1536d c1536d3, int i7) {
        float f7;
        float f8;
        boolean zM3512k = m3512k(i7, c1536d3, c1536d);
        float f9 = c1536d3.f6909b;
        float f10 = c1536d3.f6911d;
        float f11 = c1536d3.f6908a;
        float f12 = c1536d3.f6910c;
        float f13 = c1536d.f6911d;
        float f14 = c1536d.f6909b;
        float f15 = c1536d.f6910c;
        float f16 = c1536d.f6908a;
        if (zM3512k || !m3512k(i7, c1536d2, c1536d)) {
            return false;
        }
        if (i7 == 3) {
            if (f16 < f12) {
                return true;
            }
        } else if (i7 == 4) {
            if (f15 > f11) {
                return true;
            }
        } else if (i7 == 5) {
            if (f14 < f10) {
                return true;
            }
        } else {
            if (i7 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (f13 > f9) {
                return true;
            }
        }
        if (i7 == 3 || i7 == 4) {
            return true;
        }
        if (i7 == 3) {
            f7 = f16 - c1536d2.f6910c;
        } else if (i7 == 4) {
            f7 = c1536d2.f6908a - f15;
        } else if (i7 == 5) {
            f7 = f14 - c1536d2.f6911d;
        } else {
            if (i7 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f7 = c1536d2.f6909b - f13;
        }
        float fMax = Math.max(0.0f, f7);
        if (i7 == 3) {
            f8 = f16 - f11;
        } else if (i7 == 4) {
            f8 = f12 - f15;
        } else if (i7 == 5) {
            f8 = f14 - f9;
        } else {
            if (i7 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f8 = f10 - f13;
        }
        return fMax < Math.max(1.0f, f8);
    }

    /* renamed from: k */
    public static final boolean m3512k(int i7, C1536d c1536d, C1536d c1536d2) {
        if (i7 == 3 || i7 == 4) {
            return c1536d.f6911d > c1536d2.f6909b && c1536d.f6909b < c1536d2.f6911d;
        }
        if (i7 == 5 || i7 == 6) {
            return c1536d.f6910c > c1536d2.f6908a && c1536d.f6908a < c1536d2.f6910c;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* renamed from: l */
    public static int m3513l(int i7) {
        if (i7 < 8191) {
            return 13;
        }
        if (i7 < 32767) {
            return 15;
        }
        if (i7 < 65535) {
            return 16;
        }
        if (i7 < 262143) {
            return 18;
        }
        throw new IllegalArgumentException(AbstractC2233g0.m4894a("Can't represent a size of ", i7, " in Constraints"));
    }

    /* renamed from: m */
    public static float m3514m(float f7, float f8, float f9) {
        return f7 < f8 ? f8 : f7 > f9 ? f9 : f7;
    }

    /* renamed from: n */
    public static int m3515n(int i7, int i8, int i9) {
        return i7 < i8 ? i8 : i7 > i9 ? i9 : i7;
    }

    /* renamed from: o */
    public static final boolean m3516o(C1493g c1493g, boolean z6, boolean z7) {
        int iOrdinal = c1493g.m3587m().ordinal();
        EnumC1492f enumC1492f = EnumC1492f.f6807e;
        if (iOrdinal == 0) {
            c1493g.m3590p(enumC1492f);
            if (z7) {
                m3490I(c1493g);
            }
        } else if (iOrdinal == 1) {
            C1493g c1493gM3523v = m3523v(c1493g);
            if (!(c1493gM3523v != null ? m3516o(c1493gM3523v, z6, z7) : true)) {
                return false;
            }
            c1493g.m3590p(enumC1492f);
            if (z7) {
                m3490I(c1493g);
                return true;
            }
        } else {
            if (iOrdinal == 2) {
                if (z6) {
                    c1493g.m3590p(enumC1492f);
                    if (z7) {
                        m3490I(c1493g);
                    }
                }
                return z6;
            }
            if (iOrdinal != 3) {
                throw new C0277p();
            }
        }
        return true;
    }

    /* renamed from: p */
    public static final void m3517p(int i7, int i8) {
        if (i7 <= i8) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i7 + ") is greater than size (" + i8 + ").");
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0035, code lost:
    
        continue;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final p104n0.C1493g m3518q(p104n0.C1493g r4) {
        /*
            n0.f r0 = r4.m3587m()
            int r0 = r0.ordinal()
            if (r0 == 0) goto L73
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L1b
            r1 = 2
            if (r0 == r1) goto L73
            r4 = 3
            if (r0 != r4) goto L15
            goto L6a
        L15:
            androidx.fragment.app.p r4 = new androidx.fragment.app.p
            r4.<init>()
            throw r4
        L1b:
            k0.c r4 = r4.f6079c
            boolean r0 = r4.f6090n
            if (r0 == 0) goto L6b
            b0.h r0 = new b0.h
            r3 = 16
            k0.c[] r3 = new p081k0.AbstractC1173c[r3]
            r0.<init>(r3)
            k0.c r3 = r4.f6083g
            if (r3 != 0) goto L32
            p011b1.AbstractC0459v.m1594b(r0, r4)
            goto L35
        L32:
            r0.m1427b(r3)
        L35:
            boolean r4 = r0.m1434i()
            if (r4 == 0) goto L6a
            int r4 = r0.f2331e
            int r4 = r4 - r1
            java.lang.Object r4 = r0.m1435j(r4)
            k0.c r4 = (p081k0.AbstractC1173c) r4
            int r3 = r4.f6081e
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L4e
            p011b1.AbstractC0459v.m1594b(r0, r4)
            goto L35
        L4e:
            if (r4 == 0) goto L35
            int r3 = r4.f6080d
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L67
        L56:
            if (r4 == 0) goto L35
            boolean r3 = r4 instanceof p104n0.C1493g
            if (r3 == 0) goto L65
            n0.g r4 = (p104n0.C1493g) r4
            n0.g r4 = m3518q(r4)
            if (r4 == 0) goto L65
            return r4
        L65:
            r4 = r2
            goto L56
        L67:
            k0.c r4 = r4.f6083g
            goto L4e
        L6a:
            return r2
        L6b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            r4.<init>(r0)
            throw r4
        L73:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p101m5.AbstractC1445k.m3518q(n0.g):n0.g");
    }

    /* renamed from: r */
    public static final C1493g m3519r(C0416h c0416h, C1536d c1536d, int i7) {
        C1536d c1536dM3667d;
        if (i7 == 3) {
            c1536dM3667d = c1536d.m3667d(c1536d.m3666c() + 1, 0.0f);
        } else if (i7 == 4) {
            c1536dM3667d = c1536d.m3667d(-(c1536d.m3666c() + 1), 0.0f);
        } else if (i7 == 5) {
            c1536dM3667d = c1536d.m3667d(0.0f, c1536d.m3665b() + 1);
        } else {
            if (i7 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            c1536dM3667d = c1536d.m3667d(0.0f, -(c1536d.m3665b() + 1));
        }
        int i8 = c0416h.f2331e;
        C1493g c1493g = null;
        if (i8 > 0) {
            Object[] objArr = c0416h.f2329c;
            int i9 = 0;
            do {
                C1493g c1493g2 = (C1493g) objArr[i9];
                if (m3482A(c1493g2)) {
                    C1536d c1536dM3520s = m3520s(c1493g2);
                    if (m3526y(i7, c1536dM3520s, c1536d) && (!m3526y(i7, c1536dM3667d, c1536d) || m3511j(c1536d, c1536dM3520s, c1536dM3667d, i7) || (!m3511j(c1536d, c1536dM3667d, c1536dM3520s, i7) && m3527z(i7, c1536d, c1536dM3520s) < m3527z(i7, c1536d, c1536dM3667d)))) {
                        c1493g = c1493g2;
                        c1536dM3667d = c1536dM3520s;
                    }
                }
                i9++;
            } while (i9 < i8);
        }
        return c1493g;
    }

    /* renamed from: s */
    public static final C1536d m3520s(C1493g c1493g) {
        AbstractC0446o0 abstractC0446o0 = c1493g.f6085i;
        return abstractC0446o0 != null ? AbstractC2167e.m4825b(abstractC0446o0).mo1544r(abstractC0446o0, false) : C1536d.f6907e;
    }

    /* renamed from: t */
    public static final boolean m3521t(C1493g c1493g, C1423c c1423c) {
        int iOrdinal = c1493g.m3587m().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C1493g c1493gM3523v = m3523v(c1493g);
                if (c1493gM3523v != null) {
                    return m3521t(c1493gM3523v, c1423c) || m3522u(c1493g, c1493gM3523v, 1, c1423c);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0277p();
                }
                c1493g.m3585k();
                return ((Boolean) c1423c.invoke(c1493g)).booleanValue();
            }
        }
        Object[] objArrCopyOf = new C1493g[16];
        AbstractC1173c abstractC1173c = c1493g.f6079c;
        if (!abstractC1173c.f6090n) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        C0416h c0416h = new C0416h(new AbstractC1173c[16]);
        AbstractC1173c abstractC1173c2 = abstractC1173c.f6083g;
        if (abstractC1173c2 == null) {
            AbstractC0459v.m1594b(c0416h, abstractC1173c);
        } else {
            c0416h.m1427b(abstractC1173c2);
        }
        int i7 = 0;
        while (c0416h.m1434i()) {
            AbstractC1173c abstractC1173c3 = (AbstractC1173c) c0416h.m1435j(c0416h.f2331e - 1);
            if ((abstractC1173c3.f6081e & 1024) == 0) {
                AbstractC0459v.m1594b(c0416h, abstractC1173c3);
            } else {
                while (true) {
                    if (abstractC1173c3 == null) {
                        break;
                    }
                    if ((abstractC1173c3.f6080d & 1024) != 0) {
                        while (abstractC1173c3 != null) {
                            if (abstractC1173c3 instanceof C1493g) {
                                C1493g c1493g2 = (C1493g) abstractC1173c3;
                                int i8 = i7 + 1;
                                if (objArrCopyOf.length < i8) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i8, objArrCopyOf.length * 2));
                                    AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
                                }
                                objArrCopyOf[i7] = c1493g2;
                                i7 = i8;
                            }
                            abstractC1173c3 = null;
                        }
                    } else {
                        abstractC1173c3 = abstractC1173c3.f6083g;
                    }
                }
            }
        }
        AbstractC2326h.m5099e("<this>", objArrCopyOf);
        Arrays.sort(objArrCopyOf, 0, i7, C1495i.f6815a);
        if (i7 > 0) {
            int i9 = 0;
            do {
                C1493g c1493g3 = (C1493g) objArrCopyOf[i9];
                if (m3482A(c1493g3) && m3521t(c1493g3, c1423c)) {
                    return true;
                }
                i9++;
            } while (i9 < i7);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c7, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00db  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m3522u(p104n0.C1493g r10, p104n0.C1493g r11, int r12, p096m0.C1423c r13) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p101m5.AbstractC1445k.m3522u(n0.g, n0.g, int, m0.c):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x001e, code lost:
    
        continue;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final p104n0.C1493g m3523v(p104n0.C1493g r5) {
        /*
            k0.c r5 = r5.f6079c
            boolean r0 = r5.f6090n
            r1 = 0
            if (r0 != 0) goto L8
            goto L64
        L8:
            if (r0 == 0) goto L65
            b0.h r0 = new b0.h
            r2 = 16
            k0.c[] r2 = new p081k0.AbstractC1173c[r2]
            r0.<init>(r2)
            k0.c r2 = r5.f6083g
            if (r2 != 0) goto L1b
            p011b1.AbstractC0459v.m1594b(r0, r5)
            goto L1e
        L1b:
            r0.m1427b(r2)
        L1e:
            boolean r5 = r0.m1434i()
            if (r5 == 0) goto L64
            int r5 = r0.f2331e
            r2 = 1
            int r5 = r5 - r2
            java.lang.Object r5 = r0.m1435j(r5)
            k0.c r5 = (p081k0.AbstractC1173c) r5
            int r3 = r5.f6081e
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L38
            p011b1.AbstractC0459v.m1594b(r0, r5)
            goto L1e
        L38:
            if (r5 == 0) goto L1e
            int r3 = r5.f6080d
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L61
        L40:
            if (r5 == 0) goto L1e
            boolean r3 = r5 instanceof p104n0.C1493g
            if (r3 == 0) goto L5f
            n0.g r5 = (p104n0.C1493g) r5
            k0.c r3 = r5.f6079c
            boolean r3 = r3.f6090n
            if (r3 == 0) goto L5f
            n0.f r3 = r5.m3587m()
            int r3 = r3.ordinal()
            if (r3 == 0) goto L5e
            if (r3 == r2) goto L5e
            r4 = 2
            if (r3 == r4) goto L5e
            goto L5f
        L5e:
            return r5
        L5f:
            r5 = r1
            goto L40
        L61:
            k0.c r5 = r5.f6083g
            goto L38
        L64:
            return r1
        L65:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p101m5.AbstractC1445k.m3523v(n0.g):n0.g");
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x003b, code lost:
    
        continue;
     */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final p104n0.EnumC1492f m3524w(p011b1.C0419b r5) {
        /*
            k0.c r5 = (p081k0.AbstractC1173c) r5
            k0.c r0 = r5.f6079c
        L4:
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L21
            boolean r4 = r0 instanceof p104n0.C1493g
            if (r4 == 0) goto L1f
            n0.g r0 = (p104n0.C1493g) r0
            n0.f r0 = r0.m3587m()
            int r4 = r0.ordinal()
            if (r4 == 0) goto L1e
            if (r4 == r3) goto L1e
            if (r4 == r2) goto L1e
            goto L1f
        L1e:
            return r0
        L1f:
            r0 = r1
            goto L4
        L21:
            k0.c r5 = r5.f6079c
            boolean r0 = r5.f6090n
            if (r0 == 0) goto L7c
            b0.h r0 = new b0.h
            r4 = 16
            k0.c[] r4 = new p081k0.AbstractC1173c[r4]
            r0.<init>(r4)
            k0.c r4 = r5.f6083g
            if (r4 != 0) goto L38
            p011b1.AbstractC0459v.m1594b(r0, r5)
            goto L3b
        L38:
            r0.m1427b(r4)
        L3b:
            boolean r5 = r0.m1434i()
            if (r5 == 0) goto L79
            int r5 = r0.f2331e
            int r5 = r5 - r3
            java.lang.Object r5 = r0.m1435j(r5)
            k0.c r5 = (p081k0.AbstractC1173c) r5
            int r4 = r5.f6081e
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L54
            p011b1.AbstractC0459v.m1594b(r0, r5)
            goto L3b
        L54:
            if (r5 == 0) goto L3b
            int r4 = r5.f6080d
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L76
        L5c:
            if (r5 == 0) goto L3b
            boolean r4 = r5 instanceof p104n0.C1493g
            if (r4 == 0) goto L74
            n0.g r5 = (p104n0.C1493g) r5
            n0.f r5 = r5.m3587m()
            int r4 = r5.ordinal()
            if (r4 == 0) goto L73
            if (r4 == r3) goto L73
            if (r4 == r2) goto L73
            goto L74
        L73:
            return r5
        L74:
            r5 = r1
            goto L5c
        L76:
            k0.c r5 = r5.f6083g
            goto L54
        L79:
            n0.f r5 = p104n0.EnumC1492f.f6807e
            return r5
        L7c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p101m5.AbstractC1445k.m3524w(b1.b):n0.f");
    }

    /* renamed from: x */
    public static final void m3525x(C1493g c1493g) {
        C0140h0 c0140h0 = new C0140h0(12, c1493g);
        C0448p0 c0448p0 = c1493g.f6084h;
        if (c0448p0 == null) {
            c0448p0 = new C0448p0(c1493g);
            c1493g.f6084h = c0448p0;
        }
        AbstractC0459v.m1607p(c1493g).getSnapshotObserver().m1592a(c0448p0, C0440l0.f2412f, c0140h0);
        int iOrdinal = c1493g.m3587m().ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            c1493g.m3590p(EnumC1492f.f6805c);
        }
    }

    /* renamed from: y */
    public static final boolean m3526y(int i7, C1536d c1536d, C1536d c1536d2) {
        float f7 = c1536d.f6909b;
        float f8 = c1536d.f6911d;
        float f9 = c1536d.f6908a;
        float f10 = c1536d.f6910c;
        float f11 = c1536d2.f6909b;
        float f12 = c1536d2.f6911d;
        float f13 = c1536d2.f6908a;
        float f14 = c1536d2.f6910c;
        if (i7 == 3) {
            return (f14 > f10 || f13 >= f10) && f13 > f9;
        }
        if (i7 == 4) {
            return (f13 < f9 || f14 <= f9) && f14 < f10;
        }
        if (i7 == 5) {
            return (f12 > f8 || f11 >= f8) && f11 > f7;
        }
        if (i7 == 6) {
            return (f11 < f7 || f12 <= f7) && f12 < f8;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* renamed from: z */
    public static final long m3527z(int i7, C1536d c1536d, C1536d c1536d2) {
        float f7;
        float f8;
        float fM3665b;
        float f9 = c1536d.f6909b;
        float f10 = c1536d.f6908a;
        float f11 = c1536d2.f6909b;
        float f12 = c1536d2.f6908a;
        if (i7 == 3) {
            f7 = f10 - c1536d2.f6910c;
        } else if (i7 == 4) {
            f7 = f12 - c1536d.f6910c;
        } else if (i7 == 5) {
            f7 = f9 - c1536d2.f6911d;
        } else {
            if (i7 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f7 = f11 - c1536d.f6911d;
        }
        long jAbs = (long) Math.abs(Math.max(0.0f, f7));
        if (i7 == 3 || i7 == 4) {
            float fM3665b2 = c1536d.m3665b();
            float f13 = 2;
            f8 = (fM3665b2 / f13) + f9;
            fM3665b = (c1536d2.m3665b() / f13) + f11;
        } else {
            if (i7 != 5 && i7 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float fM3666c = c1536d.m3666c();
            float f14 = 2;
            f8 = (fM3666c / f14) + f10;
            fM3665b = (c1536d2.m3666c() / f14) + f12;
        }
        long jAbs2 = (long) Math.abs(f8 - fM3665b);
        return (jAbs2 * jAbs2) + (13 * jAbs * jAbs);
    }
}
