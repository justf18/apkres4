package p151t2;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.y1 */
/* loaded from: classes.dex */
public class C1943y1 extends C1940x1 {
    public C1943y1(C1879e2 c1879e2, WindowInsets windowInsets) {
        super(c1879e2, windowInsets);
    }

    @Override // p151t2.C1867b2
    /* renamed from: a */
    public C1879e2 mo4220a() {
        return C1879e2.m4254h(null, this.f7876c.consumeDisplayCutout());
    }

    @Override // p151t2.C1867b2
    /* renamed from: e */
    public C1896j mo4223e() {
        DisplayCutout displayCutout = this.f7876c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C1896j(displayCutout);
    }

    @Override // p151t2.AbstractC1937w1, p151t2.C1867b2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1943y1)) {
            return false;
        }
        C1943y1 c1943y1 = (C1943y1) obj;
        return Objects.equals(this.f7876c, c1943y1.f7876c) && Objects.equals(this.f7880g, c1943y1.f7880g);
    }

    @Override // p151t2.C1867b2
    public int hashCode() {
        return this.f7876c.hashCode();
    }
}
