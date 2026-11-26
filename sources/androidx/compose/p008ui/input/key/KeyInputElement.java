package androidx.compose.p008ui.input.key;

import androidx.compose.p008ui.platform.C0175q;
import p011b1.AbstractC0430g0;
import p081k0.AbstractC1173c;
import p156u0.C1972c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
final class KeyInputElement extends AbstractC0430g0 {

    /* renamed from: a */
    public final C0175q f557a;

    public KeyInputElement(C0175q c0175q) {
        this.f557a = c0175q;
    }

    @Override // p011b1.AbstractC0430g0
    /* renamed from: d */
    public final AbstractC1173c mo274d() {
        C1972c c1972c = new C1972c();
        c1972c.f7951o = this.f557a;
        return c1972c;
    }

    @Override // p011b1.AbstractC0430g0
    /* renamed from: e */
    public final void mo275e(AbstractC1173c abstractC1173c) {
        ((C1972c) abstractC1173c).f7951o = this.f557a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KeyInputElement) && this.f557a.equals(((KeyInputElement) obj).f557a);
    }

    public final int hashCode() {
        return this.f557a.hashCode() * 31;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.f557a + ", onPreKeyEvent=null)";
    }
}
