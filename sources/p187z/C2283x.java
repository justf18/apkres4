package p187z;

import androidx.compose.p008ui.platform.C0183s;
import p065i0.AbstractC0992m;
import p065i0.AbstractC0997r;
import p065i0.AbstractC0998s;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.x */
/* loaded from: classes.dex */
public final class C2283x extends AbstractC0997r implements InterfaceC2282w1 {

    /* renamed from: d */
    public final C0183s f9347d;

    /* renamed from: e */
    public C2277v f9348e = new C2277v();

    public C2283x(C0183s c0183s) {
        this.f9347d = c0183s;
    }

    @Override // p065i0.AbstractC0997r
    /* renamed from: b */
    public final AbstractC0998s mo2793b() {
        return this.f9348e;
    }

    @Override // p065i0.AbstractC0997r
    /* renamed from: e */
    public final void mo2796e(AbstractC0998s abstractC0998s) {
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>", abstractC0998s);
        this.f9348e = (C2277v) abstractC0998s;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p187z.C2277v m5058g(p187z.C2277v r22, p065i0.AbstractC0986g r23, boolean r24, p186y5.InterfaceC2208a r25) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p187z.C2283x.m5058g(z.v, i0.g, boolean, y5.a):z.v");
    }

    @Override // p187z.InterfaceC2282w1
    public final Object getValue() {
        InterfaceC2210c interfaceC2210cMo2740f = AbstractC0992m.m2773j().mo2740f();
        if (interfaceC2210cMo2740f != null) {
            interfaceC2210cMo2740f.invoke(this);
        }
        return m5058g((C2277v) AbstractC0992m.m2772i(this.f9348e), AbstractC0992m.m2773j(), true, this.f9347d).f9332f;
    }

    /* renamed from: h */
    public final C2277v m5059h() {
        return m5058g((C2277v) AbstractC0992m.m2772i(this.f9348e), AbstractC0992m.m2773j(), false, this.f9347d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        C2277v c2277v = (C2277v) AbstractC0992m.m2772i(this.f9348e);
        sb.append(c2277v.m5056c(this, AbstractC0992m.m2773j()) ? String.valueOf(c2277v.f9332f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
