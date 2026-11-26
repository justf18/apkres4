package p015b5;

import android.graphics.RectF;
import java.util.Arrays;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.l */
/* loaded from: classes.dex */
public final class C0531l implements InterfaceC0521d {

    /* renamed from: a */
    public final float f2946a;

    public C0531l(float f7) {
        this.f2946a = f7;
    }

    @Override // p015b5.InterfaceC0521d
    /* renamed from: a */
    public final float mo1734a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f2946a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0531l) && this.f2946a == ((C0531l) obj).f2946a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2946a)});
    }
}
