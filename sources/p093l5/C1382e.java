package p093l5;

import java.io.Serializable;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l5.e */
/* loaded from: classes.dex */
public final class C1382e implements Serializable {

    /* renamed from: c */
    public final Throwable f6600c;

    public C1382e(Throwable th) {
        AbstractC2326h.m5099e("exception", th);
        this.f6600c = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1382e) {
            return AbstractC2326h.m5095a(this.f6600c, ((C1382e) obj).f6600c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6600c.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f6600c + ')';
    }
}
