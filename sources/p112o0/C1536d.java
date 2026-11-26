package p112o0;

import androidx.activity.AbstractC0068h;
import p101m5.AbstractC1445k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: o0.d */
/* loaded from: classes.dex */
public final class C1536d {

    /* renamed from: e */
    public static final C1536d f6907e = new C1536d(0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: a */
    public final float f6908a;

    /* renamed from: b */
    public final float f6909b;

    /* renamed from: c */
    public final float f6910c;

    /* renamed from: d */
    public final float f6911d;

    public C1536d(float f7, float f8, float f9, float f10) {
        this.f6908a = f7;
        this.f6909b = f8;
        this.f6910c = f9;
        this.f6911d = f10;
    }

    /* renamed from: a */
    public final long m3664a() {
        return AbstractC1445k.m3508g((m3666c() / 2.0f) + this.f6908a, (m3665b() / 2.0f) + this.f6909b);
    }

    /* renamed from: b */
    public final float m3665b() {
        return this.f6911d - this.f6909b;
    }

    /* renamed from: c */
    public final float m3666c() {
        return this.f6910c - this.f6908a;
    }

    /* renamed from: d */
    public final C1536d m3667d(float f7, float f8) {
        return new C1536d(this.f6908a + f7, this.f6909b + f8, this.f6910c + f7, this.f6911d + f8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1536d)) {
            return false;
        }
        C1536d c1536d = (C1536d) obj;
        return Float.compare(this.f6908a, c1536d.f6908a) == 0 && Float.compare(this.f6909b, c1536d.f6909b) == 0 && Float.compare(this.f6910c, c1536d.f6910c) == 0 && Float.compare(this.f6911d, c1536d.f6911d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6911d) + AbstractC0068h.m145e(AbstractC0068h.m145e(Float.hashCode(this.f6908a) * 31, this.f6909b, 31), this.f6910c, 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + AbstractC1445k.m3500S(this.f6908a) + ", " + AbstractC1445k.m3500S(this.f6909b) + ", " + AbstractC1445k.m3500S(this.f6910c) + ", " + AbstractC1445k.m3500S(this.f6911d) + ')';
    }
}
