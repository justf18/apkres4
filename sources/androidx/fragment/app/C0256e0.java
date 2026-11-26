package androidx.fragment.app;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.e0 */
/* loaded from: classes.dex */
public final class C0256e0 implements InterfaceC0254d0 {

    /* renamed from: a */
    public final int f1524a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0258f0 f1525b;

    public C0256e0(AbstractC0258f0 abstractC0258f0, int i7) {
        this.f1525b = abstractC0258f0;
        this.f1524a = i7;
    }

    @Override // androidx.fragment.app.InterfaceC0254d0
    /* renamed from: a */
    public final boolean mo899a(ArrayList arrayList, ArrayList arrayList2) {
        AbstractC0258f0 abstractC0258f0 = this.f1525b;
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = abstractC0258f0.f1552q;
        int i7 = this.f1524a;
        if (abstractComponentCallbacksC0279q == null || i7 >= 0 || !abstractComponentCallbacksC0279q.m993c().m913F()) {
            return abstractC0258f0.m914G(arrayList, arrayList2, i7, 1);
        }
        return false;
    }
}
