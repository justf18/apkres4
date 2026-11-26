package p130q3;

import java.util.ArrayList;
import p126q.C1659f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.l */
/* loaded from: classes.dex */
public final class C1716l extends AbstractC1715k {

    /* renamed from: a */
    public final /* synthetic */ C1659f f7381a;

    /* renamed from: b */
    public final /* synthetic */ ViewTreeObserverOnPreDrawListenerC1717m f7382b;

    public C1716l(ViewTreeObserverOnPreDrawListenerC1717m viewTreeObserverOnPreDrawListenerC1717m, C1659f c1659f) {
        this.f7382b = viewTreeObserverOnPreDrawListenerC1717m;
        this.f7381a = c1659f;
    }

    @Override // p130q3.InterfaceC1713i
    /* renamed from: d */
    public final void mo3992d(AbstractC1714j abstractC1714j) {
        ((ArrayList) this.f7381a.get(this.f7382b.f7384d)).remove(abstractC1714j);
        abstractC1714j.m4014u(this);
    }
}
