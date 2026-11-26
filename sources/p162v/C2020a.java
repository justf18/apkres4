package p162v;

import androidx.activity.AbstractC0068h;
import p120p0.C1573f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v.a */
/* loaded from: classes.dex */
public final class C2020a {

    /* renamed from: a */
    public final long f8013a;

    /* renamed from: b */
    public final long f8014b;

    public C2020a(long j7, long j8) {
        this.f8013a = j7;
        this.f8014b = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2020a)) {
            return false;
        }
        C2020a c2020a = (C2020a) obj;
        return C1573f.m3729c(this.f8013a, c2020a.f8013a) && C1573f.m3729c(this.f8014b, c2020a.f8014b);
    }

    public final int hashCode() {
        int i7 = C1573f.f6962f;
        return Long.hashCode(this.f8014b) + (Long.hashCode(this.f8013a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        AbstractC0068h.m154n(this.f8013a, sb, ", selectionBackgroundColor=");
        sb.append((Object) C1573f.m3734h(this.f8014b));
        sb.append(')');
        return sb.toString();
    }
}
