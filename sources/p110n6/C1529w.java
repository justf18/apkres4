package p110n6;

import p071i6.InterfaceC1039g1;
import p124p5.InterfaceC1637g;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.w */
/* loaded from: classes.dex */
public final class C1529w extends AbstractC2327i implements InterfaceC2212e {

    /* renamed from: d */
    public static final C1529w f6887d;

    /* renamed from: e */
    public static final C1529w f6888e;

    /* renamed from: f */
    public static final C1529w f6889f;

    /* renamed from: c */
    public final /* synthetic */ int f6890c;

    static {
        int i7 = 2;
        f6887d = new C1529w(i7, 0);
        f6888e = new C1529w(i7, 1);
        f6889f = new C1529w(i7, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1529w(int i7, int i8) {
        super(i7);
        this.f6890c = i8;
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6890c) {
            case 0:
                InterfaceC1637g interfaceC1637g = (InterfaceC1637g) obj2;
                if (!(interfaceC1637g instanceof InterfaceC1039g1)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? interfaceC1637g : Integer.valueOf(iIntValue + 1);
            case 1:
                InterfaceC1039g1 interfaceC1039g1 = (InterfaceC1039g1) obj;
                InterfaceC1637g interfaceC1637g2 = (InterfaceC1637g) obj2;
                if (interfaceC1039g1 != null) {
                    return interfaceC1039g1;
                }
                if (interfaceC1637g2 instanceof InterfaceC1039g1) {
                    return (InterfaceC1039g1) interfaceC1637g2;
                }
                return null;
            default:
                return (C1531y) obj;
        }
    }
}
