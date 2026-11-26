package p124p5;

import java.io.Serializable;
import okhttp3.HttpUrl;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p5.c */
/* loaded from: classes.dex */
public final class C1633c implements InterfaceC1639i, Serializable {

    /* renamed from: c */
    public final InterfaceC1639i f7128c;

    /* renamed from: d */
    public final InterfaceC1637g f7129d;

    public C1633c(InterfaceC1637g interfaceC1637g, InterfaceC1639i interfaceC1639i) {
        AbstractC2326h.m5099e("left", interfaceC1639i);
        AbstractC2326h.m5099e("element", interfaceC1637g);
        this.f7128c = interfaceC1639i;
        this.f7129d = interfaceC1637g;
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: e */
    public final InterfaceC1639i mo357e(InterfaceC1638h interfaceC1638h) {
        AbstractC2326h.m5099e("key", interfaceC1638h);
        InterfaceC1637g interfaceC1637g = this.f7129d;
        InterfaceC1637g interfaceC1637gMo358l = interfaceC1637g.mo358l(interfaceC1638h);
        InterfaceC1639i interfaceC1639i = this.f7128c;
        if (interfaceC1637gMo358l != null) {
            return interfaceC1639i;
        }
        InterfaceC1639i interfaceC1639iMo357e = interfaceC1639i.mo357e(interfaceC1638h);
        return interfaceC1639iMo357e == interfaceC1639i ? this : interfaceC1639iMo357e == C1640j.f7131c ? interfaceC1637g : new C1633c(interfaceC1637g, interfaceC1639iMo357e);
    }

    public final boolean equals(Object obj) {
        boolean zM5095a;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1633c) {
            C1633c c1633c = (C1633c) obj;
            int i7 = 2;
            C1633c c1633c2 = c1633c;
            int i8 = 2;
            while (true) {
                InterfaceC1639i interfaceC1639i = c1633c2.f7128c;
                c1633c2 = interfaceC1639i instanceof C1633c ? (C1633c) interfaceC1639i : null;
                if (c1633c2 == null) {
                    break;
                }
                i8++;
            }
            C1633c c1633c3 = this;
            while (true) {
                InterfaceC1639i interfaceC1639i2 = c1633c3.f7128c;
                c1633c3 = interfaceC1639i2 instanceof C1633c ? (C1633c) interfaceC1639i2 : null;
                if (c1633c3 == null) {
                    break;
                }
                i7++;
            }
            if (i8 == i7) {
                C1633c c1633c4 = this;
                while (true) {
                    InterfaceC1637g interfaceC1637g = c1633c4.f7129d;
                    if (!AbstractC2326h.m5095a(c1633c.mo358l(interfaceC1637g.getKey()), interfaceC1637g)) {
                        zM5095a = false;
                        break;
                    }
                    InterfaceC1639i interfaceC1639i3 = c1633c4.f7128c;
                    if (!(interfaceC1639i3 instanceof C1633c)) {
                        AbstractC2326h.m5097c("null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element", interfaceC1639i3);
                        InterfaceC1637g interfaceC1637g2 = (InterfaceC1637g) interfaceC1639i3;
                        zM5095a = AbstractC2326h.m5095a(c1633c.mo358l(interfaceC1637g2.getKey()), interfaceC1637g2);
                        break;
                    }
                    c1633c4 = (C1633c) interfaceC1639i3;
                }
                if (zM5095a) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7129d.hashCode() + this.f7128c.hashCode();
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: l */
    public final InterfaceC1637g mo358l(InterfaceC1638h interfaceC1638h) {
        AbstractC2326h.m5099e("key", interfaceC1638h);
        C1633c c1633c = this;
        while (true) {
            InterfaceC1637g interfaceC1637gMo358l = c1633c.f7129d.mo358l(interfaceC1638h);
            if (interfaceC1637gMo358l != null) {
                return interfaceC1637gMo358l;
            }
            InterfaceC1639i interfaceC1639i = c1633c.f7128c;
            if (!(interfaceC1639i instanceof C1633c)) {
                return interfaceC1639i.mo358l(interfaceC1638h);
            }
            c1633c = (C1633c) interfaceC1639i;
        }
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: p */
    public final Object mo359p(Object obj, InterfaceC2212e interfaceC2212e) {
        return interfaceC2212e.invoke(this.f7128c.mo359p(obj, interfaceC2212e), this.f7129d);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: q */
    public final InterfaceC1639i mo360q(InterfaceC1639i interfaceC1639i) {
        AbstractC2326h.m5099e("context", interfaceC1639i);
        return interfaceC1639i == C1640j.f7131c ? this : (InterfaceC1639i) interfaceC1639i.mo359p(this, C1632b.f7126e);
    }

    public final String toString() {
        return "[" + ((String) mo359p(HttpUrl.FRAGMENT_ENCODE_SET, C1632b.f7125d)) + ']';
    }
}
