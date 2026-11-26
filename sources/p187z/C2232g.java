package p187z;

import p093l5.C1386i;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.g */
/* loaded from: classes.dex */
public final class C2232g extends AbstractC2327i implements InterfaceC2212e {

    /* renamed from: d */
    public static final C2232g f9134d;

    /* renamed from: e */
    public static final C2232g f9135e;

    /* renamed from: c */
    public final /* synthetic */ int f9136c;

    static {
        int i7 = 2;
        f9134d = new C2232g(i7, 0);
        f9135e = new C2232g(i7, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2232g(int i7, int i8) {
        super(i7);
        this.f9136c = i8;
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9136c) {
            case 0:
                InterfaceC2247l interfaceC2247l = (InterfaceC2247l) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    C2250m c2250m = (C2250m) interfaceC2247l;
                    if (c2250m.m4946o()) {
                        c2250m.m4956z();
                    }
                }
                break;
            default:
                InterfaceC2247l interfaceC2247l2 = (InterfaceC2247l) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    C2250m c2250m2 = (C2250m) interfaceC2247l2;
                    if (c2250m2.m4946o()) {
                        c2250m2.m4956z();
                    }
                }
                break;
        }
        return C1386i.f6605a;
    }
}
