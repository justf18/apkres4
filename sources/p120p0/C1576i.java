package p120p0;

import p112o0.C1536d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p0.i */
/* loaded from: classes.dex */
public final class C1576i extends AbstractC1579l {

    /* renamed from: e */
    public final C1536d f6967e;

    public C1576i(C1536d c1536d) {
        this.f6967e = c1536d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1576i) {
            return AbstractC2326h.m5095a(this.f6967e, ((C1576i) obj).f6967e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6967e.hashCode();
    }
}
