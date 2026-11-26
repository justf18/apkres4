package p086k6;

import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k6.g */
/* loaded from: classes.dex */
public final class C1208g extends C1209h {

    /* renamed from: a */
    public final Throwable f6194a;

    public C1208g(Throwable th) {
        this.f6194a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1208g) {
            return AbstractC2326h.m5095a(this.f6194a, ((C1208g) obj).f6194a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f6194a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // p086k6.C1209h
    public final String toString() {
        return "Closed(" + this.f6194a + ')';
    }
}
