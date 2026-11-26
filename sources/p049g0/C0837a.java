package p049g0;

import java.util.Arrays;
import p093l5.C1386i;
import p186y5.InterfaceC2212e;
import p187z.AbstractC2253n;
import p187z.C2219b1;
import p187z.InterfaceC2247l;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g0.a */
/* loaded from: classes.dex */
public final class C0837a extends AbstractC2327i implements InterfaceC2212e {

    /* renamed from: c */
    public final /* synthetic */ int f5190c;

    /* renamed from: d */
    public final /* synthetic */ int f5191d;

    /* renamed from: e */
    public final /* synthetic */ Object f5192e;

    /* renamed from: f */
    public final /* synthetic */ Object f5193f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0837a(int i7, int i8, Object obj, Object obj2) {
        super(2);
        this.f5190c = i8;
        this.f5192e = obj;
        this.f5193f = obj2;
        this.f5191d = i7;
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5190c) {
            case 0:
                ((Number) obj2).intValue();
                C0838b c0838b = (C0838b) this.f5192e;
                int iM4983y = AbstractC2253n.m4983y(this.f5191d) | 1;
                c0838b.m2519a(this.f5193f, (InterfaceC2247l) obj, iM4983y);
                break;
            case 1:
                ((Number) obj2).intValue();
                C2219b1[] c2219b1Arr = (C2219b1[]) this.f5192e;
                AbstractC2253n.m4960b((C2219b1[]) Arrays.copyOf(c2219b1Arr, c2219b1Arr.length), (InterfaceC2212e) this.f5193f, (InterfaceC2247l) obj, AbstractC2253n.m4983y(this.f5191d | 1));
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC2253n.m4959a((C2219b1) this.f5192e, (InterfaceC2212e) this.f5193f, (InterfaceC2247l) obj, AbstractC2253n.m4983y(this.f5191d | 1));
                break;
        }
        return C1386i.f6605a;
    }
}
