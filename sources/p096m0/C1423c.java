package p096m0;

import android.view.DragEvent;
import androidx.compose.p008ui.platform.ViewOnDragListenerC0161m1;
import androidx.fragment.app.C0277p;
import java.io.Serializable;
import p001a0.C0001a;
import p011b1.AbstractC0459v;
import p011b1.C0434i0;
import p011b1.C0453s;
import p011b1.EnumC0466y0;
import p048g.AbstractC0836a;
import p081k0.AbstractC1173c;
import p087l.C1318u;
import p101m5.AbstractC1445k;
import p104n0.C1493g;
import p104n0.C1494h;
import p186y5.InterfaceC2210c;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;
import p193z5.C2329k;
import p193z5.C2331m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m0.c */
/* loaded from: classes.dex */
public final class C1423c extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: c */
    public final /* synthetic */ int f6701c = 2;

    /* renamed from: d */
    public final /* synthetic */ Object f6702d;

    /* renamed from: e */
    public final /* synthetic */ Object f6703e;

    /* renamed from: f */
    public final /* synthetic */ Serializable f6704f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1423c(C1493g c1493g, C1318u c1318u, int i7, C2329k c2329k) {
        super(1);
        this.f6703e = c1493g;
        this.f6702d = c1318u;
        this.f6704f = c2329k;
    }

    @Override // p186y5.InterfaceC2210c
    public final Object invoke(Object obj) {
        AbstractC1173c abstractC1173c;
        C0434i0 c0434i0;
        switch (this.f6701c) {
            case 0:
                C1424d c1424d = (C1424d) obj;
                C2329k c2329k = (C2329k) this.f6704f;
                boolean z6 = c2329k.f9481c;
                boolean zM3405k = c1424d.m3405k((C0001a) this.f6703e);
                C1424d c1424d2 = (C1424d) this.f6702d;
                if (zM3405k) {
                    ((ViewOnDragListenerC0161m1) AbstractC0459v.m1607p(c1424d2).getDragAndDropManager()).f821b.add(c1424d);
                }
                c2329k.f9481c = z6 | zM3405k;
                return Boolean.TRUE;
            case 1:
                C1424d c1424d3 = (C1424d) obj;
                if ((c1424d3 instanceof C1424d) && ((ViewOnDragListenerC0161m1) AbstractC0459v.m1607p((C1424d) this.f6702d).getDragAndDropManager()).f821b.contains(c1424d3)) {
                    DragEvent dragEvent = (DragEvent) ((C0001a) this.f6703e).f9d;
                    if (AbstractC0836a.m2480b(c1424d3, AbstractC1445k.m3508g(dragEvent.getX(), dragEvent.getY()))) {
                        ((C2331m) this.f6704f).f9483c = c1424d3;
                        return EnumC0466y0.f2561e;
                    }
                }
                return EnumC0466y0.f2559c;
            default:
                C1493g c1493g = (C1493g) obj;
                if (AbstractC2326h.m5095a(c1493g, (C1493g) this.f6703e)) {
                    return Boolean.FALSE;
                }
                AbstractC1173c abstractC1173c2 = c1493g.f6079c;
                if (!abstractC1173c2.f6090n) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                AbstractC1173c abstractC1173c3 = abstractC1173c2.f6082f;
                C0453s c0453sM1606o = AbstractC0459v.m1606o(c1493g);
                while (true) {
                    abstractC1173c = null;
                    if (c0453sM1606o != null) {
                        if ((c0453sM1606o.f2497w.f2400e.f6081e & 1024) != 0) {
                            while (abstractC1173c3 != null) {
                                if ((abstractC1173c3.f6080d & 1024) != 0) {
                                    for (AbstractC1173c abstractC1173c4 = abstractC1173c3; abstractC1173c4 != null; abstractC1173c4 = null) {
                                        if (abstractC1173c4 instanceof C1493g) {
                                            abstractC1173c = abstractC1173c4;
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
                if (abstractC1173c == null) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                C1494h c1494h = (C1494h) ((C1318u) this.f6702d).f6440c;
                C2329k c2329k2 = (C2329k) this.f6704f;
                try {
                    if (c1494h.f6814c) {
                        C1494h.m3591a(c1494h);
                    }
                    boolean zM3488G = true;
                    c1494h.f6814c = true;
                    int iM4899f = AbstractC2233g0.m4899f(AbstractC1445k.m3487F(c1493g));
                    if (iM4899f == 0) {
                        zM3488G = AbstractC1445k.m3488G(c1493g);
                    } else if (iM4899f == 1) {
                        c2329k2.f9481c = true;
                    } else if (iM4899f != 2) {
                        if (iM4899f != 3) {
                            throw new C0277p();
                        }
                        c2329k2.f9481c = true;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zM3488G);
                    C1494h.m3592b(c1494h);
                    return boolValueOf;
                } catch (Throwable th) {
                    C1494h.m3592b(c1494h);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1423c(C2329k c2329k, C0001a c0001a, C1424d c1424d) {
        super(1);
        this.f6704f = c2329k;
        this.f6703e = c0001a;
        this.f6702d = c1424d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1423c(C2331m c2331m, C1424d c1424d, C0001a c0001a) {
        super(1);
        this.f6704f = c2331m;
        this.f6702d = c1424d;
        this.f6703e = c0001a;
    }
}
