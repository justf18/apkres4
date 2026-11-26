package androidx.fragment.app;

import android.view.View;
import p000a.AbstractC0000a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.n */
/* loaded from: classes.dex */
public final class C0273n extends AbstractC0000a {

    /* renamed from: k */
    public final /* synthetic */ AbstractComponentCallbacksC0279q f1621k;

    public C0273n(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
        this.f1621k = abstractComponentCallbacksC0279q;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: a0 */
    public final View mo58a0(int i7) {
        AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q = this.f1621k;
        View view = abstractComponentCallbacksC0279q.f1652G;
        if (view != null) {
            return view.findViewById(i7);
        }
        throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0279q + " does not have a view");
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: b0 */
    public final boolean mo59b0() {
        return this.f1621k.f1652G != null;
    }
}
