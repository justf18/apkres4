package p179x4;

import android.graphics.Typeface;
import p083k2.AbstractC1181b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x4.b */
/* loaded from: classes.dex */
public final class C2164b extends AbstractC1181b {

    /* renamed from: h */
    public final /* synthetic */ AbstractC2167e f8748h;

    /* renamed from: i */
    public final /* synthetic */ C2166d f8749i;

    public C2164b(C2166d c2166d, AbstractC2167e abstractC2167e) {
        this.f8749i = c2166d;
        this.f8748h = abstractC2167e;
    }

    @Override // p083k2.AbstractC1181b
    /* renamed from: g */
    public final void mo3078g(int i7) {
        this.f8749i.f8766m = true;
        this.f8748h.mo2805g(i7);
    }

    @Override // p083k2.AbstractC1181b
    /* renamed from: h */
    public final void mo3079h(Typeface typeface) {
        C2166d c2166d = this.f8749i;
        c2166d.f8767n = Typeface.create(typeface, c2166d.f8756c);
        c2166d.f8766m = true;
        this.f8748h.mo2806h(c2166d.f8767n, false);
    }
}
