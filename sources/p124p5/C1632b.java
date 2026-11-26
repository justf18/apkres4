package p124p5;

import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p5.b */
/* loaded from: classes.dex */
public final class C1632b extends AbstractC2327i implements InterfaceC2212e {

    /* renamed from: d */
    public static final C1632b f7125d;

    /* renamed from: e */
    public static final C1632b f7126e;

    /* renamed from: c */
    public final /* synthetic */ int f7127c;

    static {
        int i7 = 2;
        f7125d = new C1632b(i7, 0);
        f7126e = new C1632b(i7, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1632b(int i7, int i8) {
        super(i7);
        this.f7127c = i8;
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        C1633c c1633c;
        switch (this.f7127c) {
            case 0:
                String str = (String) obj;
                InterfaceC1637g interfaceC1637g = (InterfaceC1637g) obj2;
                AbstractC2326h.m5099e("acc", str);
                AbstractC2326h.m5099e("element", interfaceC1637g);
                if (str.length() == 0) {
                    return interfaceC1637g.toString();
                }
                return str + ", " + interfaceC1637g;
            default:
                InterfaceC1639i interfaceC1639i = (InterfaceC1639i) obj;
                InterfaceC1637g interfaceC1637g2 = (InterfaceC1637g) obj2;
                AbstractC2326h.m5099e("acc", interfaceC1639i);
                AbstractC2326h.m5099e("element", interfaceC1637g2);
                InterfaceC1639i interfaceC1639iMo357e = interfaceC1639i.mo357e(interfaceC1637g2.getKey());
                C1640j c1640j = C1640j.f7131c;
                if (interfaceC1639iMo357e == c1640j) {
                    return interfaceC1637g2;
                }
                C1635e c1635e = C1635e.f7130c;
                InterfaceC1636f interfaceC1636f = (InterfaceC1636f) interfaceC1639iMo357e.mo358l(c1635e);
                if (interfaceC1636f == null) {
                    c1633c = new C1633c(interfaceC1637g2, interfaceC1639iMo357e);
                } else {
                    InterfaceC1639i interfaceC1639iMo357e2 = interfaceC1639iMo357e.mo357e(c1635e);
                    if (interfaceC1639iMo357e2 == c1640j) {
                        return new C1633c(interfaceC1636f, interfaceC1637g2);
                    }
                    c1633c = new C1633c(interfaceC1636f, new C1633c(interfaceC1637g2, interfaceC1639iMo357e2));
                }
                return c1633c;
        }
    }
}
