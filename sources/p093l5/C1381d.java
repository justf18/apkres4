package p093l5;

import java.io.Serializable;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l5.d */
/* loaded from: classes.dex */
public final class C1381d implements Serializable {

    /* renamed from: c */
    public final Object f6598c;

    /* renamed from: d */
    public final Object f6599d;

    public C1381d(Object obj, Object obj2) {
        this.f6598c = obj;
        this.f6599d = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1381d)) {
            return false;
        }
        C1381d c1381d = (C1381d) obj;
        return AbstractC2326h.m5095a(this.f6598c, c1381d.f6598c) && AbstractC2326h.m5095a(this.f6599d, c1381d.f6599d);
    }

    public final int hashCode() {
        Object obj = this.f6598c;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f6599d;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f6598c + ", " + this.f6599d + ')';
    }
}
