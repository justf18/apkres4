package p130q3;

import android.view.ViewGroup;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.c */
/* loaded from: classes.dex */
public final class C1707c extends AbstractC1715k {

    /* renamed from: a */
    public boolean f7335a = false;

    /* renamed from: b */
    public final /* synthetic */ ViewGroup f7336b;

    public C1707c(ViewGroup viewGroup) {
        this.f7336b = viewGroup;
    }

    @Override // p130q3.AbstractC1715k, p130q3.InterfaceC1713i
    /* renamed from: b */
    public final void mo3990b() {
        AbstractC1593j.m3784p0(this.f7336b, false);
    }

    @Override // p130q3.AbstractC1715k, p130q3.InterfaceC1713i
    /* renamed from: c */
    public final void mo3991c() {
        AbstractC1593j.m3784p0(this.f7336b, true);
    }

    @Override // p130q3.InterfaceC1713i
    /* renamed from: d */
    public final void mo3992d(AbstractC1714j abstractC1714j) {
        if (!this.f7335a) {
            AbstractC1593j.m3784p0(this.f7336b, false);
        }
        abstractC1714j.m4014u(this);
    }

    @Override // p130q3.AbstractC1715k, p130q3.InterfaceC1713i
    /* renamed from: e */
    public final void mo3993e() {
        AbstractC1593j.m3784p0(this.f7336b, false);
        this.f7335a = true;
    }
}
