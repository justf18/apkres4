package p169w;

import androidx.activity.AbstractC0068h;
import p187z.InterfaceC2263q0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w.b */
/* loaded from: classes.dex */
public final class C2047b {

    /* renamed from: a */
    public final InterfaceC2263q0 f8096a;

    public C2047b(InterfaceC2263q0 interfaceC2263q0) {
        this.f8096a = interfaceC2263q0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2047b) {
            C2047b c2047b = (C2047b) obj;
            if (Float.compare(Float.NaN, Float.NaN) == 0 && this.f8096a.equals(c2047b.f8096a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8096a.hashCode() + AbstractC0068h.m145e(Boolean.hashCode(true) * 31, Float.NaN, 31);
    }
}
