package p151t2;

import android.view.DisplayCutout;
import p144s2.AbstractC1841b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.j */
/* loaded from: classes.dex */
public final class C1896j {

    /* renamed from: a */
    public final DisplayCutout f7821a;

    public C1896j(DisplayCutout displayCutout) {
        this.f7821a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1896j.class != obj.getClass()) {
            return false;
        }
        return AbstractC1841b.m4190a(this.f7821a, ((C1896j) obj).f7821a);
    }

    public final int hashCode() {
        return this.f7821a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f7821a + "}";
    }
}
