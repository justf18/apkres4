package p082k1;

import p093l5.C1386i;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k1.d */
/* loaded from: classes.dex */
public final class C1179d extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: d */
    public static final C1179d f6094d;

    /* renamed from: e */
    public static final C1179d f6095e;

    /* renamed from: c */
    public final /* synthetic */ int f6096c;

    static {
        int i7 = 1;
        f6094d = new C1179d(i7, 0);
        f6095e = new C1179d(i7, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1179d(int i7, int i8) {
        super(i7);
        this.f6096c = i8;
    }

    @Override // p186y5.InterfaceC2210c
    public final /* synthetic */ Object invoke(Object obj) {
        switch (this.f6096c) {
            case 0:
                return C1386i.f6605a;
            default:
                throw null;
        }
    }
}
