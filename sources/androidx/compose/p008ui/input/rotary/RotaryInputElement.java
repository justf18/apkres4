package androidx.compose.p008ui.input.rotary;

import androidx.compose.p008ui.platform.C0171p;
import p011b1.AbstractC0430g0;
import p081k0.AbstractC1173c;
import p181y0.C2177a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
final class RotaryInputElement extends AbstractC0430g0 {
    @Override // p011b1.AbstractC0430g0
    /* renamed from: d */
    public final AbstractC1173c mo274d() {
        C0171p c0171p = C0171p.f865e;
        C2177a c2177a = new C2177a();
        c2177a.f8984o = c0171p;
        return c2177a;
    }

    @Override // p011b1.AbstractC0430g0
    /* renamed from: e */
    public final void mo275e(AbstractC1173c abstractC1173c) {
        ((C2177a) abstractC1173c).f8984o = C0171p.f865e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotaryInputElement)) {
            return false;
        }
        Object obj2 = C0171p.f865e;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return C0171p.f865e.hashCode() * 31;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + C0171p.f865e + ", onPreRotaryScrollEvent=null)";
    }
}
