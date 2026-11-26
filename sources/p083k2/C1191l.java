package p083k2;

import android.content.res.Resources;
import p144s2.AbstractC1841b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k2.l */
/* loaded from: classes.dex */
public final class C1191l {

    /* renamed from: a */
    public final Resources f6125a;

    /* renamed from: b */
    public final Resources.Theme f6126b;

    public C1191l(Resources resources, Resources.Theme theme) {
        this.f6125a = resources;
        this.f6126b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1191l.class == obj.getClass()) {
            C1191l c1191l = (C1191l) obj;
            if (this.f6125a.equals(c1191l.f6125a) && AbstractC1841b.m4190a(this.f6126b, c1191l.f6126b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC1841b.m4191b(this.f6125a, this.f6126b);
    }
}
