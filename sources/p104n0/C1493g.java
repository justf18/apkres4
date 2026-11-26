package p104n0;

import java.util.LinkedHashSet;
import p002a1.InterfaceC0027c;
import p011b1.AbstractC0446o0;
import p011b1.AbstractC0459v;
import p011b1.C0419b;
import p011b1.C0434i0;
import p011b1.C0440l0;
import p011b1.C0448p0;
import p011b1.C0451r;
import p011b1.C0453s;
import p011b1.InterfaceC0421c;
import p011b1.InterfaceC0454s0;
import p012b2.C0482g0;
import p081k0.AbstractC1173c;
import p087l.C1318u;
import p193z5.AbstractC2326h;
import p193z5.C2331m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n0.g */
/* loaded from: classes.dex */
public final class C1493g extends AbstractC1173c implements InterfaceC0027c, InterfaceC0421c {

    /* renamed from: o */
    public boolean f6809o;

    /* renamed from: p */
    public boolean f6810p;

    /* renamed from: q */
    public EnumC1492f f6811q;

    @Override // p081k0.AbstractC1173c
    /* renamed from: h */
    public final void mo3061h() {
        int iOrdinal = m3587m().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                m3589o();
                C1494h c1494h = (C1494h) ((C1318u) AbstractC0459v.m1607p(this).getFocusOwner()).f6440c;
                try {
                    if (c1494h.f6814c) {
                        C1494h.m3591a(c1494h);
                    }
                    c1494h.f6814c = true;
                    m3590p(EnumC1492f.f6807e);
                    C1494h.m3592b(c1494h);
                    return;
                } catch (Throwable th) {
                    C1494h.m3592b(c1494h);
                    throw th;
                }
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    return;
                }
                m3589o();
                return;
            }
        }
        ((C1318u) AbstractC0459v.m1607p(this).getFocusOwner()).m3243b(true, true);
    }

    /* renamed from: k */
    public final C1490d m3585k() {
        C0434i0 c0434i0;
        C1490d c1490d = new C1490d();
        C1491e c1491e = C1491e.f6802b;
        c1490d.f6792a = c1491e;
        c1490d.f6793b = c1491e;
        c1490d.f6794c = c1491e;
        c1490d.f6795d = c1491e;
        c1490d.f6796e = c1491e;
        c1490d.f6797f = c1491e;
        c1490d.f6798g = c1491e;
        c1490d.f6799h = c1491e;
        c1490d.f6800i = C1489c.f6789d;
        c1490d.f6801j = C1489c.f6790e;
        AbstractC1173c abstractC1173c = this.f6079c;
        if (!abstractC1173c.f6090n) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        C0453s c0453sM1606o = AbstractC0459v.m1606o(this);
        AbstractC1173c abstractC1173c2 = abstractC1173c;
        loop0: while (c0453sM1606o != null) {
            if ((c0453sM1606o.f2497w.f2400e.f6081e & 3072) != 0) {
                while (abstractC1173c2 != null) {
                    int i7 = abstractC1173c2.f6080d;
                    if ((i7 & 3072) != 0) {
                        if (abstractC1173c2 != abstractC1173c && (i7 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i7 & 2048) != 0) {
                            for (AbstractC1173c abstractC1173c3 = abstractC1173c2; abstractC1173c3 != null; abstractC1173c3 = null) {
                                if (abstractC1173c3 instanceof C0419b) {
                                    throw new IllegalStateException("applyFocusProperties called on wrong node");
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
        return c1490d;
    }

    /* renamed from: l */
    public final void m3586l() {
        C0434i0 c0434i0;
        AbstractC1173c abstractC1173c = this.f6079c;
        boolean z6 = abstractC1173c.f6090n;
        if (!z6) {
            throw new IllegalArgumentException("ModifierLocal accessed from an unattached node");
        }
        if (!z6) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC1173c abstractC1173c2 = abstractC1173c.f6082f;
        C0453s c0453sM1606o = AbstractC0459v.m1606o(this);
        while (c0453sM1606o != null) {
            if ((c0453sM1606o.f2497w.f2400e.f6081e & 32) != 0) {
                while (abstractC1173c2 != null) {
                    if ((abstractC1173c2.f6080d & 32) != 0) {
                        for (Object obj = abstractC1173c2; obj != null; obj = null) {
                            if (obj instanceof InterfaceC0027c) {
                                ((InterfaceC0027c) obj).mo111a().getClass();
                            }
                        }
                    }
                    abstractC1173c2 = abstractC1173c2.f6082f;
                }
            }
            c0453sM1606o = c0453sM1606o.m1566m();
            abstractC1173c2 = (c0453sM1606o == null || (c0434i0 = c0453sM1606o.f2497w) == null) ? null : c0434i0.f2399d;
        }
    }

    /* renamed from: m */
    public final EnumC1492f m3587m() {
        EnumC1492f enumC1492f;
        C0453s c0453s;
        InterfaceC0454s0 interfaceC0454s0;
        InterfaceC1488b focusOwner;
        AbstractC0446o0 abstractC0446o0 = this.f6079c.f6085i;
        C1494h c1494h = (abstractC0446o0 == null || (c0453s = abstractC0446o0.f2446k) == null || (interfaceC0454s0 = c0453s.f2485k) == null || (focusOwner = interfaceC0454s0.getFocusOwner()) == null) ? null : (C1494h) ((C1318u) focusOwner).f6440c;
        return (c1494h == null || (enumC1492f = (EnumC1492f) c1494h.f6812a.get(this)) == null) ? this.f6811q : enumC1492f;
    }

    /* renamed from: n */
    public final void m3588n() {
        int iOrdinal = m3587m().ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            C2331m c2331m = new C2331m();
            C0451r c0451r = new C0451r(c2331m, this);
            C0448p0 c0448p0 = this.f6084h;
            if (c0448p0 == null) {
                c0448p0 = new C0448p0(this);
                this.f6084h = c0448p0;
            }
            AbstractC0459v.m1607p(this).getSnapshotObserver().m1592a(c0448p0, C0440l0.f2412f, c0451r);
            Object obj = c2331m.f9483c;
            if (obj != null) {
                ((C1490d) obj).getClass();
            } else {
                AbstractC2326h.m5102h("focusProperties");
                throw null;
            }
        }
    }

    /* renamed from: o */
    public final void m3589o() {
        C0434i0 c0434i0;
        AbstractC1173c abstractC1173c = this.f6079c;
        for (AbstractC1173c abstractC1173c2 = abstractC1173c; abstractC1173c2 != null; abstractC1173c2 = null) {
            if (abstractC1173c2 instanceof C0419b) {
                C0419b c0419b = (C0419b) abstractC1173c2;
                C0482g0 c0482g0 = (C0482g0) ((C1318u) AbstractC0459v.m1607p(c0419b).getFocusOwner()).f6439b;
                c0482g0.m1656f((LinkedHashSet) c0482g0.f2676d, c0419b);
            }
        }
        if (!abstractC1173c.f6090n) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        AbstractC1173c abstractC1173c3 = abstractC1173c.f6082f;
        C0453s c0453sM1606o = AbstractC0459v.m1606o(this);
        while (c0453sM1606o != null) {
            if ((c0453sM1606o.f2497w.f2400e.f6081e & 5120) != 0) {
                while (abstractC1173c3 != null) {
                    int i7 = abstractC1173c3.f6080d;
                    if ((i7 & 5120) != 0 && (i7 & 1024) == 0 && abstractC1173c3.f6090n) {
                        for (AbstractC1173c abstractC1173c4 = abstractC1173c3; abstractC1173c4 != null; abstractC1173c4 = null) {
                            if (abstractC1173c4 instanceof C0419b) {
                                C0419b c0419b2 = (C0419b) abstractC1173c4;
                                C0482g0 c0482g02 = (C0482g0) ((C1318u) AbstractC0459v.m1607p(c0419b2).getFocusOwner()).f6439b;
                                c0482g02.m1656f((LinkedHashSet) c0482g02.f2676d, c0419b2);
                            }
                        }
                    }
                    abstractC1173c3 = abstractC1173c3.f6082f;
                }
            }
            c0453sM1606o = c0453sM1606o.m1566m();
            abstractC1173c3 = (c0453sM1606o == null || (c0434i0 = c0453sM1606o.f2497w) == null) ? null : c0434i0.f2399d;
        }
    }

    /* renamed from: p */
    public final void m3590p(EnumC1492f enumC1492f) {
        ((C1494h) ((C1318u) AbstractC0459v.m1607p(this).getFocusOwner()).f6440c).f6812a.put(this, enumC1492f);
    }
}
