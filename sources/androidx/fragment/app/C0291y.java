package androidx.fragment.app;

import androidx.activity.AbstractC0078r;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.y */
/* loaded from: classes.dex */
public final class C0291y extends AbstractC0078r {

    /* renamed from: a */
    public final /* synthetic */ AbstractC0258f0 f1716a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0291y(AbstractC0258f0 abstractC0258f0) {
        super(false);
        this.f1716a = abstractC0258f0;
    }

    @Override // androidx.activity.AbstractC0078r
    public final void handleOnBackPressed() {
        AbstractC0258f0 abstractC0258f0 = this.f1716a;
        abstractC0258f0.m945t(true);
        if (abstractC0258f0.f1543h.isEnabled()) {
            abstractC0258f0.m913F();
        } else {
            abstractC0258f0.f1542g.m136b();
        }
    }
}
