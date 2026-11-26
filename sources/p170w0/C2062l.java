package p170w0;

import androidx.activity.AbstractC0068h;
import java.util.ArrayList;
import p112o0.C1535c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w0.l */
/* loaded from: classes.dex */
public final class C2062l {

    /* renamed from: a */
    public final long f8138a;

    /* renamed from: b */
    public final long f8139b;

    /* renamed from: c */
    public final long f8140c;

    /* renamed from: d */
    public final long f8141d;

    /* renamed from: e */
    public final boolean f8142e;

    /* renamed from: f */
    public final float f8143f;

    /* renamed from: g */
    public final int f8144g;

    /* renamed from: h */
    public final boolean f8145h;

    /* renamed from: i */
    public final ArrayList f8146i;

    /* renamed from: j */
    public final long f8147j;

    /* renamed from: k */
    public final long f8148k;

    public C2062l(long j7, long j8, long j9, long j10, boolean z6, float f7, int i7, boolean z7, ArrayList arrayList, long j11, long j12) {
        this.f8138a = j7;
        this.f8139b = j8;
        this.f8140c = j9;
        this.f8141d = j10;
        this.f8142e = z6;
        this.f8143f = f7;
        this.f8144g = i7;
        this.f8145h = z7;
        this.f8146i = arrayList;
        this.f8147j = j11;
        this.f8148k = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2062l) {
            C2062l c2062l = (C2062l) obj;
            if (this.f8138a == c2062l.f8138a && this.f8139b == c2062l.f8139b && C1535c.m3659a(this.f8140c, c2062l.f8140c) && C1535c.m3659a(this.f8141d, c2062l.f8141d) && this.f8142e == c2062l.f8142e && Float.compare(this.f8143f, c2062l.f8143f) == 0 && this.f8144g == c2062l.f8144g && this.f8145h == c2062l.f8145h && this.f8146i.equals(c2062l.f8146i) && C1535c.m3659a(this.f8147j, c2062l.f8147j) && C1535c.m3659a(this.f8148k, c2062l.f8148k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (Long.hashCode(this.f8139b) + (Long.hashCode(this.f8138a) * 31)) * 31;
        int i7 = C1535c.f6905e;
        return Long.hashCode(this.f8148k) + ((Long.hashCode(this.f8147j) + ((this.f8146i.hashCode() + ((Boolean.hashCode(this.f8145h) + AbstractC0068h.m146f(this.f8144g, AbstractC0068h.m145e((Boolean.hashCode(this.f8142e) + ((Long.hashCode(this.f8141d) + ((Long.hashCode(this.f8140c) + iHashCode) * 31)) * 31)) * 31, this.f8143f, 31), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) ("PointerId(value=" + this.f8138a + ')'));
        sb.append(", uptime=");
        sb.append(this.f8139b);
        sb.append(", positionOnScreen=");
        sb.append((Object) C1535c.m3663e(this.f8140c));
        sb.append(", position=");
        sb.append((Object) C1535c.m3663e(this.f8141d));
        sb.append(", down=");
        sb.append(this.f8142e);
        sb.append(", pressure=");
        sb.append(this.f8143f);
        sb.append(", type=");
        int i7 = this.f8144g;
        sb.append((Object) (i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb.append(", issuesEnterExit=");
        sb.append(this.f8145h);
        sb.append(", historical=");
        sb.append(this.f8146i);
        sb.append(", scrollDelta=");
        sb.append((Object) C1535c.m3663e(this.f8147j));
        sb.append(", originalEventPosition=");
        sb.append((Object) C1535c.m3663e(this.f8148k));
        sb.append(')');
        return sb.toString();
    }
}
