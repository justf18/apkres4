package p065i0;

import p093l5.C1386i;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.a */
/* loaded from: classes.dex */
public final class C0980a extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: c */
    public final /* synthetic */ int f5525c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC2210c f5526d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC2210c f5527e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0980a(InterfaceC2210c interfaceC2210c, InterfaceC2210c interfaceC2210c2, int i7) {
        super(1);
        this.f5525c = i7;
        this.f5526d = interfaceC2210c;
        this.f5527e = interfaceC2210c2;
    }

    @Override // p186y5.InterfaceC2210c
    public final Object invoke(Object obj) {
        int i7;
        switch (this.f5525c) {
            case 0:
                C0990k c0990k = (C0990k) obj;
                synchronized (AbstractC0992m.f5565b) {
                    i7 = AbstractC0992m.f5567d;
                    AbstractC0992m.f5567d = i7 + 1;
                }
                return new C0982c(i7, c0990k, this.f5526d, this.f5527e);
            case 1:
                this.f5526d.invoke(obj);
                this.f5527e.invoke(obj);
                return C1386i.f6605a;
            case 2:
                this.f5526d.invoke(obj);
                this.f5527e.invoke(obj);
                return C1386i.f6605a;
            default:
                this.f5526d.invoke(obj);
                this.f5527e.invoke(obj);
                return C1386i.f6605a;
        }
    }
}
