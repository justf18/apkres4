package p071i6;

import p124p5.InterfaceC1637g;
import p124p5.InterfaceC1639i;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.n */
/* loaded from: classes.dex */
public final class C1058n extends AbstractC2327i implements InterfaceC2212e {

    /* renamed from: d */
    public static final C1058n f5735d;

    /* renamed from: e */
    public static final C1058n f5736e;

    /* renamed from: c */
    public final /* synthetic */ int f5737c;

    static {
        int i7 = 2;
        f5735d = new C1058n(i7, 0);
        f5736e = new C1058n(i7, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1058n(int i7, int i8) {
        super(i7);
        this.f5737c = i8;
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5737c) {
            case 0:
                return ((InterfaceC1639i) obj).mo360q((InterfaceC1637g) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            default:
                return ((InterfaceC1639i) obj).mo360q((InterfaceC1637g) obj2);
        }
    }
}
