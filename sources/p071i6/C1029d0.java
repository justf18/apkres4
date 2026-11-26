package p071i6;

import p093l5.C1386i;
import p186y5.InterfaceC2210c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.d0 */
/* loaded from: classes.dex */
public final class C1029d0 implements InterfaceC1027c1, InterfaceC2210c {

    /* renamed from: c */
    public final /* synthetic */ int f5700c;

    /* renamed from: d */
    public final Object f5701d;

    public /* synthetic */ C1029d0(int i7, Object obj) {
        this.f5700c = i7;
        this.f5701d = obj;
    }

    /* renamed from: a */
    public final void m2860a(Throwable th) {
        switch (this.f5700c) {
            case 0:
                ((InterfaceC1026c0) this.f5701d).mo2856a();
                break;
            default:
                ((InterfaceC2210c) this.f5701d).invoke(th);
                break;
        }
    }

    @Override // p186y5.InterfaceC2210c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f5700c) {
            case 0:
                m2860a((Throwable) obj);
                break;
            default:
                m2860a((Throwable) obj);
                break;
        }
        return C1386i.f6605a;
    }

    public final String toString() {
        switch (this.f5700c) {
            case 0:
                return "DisposeOnCancel[" + ((InterfaceC1026c0) this.f5701d) + ']';
            default:
                return "InvokeOnCancel[" + ((InterfaceC2210c) this.f5701d).getClass().getSimpleName() + '@' + AbstractC1074v.m2913f(this) + ']';
        }
    }
}
