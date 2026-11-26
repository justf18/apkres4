package p112o0;

import androidx.activity.AbstractC0068h;
import p101m5.AbstractC1445k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: o0.e */
/* loaded from: classes.dex */
public final class C1537e {

    /* renamed from: a */
    public final float f6912a;

    /* renamed from: b */
    public final float f6913b;

    /* renamed from: c */
    public final float f6914c;

    /* renamed from: d */
    public final float f6915d;

    /* renamed from: e */
    public final long f6916e;

    /* renamed from: f */
    public final long f6917f;

    /* renamed from: g */
    public final long f6918g;

    /* renamed from: h */
    public final long f6919h;

    static {
        long j7 = AbstractC1533a.f6896a;
        float fM3655b = AbstractC1533a.m3655b(j7);
        float fM3656c = AbstractC1533a.m3656c(j7);
        Float.floatToRawIntBits(fM3655b);
        Float.floatToRawIntBits(fM3656c);
    }

    public C1537e(float f7, float f8, float f9, float f10, long j7, long j8, long j9, long j10) {
        this.f6912a = f7;
        this.f6913b = f8;
        this.f6914c = f9;
        this.f6915d = f10;
        this.f6916e = j7;
        this.f6917f = j8;
        this.f6918g = j9;
        this.f6919h = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1537e)) {
            return false;
        }
        C1537e c1537e = (C1537e) obj;
        return Float.compare(this.f6912a, c1537e.f6912a) == 0 && Float.compare(this.f6913b, c1537e.f6913b) == 0 && Float.compare(this.f6914c, c1537e.f6914c) == 0 && Float.compare(this.f6915d, c1537e.f6915d) == 0 && AbstractC1533a.m3654a(this.f6916e, c1537e.f6916e) && AbstractC1533a.m3654a(this.f6917f, c1537e.f6917f) && AbstractC1533a.m3654a(this.f6918g, c1537e.f6918g) && AbstractC1533a.m3654a(this.f6919h, c1537e.f6919h);
    }

    public final int hashCode() {
        int iM145e = AbstractC0068h.m145e(AbstractC0068h.m145e(AbstractC0068h.m145e(Float.hashCode(this.f6912a) * 31, this.f6913b, 31), this.f6914c, 31), this.f6915d, 31);
        int i7 = AbstractC1533a.f6897b;
        return Long.hashCode(this.f6919h) + ((Long.hashCode(this.f6918g) + ((Long.hashCode(this.f6917f) + ((Long.hashCode(this.f6916e) + iM145e) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str = AbstractC1445k.m3500S(this.f6912a) + ", " + AbstractC1445k.m3500S(this.f6913b) + ", " + AbstractC1445k.m3500S(this.f6914c) + ", " + AbstractC1445k.m3500S(this.f6915d);
        long j7 = this.f6916e;
        long j8 = this.f6917f;
        boolean zM3654a = AbstractC1533a.m3654a(j7, j8);
        long j9 = this.f6918g;
        long j10 = this.f6919h;
        if (!zM3654a || !AbstractC1533a.m3654a(j8, j9) || !AbstractC1533a.m3654a(j9, j10)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) AbstractC1533a.m3657d(j7)) + ", topRight=" + ((Object) AbstractC1533a.m3657d(j8)) + ", bottomRight=" + ((Object) AbstractC1533a.m3657d(j9)) + ", bottomLeft=" + ((Object) AbstractC1533a.m3657d(j10)) + ')';
        }
        if (AbstractC1533a.m3655b(j7) == AbstractC1533a.m3656c(j7)) {
            return "RoundRect(rect=" + str + ", radius=" + AbstractC1445k.m3500S(AbstractC1533a.m3655b(j7)) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + AbstractC1445k.m3500S(AbstractC1533a.m3655b(j7)) + ", y=" + AbstractC1445k.m3500S(AbstractC1533a.m3656c(j7)) + ')';
    }
}
