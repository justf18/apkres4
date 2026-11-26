package p187z;

import androidx.compose.p008ui.platform.C0118c3;
import java.util.concurrent.CancellationException;
import p071i6.AbstractC1074v;
import p071i6.C1033e1;
import p102m6.C1469l;
import p110n6.C1510d;
import p124p5.InterfaceC1639i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.k0 */
/* loaded from: classes.dex */
public final class C2245k0 implements InterfaceC2243j1 {

    /* renamed from: a */
    public final C0118c3 f9193a;

    /* renamed from: b */
    public final C1510d f9194b;

    /* renamed from: c */
    public C1033e1 f9195c;

    public C2245k0(InterfaceC1639i interfaceC1639i, C0118c3 c0118c3) {
        this.f9193a = c0118c3;
        this.f9194b = AbstractC1074v.m2908a(interfaceC1639i);
    }

    @Override // p187z.InterfaceC2243j1
    /* renamed from: a */
    public final void mo4914a() {
        C1033e1 c1033e1 = this.f9195c;
        if (c1033e1 != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            c1033e1.mo2948o(cancellationException);
        }
        this.f9195c = AbstractC1074v.m2917j(this.f9194b, null, this.f9193a, 3);
    }

    @Override // p187z.InterfaceC2243j1
    /* renamed from: b */
    public final void mo4915b() {
        C1033e1 c1033e1 = this.f9195c;
        if (c1033e1 != null) {
            c1033e1.mo2948o(new C1469l());
        }
        this.f9195c = null;
    }

    @Override // p187z.InterfaceC2243j1
    /* renamed from: c */
    public final void mo4916c() {
        C1033e1 c1033e1 = this.f9195c;
        if (c1033e1 != null) {
            c1033e1.mo2948o(new C1469l());
        }
        this.f9195c = null;
    }
}
